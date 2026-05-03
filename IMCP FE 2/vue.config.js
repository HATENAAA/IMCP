// vue.config.js
module.exports = {
  devServer: {
    port: 8080
  },
   runtimeCompiler: true,
  configureWebpack: {
    resolve: {
      extensions: ['.js', '.vue', '.json']
    },
    entry: './src/main.js',
  }
};
