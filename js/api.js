/**
 * 爱游平台 API 公共工具
 * 统一 axios 配置与 API 辅助函数
 */
(function () {
  var BASE_URL = 'http://localhost:8080/api';

  // 创建 axios 实例
  var api = axios.create({
    baseURL: BASE_URL,
    timeout: 10000
  });

  // 请求拦截器：自动附带 JWT token
  api.interceptors.request.use(function (config) {
    var token = window.Auth && window.Auth.getToken();
    if (token) {
      config.headers.Authorization = 'Bearer ' + token;
    }
    return config;
  }, function (error) {
    return Promise.reject(error);
  });

  window.Api = {
    // ── 游戏 ──
    getGames: function () {
      return api.get('/games');
    },
    getGameById: function (id) {
      return api.get('/games/' + id);
    },

    // ── 新闻 ──
    getNews: function () {
      return api.get('/news');
    },
    getNewsHeadlines: function () {
      return api.get('/news/headlines');
    },
    getNewsHot: function () {
      return api.get('/news/hot');
    },
    getNewsById: function (id) {
      return api.get('/news/' + id);
    },

    // ── 攻略 ──
    getGuidesByGame: function (gameId) {
      return api.get('/guides', { params: { gameId: gameId } });
    },
    getGuideById: function (id) {
      return api.get('/guides/' + id);
    },
    getGuidesLatest: function () {
      return api.get('/guides/latest');
    },

    // ── 用户认证 ──
    login: function (data) {
      return api.post('/auth/login', data);
    },
    register: function (data) {
      return api.post('/auth/register', data);
    }
  };
})();
