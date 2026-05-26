/**
 * 爱游平台 JWT 认证状态管理
 */
(function () {
  var TOKEN_KEY = 'iyou_token';
  var USERNAME_KEY = 'iyou_username';
  var ROLE_KEY = 'iyou_role';

  window.Auth = {
    getToken: function () {
      return localStorage.getItem(TOKEN_KEY);
    },
    setToken: function (token) {
      localStorage.setItem(TOKEN_KEY, token);
    },
    clearToken: function () {
      localStorage.removeItem(TOKEN_KEY);
    },
    isLoggedIn: function () {
      return !!localStorage.getItem(TOKEN_KEY);
    },
    getUsername: function () {
      return localStorage.getItem(USERNAME_KEY);
    },
    setUsername: function (username) {
      localStorage.setItem(USERNAME_KEY, username);
    },
    getRole: function () {
      return localStorage.getItem(ROLE_KEY);
    },
    setRole: function (role) {
      localStorage.setItem(ROLE_KEY, role);
    },
    saveAuth: function (token, username, role) {
      this.setToken(token);
      this.setUsername(username);
      this.setRole(role);
    },
    clearAuth: function () {
      this.clearToken();
      localStorage.removeItem(USERNAME_KEY);
      localStorage.removeItem(ROLE_KEY);
    }
  };
})();
