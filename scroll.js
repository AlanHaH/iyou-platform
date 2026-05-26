window.addEventListener('scroll', function () {
    const navbar = document.querySelector('.navbar1');
    const navLinks = document.querySelectorAll('.nav1 ul li a');

    const quickNav = document.getElementById('quickNav');
    const scrollTop = window.scrollY; // 当前滚动位置
    const documentHeight = document.documentElement.scrollHeight; // 文档总高度
    const windowHeight = window.innerHeight; // 窗口高度
    if (navbar) {
        if (window.scrollY > 60) {
            // 设置半透明黑色背景
            navbar.style.backgroundColor = 'rgba(0, 0, 0, 0.8)';
            navbar.style.transition = 'all 0.3s ease';
            // 改变文字颜色为白色
            navLinks.forEach(link => {
                link.style.color = '#fff';
                link.style.transition = 'color 0.3s ease';
            });
        } else {
            // 恢复初始状态
            navbar.style.backgroundColor = 'rgba(255, 255, 255, 0.5)';
            // 恢复原始文字颜色
            navLinks.forEach(link => {
                link.style.color = '#000'; // 或者你想要的初始颜色
            });
        }
    }
    // 判断是否在顶部或底部
    if (quickNav) {
        if (scrollTop === 0 || scrollTop + windowHeight >= documentHeight - 1) {
            quickNav.style.display = 'none'; // 隐藏
        } else {
            quickNav.style.display = 'flex'; // 显示
        }
    }
});

// 滚动时显示动画
function revealOnScroll() {
    const elements = document.querySelectorAll('.game-item, .guide-box, .news-item');
    const windowHeight = window.innerHeight;

    elements.forEach(element => {
        const elementTop = element.getBoundingClientRect().top;
        if (elementTop < windowHeight - 50) {
            element.classList.add('visible');
        }
    });
}
// scroll.js
function scrollToTop() {
    window.scrollTo({
        top: 0,
        behavior: 'smooth' // 平滑滚动
    });
}

function scrollToBottom() {
    window.scrollTo({
        top: document.body.scrollHeight,
        behavior: 'smooth' // 平滑滚动
    });
}

// 监听滚动事件
window.addEventListener('scroll', revealOnScroll);
window.addEventListener('load', revealOnScroll);