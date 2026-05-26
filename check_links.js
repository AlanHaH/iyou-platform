const fs = require('fs');
const path = require('path');

const rootDir = __dirname;
let issues = [];

function walk(dir) {
    const files = fs.readdirSync(dir);
    for (const file of files) {
        const fullPath = path.join(dir, file);
        if (fs.statSync(fullPath).isDirectory()) {
            walk(fullPath);
        } else if (fullPath.endsWith('.html')) {
            checkHtmlFile(fullPath);
        }
    }
}

function checkHtmlFile(filePath) {
    const content = fs.readFileSync(filePath, 'utf-8');
    
    // Check href
    const hrefRegex = /href=["']([^"']+)["']/g;
    let match;
    while ((match = hrefRegex.exec(content)) !== null) {
        const link = match[1];
        if (link.startsWith('http') || link.startsWith('#') || link.startsWith('javascript:')) continue;
        const targetPath = path.resolve(path.dirname(filePath), link);
        if (!fs.existsSync(targetPath)) {
            issues.push(`Broken link in ${path.relative(rootDir, filePath)}: ${link}`);
        }
    }
    
    // Check src
    const srcRegex = /src=["']([^"']+)["']/g;
    while ((match = srcRegex.exec(content)) !== null) {
        const src = match[1];
        if (src.startsWith('http') || src.startsWith('data:')) continue;
        const targetPath = path.resolve(path.dirname(filePath), src);
        if (!fs.existsSync(targetPath)) {
            issues.push(`Broken src in ${path.relative(rootDir, filePath)}: ${src}`);
        }
    }
}

walk(rootDir);

if (issues.length > 0) {
    console.log("Found issues:");
    issues.forEach(issue => console.log(issue));
} else {
    console.log("No broken links or sources found!");
}
