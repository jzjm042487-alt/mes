{
  "Header" : {
    "Code" : "PerformanceAllocation",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front",
    "CertId" : null,
    "Name" : "绩效配置管理",
    "FileName" : "PerformanceAllocation.frm",
    "BizobjectID" : "b5d61e11-9fd5-6b5b-8b99-294cdd84d856",
    "Language" : null,
    "Extendable" : false,
    "ID" : "9d5a7a2d-2d6b-4884-8b5b-3814cf7455bd",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "6ea34dc7-0778-4ed9-b756-a1712d231121",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front",
      "Code" : "PerformanceAllocation.frm",
      "Name" : "PerformanceAllocation.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b5d61e11-9fd5-6b5b-8b99-294cdd84d856"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "9d5a7a2d-2d6b-4884-8b5b-3814cf7455bd",
    "Contents" : {
      "module" : {
        "id" : "PerformanceAllocation",
        "code" : "PerformanceAllocation",
        "name" : "绩效配置管理",
        "caption" : "绩效配置管理",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2024-05-09T02:41:39.935Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "56870175-072c-4c0d-9092-9ec78437905d",
          "eapiCode" : "PerformanceAllocation_frm",
          "eapiName" : "绩效配置管理_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGJTWH/bo-dgmomglhqywgjtwh-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front",
          "name" : "绩效配置管理_frm",
          "id" : "4d514e68-c307-4390-b9a6-e508f00c427b",
          "sourceType" : "vo",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/PerformanceAllocation_frm",
          "variables" : [ ],
          "code" : "PerformanceAllocation_frm",
          "entities" : [ {
            "name" : "绩效配置",
            "id" : "6a5e8061-297f-4efc-98ea-79cd6343ba03",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "name" : "主键",
                "id" : "d1dec88f-8880-4aef-b0d4-be2f67dc95e6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "bindingPath" : "id",
                "bindingField" : "id",
                "originalId" : "d1dec88f-8880-4aef-b0d4-be2f67dc95e6",
                "code" : "ID"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "name" : "版本",
                "id" : "80ed5213-4b68-4eca-8b37-2e206798a5cc",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "originalId" : "80ed5213-4b68-4eca-8b37-2e206798a5cc",
                "code" : "Version"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "外径",
                "id" : "fa5a8fb4-b44c-4a11-b436-6816d84b7f52",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ExternalDiameter",
                "label" : "externalDiameter",
                "bindingPath" : "externalDiameter",
                "bindingField" : "externalDiameter",
                "originalId" : "fa5a8fb4-b44c-4a11-b436-6816d84b7f52",
                "code" : "ExternalDiameter"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "壁厚",
                "id" : "030df97c-5dbd-4a74-b0cf-44a52843d3b0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "WallThickness",
                "label" : "wallThickness",
                "bindingPath" : "wallThickness",
                "bindingField" : "wallThickness",
                "originalId" : "030df97c-5dbd-4a74-b0cf-44a52843d3b0",
                "code" : "WallThickness"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "规格",
                "id" : "7482e385-2804-4a46-ba4c-45823309d458",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Specifications",
                "label" : "specifications",
                "bindingPath" : "specifications",
                "bindingField" : "specifications",
                "originalId" : "7482e385-2804-4a46-ba4c-45823309d458",
                "code" : "Specifications"
              }, {
                "$type" : "ComplexField",
                "name" : "工序关联",
                "id" : "89da4f84-e3fe-4147-b71f-840a9e27d723",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工序关联",
                    "id" : "a7b38d6c-3919-48fc-ad7d-5327943f1b10",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ProcessCorrelation.ProcessCorrelation",
                    "label" : "processCorrelation",
                    "bindingPath" : "processCorrelation.processCorrelation",
                    "bindingField" : "processCorrelation",
                    "originalId" : "a7b38d6c-3919-48fc-ad7d-5327943f1b10",
                    "code" : "ProcessCorrelation"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "4878a965-0a73-44c6-90d4-cae2f30650af",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ProcessCorrelation.ProcessCorrelation_ID",
                    "label" : "processCorrelation_ID",
                    "bindingPath" : "processCorrelation.processCorrelation_ID",
                    "bindingField" : "processCorrelation_ProcessCorrelation_ID",
                    "originalId" : "4878a965-0a73-44c6-90d4-cae2f30650af",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工序名称",
                    "id" : "3873f982-1d3a-41ff-bf2a-7767099c6962",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ProcessCorrelation.ProcessCorrelation_MomProcessName",
                    "label" : "processCorrelation_MomProcessName",
                    "bindingPath" : "processCorrelation.processCorrelation_MomProcessName",
                    "bindingField" : "processCorrelation_ProcessCorrelation_MomProcessName",
                    "originalId" : "3873f982-1d3a-41ff-bf2a-7767099c6962",
                    "code" : "MomProcessName"
                  } ],
                  "primary" : "processCorrelation",
                  "entities" : [ ],
                  "name" : "DGMOMGLLJJCSJGXGLA7b3",
                  "displayName" : "工序关联"
                },
                "path" : "ProcessCorrelation",
                "label" : "processCorrelation",
                "bindingPath" : "processCorrelation",
                "bindingField" : "processCorrelation",
                "originalId" : "89da4f84-e3fe-4147-b71f-840a9e27d723",
                "code" : "ProcessCorrelation"
              }, {
                "$type" : "ComplexField",
                "name" : "标准工序",
                "id" : "2b80ec35-ffdd-46cb-95a4-dc23bc99fc41",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "标准工序",
                    "id" : "b4d4ed0b-94b6-403a-807d-0f85e627a336",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 3600,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "StandardProcess.StandardProcess",
                    "label" : "standardProcess",
                    "bindingPath" : "standardProcess.standardProcess",
                    "bindingField" : "standardProcess",
                    "originalId" : "b4d4ed0b-94b6-403a-807d-0f85e627a336",
                    "code" : "StandardProcess"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "381bfdf4-a1c8-4fed-b505-584d0dde8024",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "StandardProcess.StandardProcess_ID",
                    "label" : "standardProcess_ID",
                    "bindingPath" : "standardProcess.standardProcess_ID",
                    "bindingField" : "standardProcess_StandardProcess_ID",
                    "originalId" : "381bfdf4-a1c8-4fed-b505-584d0dde8024",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工序名称",
                    "id" : "8c79f897-8f10-4808-901a-7d39ac9b8629",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "StandardProcess.StandardProcess_MomProcessName",
                    "label" : "standardProcess_MomProcessName",
                    "bindingPath" : "standardProcess.standardProcess_MomProcessName",
                    "bindingField" : "standardProcess_StandardProcess_MomProcessName",
                    "originalId" : "8c79f897-8f10-4808-901a-7d39ac9b8629",
                    "code" : "MomProcessName"
                  } ],
                  "primary" : "standardProcess",
                  "entities" : [ ],
                  "name" : "DgYjyStandardProcessB4d4",
                  "displayName" : "标准工序维护"
                },
                "path" : "StandardProcess",
                "label" : "standardProcess",
                "bindingPath" : "standardProcess",
                "bindingField" : "standardProcess",
                "originalId" : "2b80ec35-ffdd-46cb-95a4-dc23bc99fc41",
                "code" : "StandardProcess"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "系数1",
                "id" : "6fa49272-76d9-49c2-9944-e949ab06bfa8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Coefficient1",
                "label" : "coefficient1",
                "bindingPath" : "coefficient1",
                "bindingField" : "coefficient1",
                "originalId" : "6fa49272-76d9-49c2-9944-e949ab06bfa8",
                "code" : "Coefficient1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "系数2",
                "id" : "71e7954f-1ece-42c6-bdca-2a5d2049b5b9",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Coefficient2",
                "label" : "coefficient2",
                "bindingPath" : "coefficient2",
                "bindingField" : "coefficient2",
                "originalId" : "71e7954f-1ece-42c6-bdca-2a5d2049b5b9",
                "code" : "Coefficient2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "19bb375e-d3b1-4d1e-9856-572f44db0779",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "originalId" : "19bb375e-d3b1-4d1e-9856-572f44db0779",
                "code" : "MomDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "code" : "MomLength",
                "originalId" : "1bf828ec-d174-4a7a-bc0b-454d56958715",
                "bindingPath" : "momLength",
                "bindingField" : "momLength",
                "name" : "长度",
                "id" : "1bf828ec-d174-4a7a-bc0b-454d56958715",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomLength",
                "label" : "momLength"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "code" : "MomWidth",
                "originalId" : "cfe35711-12e2-4450-ac11-52a712693a4c",
                "bindingPath" : "momWidth",
                "bindingField" : "momWidth",
                "name" : "宽度",
                "id" : "cfe35711-12e2-4450-ac11-52a712693a4c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWidth",
                "label" : "momWidth"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "code" : "MomHeight",
                "originalId" : "fd507a19-2de0-4743-9f6b-95b827749192",
                "bindingPath" : "momHeight",
                "bindingField" : "momHeight",
                "name" : "高度",
                "id" : "fd507a19-2de0-4743-9f6b-95b827749192",
                "type" : {
                  "$type" : "StringType",
                  "length" : 360,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomHeight",
                "label" : "momHeight"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "name" : "DGMOMGLHQYJXPZ",
              "displayName" : "绩效配置"
            },
            "label" : "dgmomglhqyjxpzs",
            "code" : "DGMOMGLHQYJXPZ"
          } ]
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "PerformanceAllocation_state_machine",
          "name" : "绩效配置管理_frm",
          "uri" : "f878a6e0-b92d-49ee-bca7-3ee03bc8d790",
          "code" : "PerformanceAllocation_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "绩效配置",
          "fields" : [ ],
          "stateMachine" : "PerformanceAllocation_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "code" : "Load1",
            "name" : "加载数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Load",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "code" : "Search1",
            "name" : "查询数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "pageSize",
              "shownName" : "分页大小",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "pageIndex",
              "shownName" : "当前页码",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "specialFilterValues",
              "shownName" : "要排除的过滤条件值",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Search",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "code" : "RemoveRows1",
            "name" : "删除多行数据",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "77556491-41c0-4356-8ccf-25e39817060e",
            "code" : "Add1",
            "name" : "在新页签中新增数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndAdd1\"}",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : "true"
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构参数",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "code" : "View1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构参数",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "View",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "code" : "Edit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构参数",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "code" : "Filter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
              "defaultValue" : null
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "70884549-b6cd-4d04-bf16-73bfa1500d33",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{data-grid-component}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "4acfa3fc-8d2f-4011-a172-700b22c40599",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"400\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2586",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndAdd1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "ba127687-b72d-497a-aa15-e450df763672",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"400\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2586",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndEdit1\",\"id\":\"{DATA~/#{root-component}/id}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "8fb34bc9-947e-4764-a82a-853f5522dd14",
            "code" : "rootviewmodelopenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"400\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2586",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndView1\",\"id\":\"{DATA~/#{root-component}/id}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "9b52694a-7d9b-495b-a9a0-b37af9a0099d",
            "code" : "rootviewmodelmymethod1",
            "name" : "选择单条数据1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "f5ffc501-fc17-4646-b9a6-07fcfbacefc3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "46d6e586-e946-46c8-ba0e-3792138ecf86",
            "code" : "rootviewmodelmymethod2",
            "name" : "选择单条数据2",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog3",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "f5ffc501-fc17-4646-b9a6-07fcfbacefc3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "ad1250a9-fe0c-4dcf-81fe-9c2c52608c66",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "绩效配置",
          "fields" : [ {
            "type" : "Form",
            "id" : "fa5a8fb4-b44c-4a11-b436-6816d84b7f52",
            "fieldName" : "externalDiameter",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "030df97c-5dbd-4a74-b0cf-44a52843d3b0",
            "fieldName" : "wallThickness",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7482e385-2804-4a46-ba4c-45823309d458",
            "fieldName" : "specifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3873f982-1d3a-41ff-bf2a-7767099c6962",
            "fieldName" : "processCorrelation_ProcessCorrelation_MomProcessName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "大工序(工序关联)"
            }
          }, {
            "type" : "Form",
            "id" : "8c79f897-8f10-4808-901a-7d39ac9b8629",
            "fieldName" : "standardProcess_StandardProcess_MomProcessName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "标准工序"
            }
          }, {
            "type" : "Form",
            "id" : "6fa49272-76d9-49c2-9944-e949ab06bfa8",
            "fieldName" : "coefficient1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "71e7954f-1ece-42c6-bdca-2a5d2049b5b9",
            "fieldName" : "coefficient2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1bf828ec-d174-4a7a-bc0b-454d56958715",
            "fieldName" : "momLength",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "cfe35711-12e2-4450-ac11-52a712693a4c",
            "fieldName" : "momWidth",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "fd507a19-2de0-4743-9f6b-95b827749192",
            "fieldName" : "momHeight",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "Filter1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : true,
            "pageSize" : 20,
            "pageList" : "10,20,30,50,100"
          },
          "enableValidation" : false,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "Filter1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-section",
              "type" : "Section",
              "appearance" : {
                "class" : "f-section-scheme f-section-in-managelist"
              },
              "size" : null,
              "fill" : false,
              "expanded" : true,
              "showHeader" : false,
              "contents" : [ {
                "id" : "query-scheme-1",
                "type" : "QueryScheme",
                "appearance" : null,
                "fieldConfigs" : [ {
                  "id" : "d1dec88f-8880-4aef-b0d4-be2f67dc95e6",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "d1dec88f-8880-4aef-b0d4-be2f67dc95e6",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "80ed5213-4b68-4eca-8b37-2e206798a5cc",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "80ed5213-4b68-4eca-8b37-2e206798a5cc",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "fa5a8fb4-b44c-4a11-b436-6816d84b7f52",
                  "labelCode" : "ExternalDiameter",
                  "code" : "ExternalDiameter",
                  "name" : "外径",
                  "control" : {
                    "id" : "fa5a8fb4-b44c-4a11-b436-6816d84b7f52",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "030df97c-5dbd-4a74-b0cf-44a52843d3b0",
                  "labelCode" : "WallThickness",
                  "code" : "WallThickness",
                  "name" : "壁厚",
                  "control" : {
                    "id" : "030df97c-5dbd-4a74-b0cf-44a52843d3b0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7482e385-2804-4a46-ba4c-45823309d458",
                  "labelCode" : "Specifications",
                  "code" : "Specifications",
                  "name" : "规格",
                  "control" : {
                    "id" : "7482e385-2804-4a46-ba4c-45823309d458",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a7b38d6c-3919-48fc-ad7d-5327943f1b10",
                  "labelCode" : "ProcessCorrelation.ProcessCorrelation",
                  "code" : "ProcessCorrelation",
                  "name" : "工序关联",
                  "control" : {
                    "id" : "a7b38d6c-3919-48fc-ad7d-5327943f1b10",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4878a965-0a73-44c6-90d4-cae2f30650af",
                  "labelCode" : "ProcessCorrelation.ProcessCorrelation_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "4878a965-0a73-44c6-90d4-cae2f30650af",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3873f982-1d3a-41ff-bf2a-7767099c6962",
                  "labelCode" : "ProcessCorrelation.ProcessCorrelation_MomProcessName",
                  "code" : "MomProcessName",
                  "name" : "工序名称",
                  "control" : {
                    "id" : "3873f982-1d3a-41ff-bf2a-7767099c6962",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b4d4ed0b-94b6-403a-807d-0f85e627a336",
                  "labelCode" : "StandardProcess.StandardProcess",
                  "code" : "StandardProcess",
                  "name" : "标准工序",
                  "control" : {
                    "id" : "b4d4ed0b-94b6-403a-807d-0f85e627a336",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "381bfdf4-a1c8-4fed-b505-584d0dde8024",
                  "labelCode" : "StandardProcess.StandardProcess_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "381bfdf4-a1c8-4fed-b505-584d0dde8024",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8c79f897-8f10-4808-901a-7d39ac9b8629",
                  "labelCode" : "StandardProcess.StandardProcess_MomProcessName",
                  "code" : "MomProcessName",
                  "name" : "工序名称",
                  "control" : {
                    "id" : "8c79f897-8f10-4808-901a-7d39ac9b8629",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6fa49272-76d9-49c2-9944-e949ab06bfa8",
                  "labelCode" : "Coefficient1",
                  "code" : "Coefficient1",
                  "name" : "系数1",
                  "control" : {
                    "id" : "6fa49272-76d9-49c2-9944-e949ab06bfa8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "71e7954f-1ece-42c6-bdca-2a5d2049b5b9",
                  "labelCode" : "Coefficient2",
                  "code" : "Coefficient2",
                  "name" : "系数2",
                  "control" : {
                    "id" : "71e7954f-1ece-42c6-bdca-2a5d2049b5b9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "19bb375e-d3b1-4d1e-9856-572f44db0779",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "19bb375e-d3b1-4d1e-9856-572f44db0779",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "2",
                    "enumValues" : [ {
                      "value" : true,
                      "name" : "true"
                    }, {
                      "value" : false,
                      "name" : "false"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "030df97c-5dbd-4a74-b0cf-44a52843d3b0",
                  "labelCode" : "WallThickness",
                  "code" : "WallThickness",
                  "name" : "壁厚",
                  "control" : {
                    "id" : "030df97c-5dbd-4a74-b0cf-44a52843d3b0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "fa5a8fb4-b44c-4a11-b436-6816d84b7f52",
                  "labelCode" : "ExternalDiameter",
                  "code" : "ExternalDiameter",
                  "name" : "外径",
                  "control" : {
                    "id" : "fa5a8fb4-b44c-4a11-b436-6816d84b7f52",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7482e385-2804-4a46-ba4c-45823309d458",
                  "labelCode" : "Specifications",
                  "code" : "Specifications",
                  "name" : "规格",
                  "control" : {
                    "id" : "7482e385-2804-4a46-ba4c-45823309d458",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3873f982-1d3a-41ff-bf2a-7767099c6962",
                  "labelCode" : "ProcessCorrelation.ProcessCorrelation_MomProcessName",
                  "code" : "MomProcessName",
                  "name" : "工序名称",
                  "control" : {
                    "id" : "3873f982-1d3a-41ff-bf2a-7767099c6962",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8c79f897-8f10-4808-901a-7d39ac9b8629",
                  "labelCode" : "StandardProcess.StandardProcess_MomProcessName",
                  "code" : "MomProcessName",
                  "name" : "工序名称",
                  "control" : {
                    "id" : "8c79f897-8f10-4808-901a-7d39ac9b8629",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "PerformanceAllocation",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "onQuery" : "Filter1",
                "isControlInline" : true,
                "visible" : true,
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选"
              } ],
              "visible" : true,
              "mainTitle" : "主标题",
              "subTitle" : "",
              "headerClass" : "",
              "titleClass" : "",
              "extendedHeaderAreaClass" : "",
              "toolbarClass" : "",
              "extendedAreaClass" : "",
              "contentTemplateClass" : "",
              "enableMaximize" : false,
              "enableAccordion" : true,
              "accordionMode" : "default",
              "headerTemplate" : "",
              "titleTemplate" : "",
              "extendedHeaderAreaTemplate" : "",
              "toolbarTemplate" : "",
              "extendedAreaTemplate" : "",
              "isScrollSpyItem" : false,
              "toolbar" : {
                "type" : "SectionToolbar",
                "position" : "inHead",
                "contents" : [ ]
              }
            }, {
              "id" : "page-header",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-header"
              },
              "size" : null,
              "contents" : [ {
                "id" : "header-nav",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-page-header-base"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "header-title-container",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-title"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "page-header-title",
                    "type" : "HtmlTemplate",
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'绩效配置管理'}}</h4>"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
                }, {
                  "id" : "page-header-toolbar",
                  "type" : "ToolBar",
                  "appearance" : {
                    "class" : "col-7 f-toolbar"
                  },
                  "size" : null,
                  "items" : [ {
                    "id" : "button-add",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canAdd']",
                    "text" : "新增",
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "rootviewmodelmymethod1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canView']",
                    "text" : "查看",
                    "visible" : true,
                    "click" : "rootviewmodelmymethod2",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : true,
                    "click" : "rootviewmodelRemoveRows1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  } ],
                  "visible" : true,
                  "buttonSize" : "default",
                  "popDirection" : "default"
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "isLikeCardContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false
            }, {
              "id" : "page-main",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true
              }, {
                "id" : "modalcontainer_2586",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "PerformanceAllocationWH-a87r-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "PerformanceAllocationWH-a87r-component-PerformanceAllocationWH-root-component"
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
          } ],
          "appearance" : null,
          "visible" : true,
          "afterViewInit" : null
        }, {
          "id" : "data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "",
          "contents" : [ {
            "id" : "data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-managelist"
            },
            "size" : null,
            "mainTitle" : "",
            "subTitle" : "",
            "headerClass" : "",
            "titleClass" : "",
            "extendedHeaderAreaClass" : "",
            "toolbarClass" : "",
            "extendedAreaClass" : "",
            "contentTemplateClass" : "",
            "fill" : true,
            "expanded" : true,
            "enableMaximize" : true,
            "enableAccordion" : true,
            "accordionMode" : "default",
            "showHeader" : false,
            "headerTemplate" : "",
            "titleTemplate" : "",
            "extendedHeaderAreaTemplate" : "",
            "toolbarTemplate" : "",
            "extendedAreaTemplate" : "",
            "contents" : [ {
              "id" : "dataGrid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dgmomglhqyjxpzs",
              "fields" : [ {
                "id" : "externalDiameter_fa5a8fb4_7klp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "外径",
                "captionTemplate" : null,
                "dataField" : "externalDiameter",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "externalDiameter",
                  "field" : "fa5a8fb4-b44c-4a11-b436-6816d84b7f52",
                  "fullPath" : "ExternalDiameter"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "wallThickness_030df97c_8cwt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚",
                "captionTemplate" : null,
                "dataField" : "wallThickness",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "wallThickness",
                  "field" : "030df97c-5dbd-4a74-b0cf-44a52843d3b0",
                  "fullPath" : "WallThickness"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "specifications_7482e385_cmjd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "specifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "specifications",
                  "field" : "7482e385-2804-4a46-ba4c-45823309d458",
                  "fullPath" : "Specifications"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "processCorrelation_ProcessCorrelation_MomProcessName_3873f982_ddfp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "大工序(工序关联)",
                "captionTemplate" : null,
                "dataField" : "processCorrelation.processCorrelation_MomProcessName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "processCorrelation_ProcessCorrelation_MomProcessName",
                  "field" : "3873f982-1d3a-41ff-bf2a-7767099c6962",
                  "fullPath" : "ProcessCorrelation.ProcessCorrelation_MomProcessName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 160
                },
                "displayTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "standardProcess_StandardProcess_MomProcessName_8c79f897_18os",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "标准工序",
                "captionTemplate" : null,
                "dataField" : "standardProcess.standardProcess_MomProcessName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "standardProcess_StandardProcess_MomProcessName",
                  "field" : "8c79f897-8f10-4808-901a-7d39ac9b8629",
                  "fullPath" : "StandardProcess.StandardProcess_MomProcessName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "coefficient1_6fa49272_cal7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "系数1",
                "captionTemplate" : null,
                "dataField" : "coefficient1",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "coefficient1",
                  "field" : "6fa49272-76d9-49c2-9944-e949ab06bfa8",
                  "fullPath" : "Coefficient1"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "coefficient2_71e7954f_xm7h",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "系数2",
                "captionTemplate" : null,
                "dataField" : "coefficient2",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "coefficient2",
                  "field" : "71e7954f-1ece-42c6-bdca-2a5d2049b5b9",
                  "fullPath" : "Coefficient2"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momLength_1bf828ec_v6jj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "长度",
                "binding" : {
                  "type" : "Form",
                  "path" : "momLength",
                  "field" : "1bf828ec-d174-4a7a-bc0b-454d56958715",
                  "fullPath" : "MomLength"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momLength",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momWidth_cfe35711_31et",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "宽度",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWidth",
                  "field" : "cfe35711-12e2-4450-ac11-52a712693a4c",
                  "fullPath" : "MomWidth"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momWidth",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              }, {
                "id" : "momHeight_fd507a19_z0fe",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "高度",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHeight",
                  "field" : "fd507a19-2de0-4743-9f6b-95b827749192",
                  "fullPath" : "MomHeight"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momHeight",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date"
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : true,
              "selectable" : null,
              "showCheckbox" : true,
              "showAllCheckbox" : true,
              "checkOnSelect" : false,
              "selectOnCheck" : false,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "fitColumns" : true,
              "autoFitColumns" : false,
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : "ChangePage1",
              "onSelectionChange" : "",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "pageChange" : "ChangePage1",
              "pageSizeChanged" : "ChangePage1",
              "styler" : "",
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "showLineNumber" : true,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "showFooter" : false,
              "footerTemplate" : "",
              "footerDataFrom" : "client",
              "footerDataCommand" : null,
              "enableFilterRow" : false,
              "remoteFilter" : false,
              "showFilterBar" : false,
              "useControlPanel" : false,
              "autoHeight" : false,
              "showSelectedList" : false,
              "selectedItemFormatter" : null,
              "lineNumberWidth" : 36,
              "enableMorePageSelect" : false,
              "pagination" : true,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : false,
              "editable" : null,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "footerHeight" : 29,
              "filterType" : "none",
              "enableSmartFilter" : false,
              "lineNumberTitle" : "",
              "rowClick" : null,
              "headerWrap" : false,
              "emptyTemplate" : null,
              "emptyDataHeight" : 36,
              "maxHeight" : 300,
              "rowHeight" : 30,
              "enableHighlightCell" : false,
              "enableEditCellStyle" : false,
              "showRowGroupPanel" : false,
              "enableDragColumn" : false,
              "groupSummaryPosition" : "groupFooterRow",
              "clearSelectionsWhenDataIsEmpty" : true,
              "keepSelect" : true,
              "enableEditByCard" : "none",
              "visible" : true,
              "showGotoInput" : false,
              "scrollBarShowMode" : "auto",
              "showScrollArrow" : false,
              "footerPosition" : "bottom",
              "footerStyler" : null,
              "selectOnEditing" : false,
              "selectionMode" : "default",
              "enableContextMenu" : false,
              "disableGroupOnEditing" : true,
              "enableSimpleMode" : false,
              "enableScheme" : false,
              "beforeEdit" : null,
              "nowrap" : true,
              "mergeCell" : false,
              "remoteSort" : false,
              "columnSorted" : null,
              "enableHeaderGroup" : false,
              "headerGroup" : null,
              "AutoColumnWidthUseDblclick" : true,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20
            } ],
            "visible" : true,
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            }
          } ],
          "visible" : true,
          "afterViewInit" : null
        } ],
        "webcmds" : [ {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "handler" : "Load"
          }, {
            "host" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "handler" : "Search"
          }, {
            "host" : "77556491-41c0-4356-8ccf-25e39817060e",
            "handler" : "Add"
          }, {
            "host" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "handler" : "View"
          }, {
            "host" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "handler" : "Edit"
          }, {
            "host" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "handler" : "RemoveRows"
          }, {
            "host" : "1a1b7c33-38f0-469f-a017-223086ee6259",
            "handler" : "ChangePage"
          }, {
            "host" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "handler" : "Remove"
          }, {
            "host" : "70884549-b6cd-4d04-bf16-73bfa1500d33",
            "handler" : "RemoveRows"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "4acfa3fc-8d2f-4011-a172-700b22c40599",
            "handler" : "openDialog"
          }, {
            "host" : "ba127687-b72d-497a-aa15-e450df763672",
            "handler" : "openDialog"
          }, {
            "host" : "8fb34bc9-947e-4764-a82a-853f5522dd14",
            "handler" : "openDialog"
          } ]
        }, {
          "id" : "f5ffc501-fc17-4646-b9a6-07fcfbacefc3",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGJTWH/bo-dgmomglhqywgjtwh-front/metadata/components",
          "name" : "PerformanceAllocation_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "9b52694a-7d9b-495b-a9a0-b37af9a0099d",
            "handler" : "mymethod"
          }, {
            "host" : "46d6e586-e946-46c8-ba0e-3792138ecf86",
            "handler" : "mymethod"
          } ],
          "code" : "PerformanceAllocation_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqywgjtwh-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ ],
          "commands" : [ {
            "code" : "load",
            "name" : "load",
            "command" : "Load1",
            "path" : "root-viewmodel.Load1",
            "componentId" : "root-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "PerformanceAllocationWH-a87r-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "PerformanceAllocation",
          "invoke" : "load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "9d5a7a2d-2d6b-4884-8b5b-3814cf7455bd",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-1",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onQuery",
                "name" : "查询事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
                "label" : "Filter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
                  "defaultValue" : null
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "label" : "LoadCommands",
                "name" : "数据加载相关命令"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-add",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "4acfa3fc-8d2f-4011-a172-700b22c40599",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"400\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_2586",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndAdd1\"}",
                  "defaultValue" : null
                } ],
                "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "label" : "DialogController",
                "name" : "弹窗控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-edit",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "9b52694a-7d9b-495b-a9a0-b37af9a0099d",
                "label" : "rootviewmodelmymethod1",
                "name" : "选择单条数据1",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog2",
                  "defaultValue" : null
                } ],
                "cmpId" : "f5ffc501-fc17-4646-b9a6-07fcfbacefc3",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "f5ffc501-fc17-4646-b9a6-07fcfbacefc3",
                "label" : "PerformanceAllocation_frm_Controller",
                "name" : "绩效配置管理_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-view",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "46d6e586-e946-46c8-ba0e-3792138ecf86",
                "label" : "rootviewmodelmymethod2",
                "name" : "选择单条数据2",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog3",
                  "defaultValue" : null
                } ],
                "cmpId" : "f5ffc501-fc17-4646-b9a6-07fcfbacefc3",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "f5ffc501-fc17-4646-b9a6-07fcfbacefc3",
                "label" : "PerformanceAllocation_frm_Controller",
                "name" : "绩效配置管理_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-delete",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "70884549-b6cd-4d04-bf16-73bfa1500d33",
                "label" : "rootviewmodelRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/#{data-grid-component}/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{data-grid-component}",
                  "defaultValue" : null
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "root-component",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onInit",
                "name" : "初始化事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
                "label" : "Filter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
                  "defaultValue" : null
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "label" : "LoadCommands",
                "name" : "数据加载相关命令"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "pageChange",
                "name" : "切换页码事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageSizeChanged",
                "name" : "分页条数变化事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            }, {
              "event" : {
                "label" : "scrollYLoad",
                "name" : "滚动加载事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            } ]
          }
        } ],
        "externalComponents" : [ {
          "id" : "PerformanceAllocationWH-a87r-component",
          "uri" : "3e4a3591-7b06-426f-85e0-7e34e4014e39",
          "name" : "绩效配置维护页面",
          "code" : "PerformanceAllocationWH",
          "fileName" : "PerformanceAllocationWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGJTWH/bo-dgmomglhqywgjtwh-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveclick",
              "name" : "saveclick",
              "event" : "click",
              "path" : "root-component.root-layout.page-layout.page-container.footer-buttons.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_2586",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqywgjtwh-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        } ],
        "isComposedFrm" : true
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : false
      }
    },
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGJTWH/bo-dgmomglhqywgjtwh-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}