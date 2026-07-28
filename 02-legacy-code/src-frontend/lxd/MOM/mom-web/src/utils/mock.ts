// /**
//  * 前期开发没有后端，页面数据通过Mock模拟进行展示。App.vue中引入
//  */
// import Mock from "mockjs";
// var Random = Mock.Random;

// /* Mock方法注册 */
// Random.extend({
//   // 部件号，这里继承之后可以通过 Random.partCode() 的方式调用
//   partCode: () => {
//     return (
//       Random.integer(10, 99) +
//       Random.string(2) +
//       Random.integer(100, 999) +
//       Random.string(2)
//     );
//   },
//   jobNum: () => {
//     return Random.string(2) + "2018" + Random.integer(100, 999);
//   },
// });

// /* Mock接口注册 */
// //测试=====================
// Mock.mock("/test", "get", (req: any) => {
//   return { data: Random.partCode(), age: Random.guid() };
// });

// //tab页
// Mock.mock("/mock/dgmompt/dgmomgl/v1.0/Material/taskList", "post", (req) => {
//   let data = [];
//   for (let i = 0; i < 17; i++) {
//     data.push({
//       id: Random.guid(),
//       momjobnumber: Random.jobNum(),
//       partsdrawingnumber: Random.partCode(),
//       specifications: Random.string(7, 10),
//       componentdrawingnumber: Random.partCode(),
//       date: Random.datetime(),
//       status: Random.boolean(1, 9, true),
//       length: Random.integer(1, 1000),
//     });
//   }
//   return { data, status: 200 };
// });

// // 用户选择器
// Mock.mock(
//   "/mock/dgmompt/dgmomgl/v1.0/AutomaticWelding/getAutomaticWeldingFeedingList",
//   "post",
//   (req) => {
//     let data = [];
//     for (let i = 0; i < 6; i++) {
//       data.push({
//         id: Random.guid(),
//         momjobnumber: Random.jobNum(),
//         partsdrawingnumber: Random.partCode(),
//         specifications: Random.string(7, 10),
//         componentdrawingnumber: Random.partCode(),
//         date: Random.datetime(),
//         status: Random.boolean(1, 9, true),
//         length: Random.integer(1, 1000),
//         screensnumber: Random.integer(1, 15),
//         momnumber: i + 1,
//         diagram: {
//           id: Random.guid(),
//           momdatastate: null,
//           version: null,
//           momlsabandon: null,
//           momflatsteelpos1: null,
//           momflatsteelpos2: null,
//           momflatsteelpost2: 1260,
//           momisenteringginseng: null,
//           momflatsteelorientation: "0",
//           momflatsteelpost1: 150,
//           momgascutting: null,
//           mompipelength: 3490,
//           momweldpos: 150,
//           momisendval: "0",
//           momweldpos2: 1200,
//           momdrawtype: "0",
//           momdiagram: "SLB001",
//           mompitch: 17,
//           momslope: null,
//           momseldraw: "下部前/后墙水冷壁",
//           momdrawnoview: null,
//           momcreateedit: null,
//         },
//       });
//     }
//     return { data, status: 200 };
//   }
// );

// // web首页
// Mock.mock("/mock/dgmompt/dgmomgl/v1.0/Material/listAll", "post", {
//   "data|20": [
//     {
//       id: "@id",
//       sex: "@boolean(2,8)",
//       date: "@datetime",
//       text: "@title",
//       name: "@cname",
//       "code|1-2": "@string",
//       "age|15-35": 16,
//     },
//   ],
//   totalCount:20,
//   status: 200,
//   info: "请求成功",
// });

// // 部件树日期
// Mock.mock("/mock/dgmompt/dgmomgl/v1.0/Material/partTreeDate", "post", {
//   "data|1-3": [
//     {
//       value:"@id",
//       label:"@integer(2020,2023)"+"年",
//       "children|3-7":[
//         {      
//           value:"@id",
//           label:"@integer(1,12)"+"月",
//         }
//       ]
//     }
//   ],
//   totalCount:20,
//   status: 200,
//   info: "请求成功",
// });

// // 部件树数据
// Mock.mock("/mock/dgmompt/dgmomgl/v1.0/Material/partTreeData", "post", {
//   "data|2-4": [
//     {
//       value:"@id",
//       label:"@cname",
//     }
//   ],
//   totalCount:20,
//   status: 200,
//   info: "请求成功",
// });

// //App.vue中引入
// Mock.setup({ timeout: 500 }); //延迟响应
// export default {
//   Mock,
// };
