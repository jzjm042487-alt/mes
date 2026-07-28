
/**
//定义样式变量
const myStyle =`
    div {
        color:green;
    }
    label {
        color:red;
    }
`
*/
module.exports = {
    //是否启用运行时定制
    isRtc: false,

    //插件，编译时，给表单index.html添加引用
    plugins: {
        html: {
            meta: [
            /**
                // 引用js脚本
                { "tag": "script", "src": "https://lf6-cdn-tos.bytecdntp.com/cdn/expire-1-M/vConsole/3.12.1/vconsole.min.js" },

                // 执行脚本方法
                { tag: 'script', code: "var vConsole = new VConsole();" },

                // 添加样式
                { tag: 'style', type:"text/css", code: myStyle },

                // 引用样式文件
                { tag: 'link', rel: 'stylesheet', href: '/platform/common/web/debug-mobile-approval/wf.css' },
            */
            ],
        },
    },
};