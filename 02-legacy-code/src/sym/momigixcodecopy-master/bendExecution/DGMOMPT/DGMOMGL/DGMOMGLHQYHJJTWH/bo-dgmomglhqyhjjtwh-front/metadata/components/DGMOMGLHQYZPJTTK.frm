{
  "Header" : {
    "Code" : "DGMOMGLHQYZPJTTK",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
    "CertId" : null,
    "Name" : "装配简图图库",
    "FileName" : "DGMOMGLHQYZPJTTK.frm",
    "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132",
    "Language" : null,
    "Extendable" : false,
    "ID" : "75838d8a-8d6c-411d-b131-7ad55aa6de58",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "afdd1298-b489-4f5b-8136-295c573539f4",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
      "Code" : "DGMOMGLHQYZPJTTK.frm",
      "Name" : "DGMOMGLHQYZPJTTK.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "75838d8a-8d6c-411d-b131-7ad55aa6de58",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYZPJTTK",
        "code" : "DGMOMGLHQYZPJTTK",
        "name" : "装配简图图库",
        "caption" : "装配简图图库",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-03-19T05:53:43.635Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "9890f468-3dfd-4e65-9216-72e5a80ddaf5",
          "eapiCode" : "DGMOMGLHQYZPJTTK_frm",
          "eapiName" : "装配简图图库_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
          "name" : "装配简图图库_frm",
          "id" : "b13807a1-1a52-4acd-a195-5b50954c5f45",
          "entities" : [ {
            "name" : "装配简图",
            "id" : "e016a606-3fc1-4100-b414-979006bc9870",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "multiLanguage" : false,
                "name" : "主键",
                "id" : "73e5d149-2c20-43e3-b6ff-1073bd93b0e1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "73e5d149-2c20-43e3-b6ff-1073bd93b0e1",
                "label" : "id",
                "bindingPath" : "id",
                "bindingField" : "id",
                "code" : "ID"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "版本",
                "id" : "698a6d0e-5c34-4f3e-b10c-c658140686a6",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "698a6d0e-5c34-4f3e-b10c-c658140686a6",
                "label" : "version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "code" : "Version"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "简图名称",
                "id" : "f4dc733f-7dda-426d-8b14-0a1099c70a5a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "DiagramName",
                "originalId" : "f4dc733f-7dda-426d-8b14-0a1099c70a5a",
                "label" : "diagramName",
                "bindingPath" : "diagramName",
                "bindingField" : "diagramName",
                "code" : "DiagramName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "简图编号",
                "id" : "1a1fe30e-7413-4d22-a1d7-8e4b78370155",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "DiagramCode",
                "originalId" : "1a1fe30e-7413-4d22-a1d7-8e4b78370155",
                "label" : "diagramCode",
                "bindingPath" : "diagramCode",
                "bindingField" : "diagramCode",
                "code" : "DiagramCode"
              }, {
                "$type" : "ComplexField",
                "name" : "简图上传",
                "id" : "35ced85a-41f4-4c13-9a92-e13f4ec99972",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AttachmentInfo35ce",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "附件Id",
                    "id" : "35ced85a-4fd6-49ff-a18a-f466a068f905",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "DiagramFileUP.AttachmentId",
                    "originalId" : "ff73a947-4fd6-49ff-a18a-f466a068f905",
                    "label" : "attachmentId",
                    "bindingPath" : "diagramFileUP.attachmentId",
                    "bindingField" : "diagramFileUP_AttachmentId",
                    "code" : "AttachmentId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "附件名称",
                    "id" : "35ced85a-1497-4526-86f9-290aab400e0b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 128,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "DiagramFileUP.FileName",
                    "originalId" : "026b07a9-1497-4526-86f9-290aab400e0b",
                    "label" : "fileName",
                    "bindingPath" : "diagramFileUP.fileName",
                    "bindingField" : "diagramFileUP_FileName",
                    "code" : "FileName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "附件大小",
                    "id" : "35ced85a-dd56-4cab-a54b-577a65f9eb6e",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 128,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 8
                    },
                    "path" : "DiagramFileUP.FileSize",
                    "originalId" : "6369fb66-dd56-4cab-a54b-577a65f9eb6e",
                    "label" : "fileSize",
                    "bindingPath" : "diagramFileUP.fileSize",
                    "bindingField" : "diagramFileUP_FileSize",
                    "code" : "FileSize"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "附件上传时间",
                    "id" : "35ced85a-a1f5-4f6c-9c82-ddb10864c652",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "DiagramFileUP.FileCreateTime",
                    "originalId" : "ff677864-a1f5-4f6c-9c82-ddb10864c652",
                    "label" : "fileCreateTime",
                    "bindingPath" : "diagramFileUP.fileCreateTime",
                    "bindingField" : "diagramFileUP_FileCreateTime",
                    "code" : "FileCreateTime"
                  } ],
                  "displayName" : "附件信息"
                },
                "path" : "DiagramFileUP",
                "originalId" : "35ced85a-41f4-4c13-9a92-e13f4ec99972",
                "label" : "diagramFileUP",
                "bindingPath" : "diagramFileUP",
                "bindingField" : "diagramFileUP",
                "code" : "DiagramFileUP"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "简图图片",
                "id" : "0860ee7b-b8a4-4168-a569-10ad23900906",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "DiagramFileimg",
                "originalId" : "0860ee7b-b8a4-4168-a569-10ad23900906",
                "label" : "diagramFileimg",
                "bindingPath" : "diagramFileimg",
                "bindingField" : "diagramFileimg",
                "code" : "DiagramFileimg"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "数据新增和更新的人和时间",
                "id" : "fdac0b52-be87-4e4b-beb8-65af1d002b7b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCreateEdit",
                "originalId" : "fdac0b52-be87-4e4b-beb8-65af1d002b7b",
                "label" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "code" : "MomCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "c1e2df26-8662-49e5-817d-65016653f54c",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomlsAbandon",
                "originalId" : "c1e2df26-8662-49e5-817d-65016653f54c",
                "label" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "bindingField" : "momlsAbandon",
                "code" : "MomlsAbandon"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "eccfb600-c61c-4490-9813-a095d72ec2a2",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "originalId" : "eccfb600-c61c-4490-9813-a095d72ec2a2",
                "label" : "momDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "code" : "MomDataState"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "name" : "DGMOMHQYZPJT",
              "displayName" : "装配简图"
            },
            "label" : "dgmomhqyzpjts",
            "code" : "DGMOMHQYZPJT"
          } ],
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYZPJTTK_frm",
          "variables" : [ ],
          "code" : "DGMOMGLHQYZPJTTK_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          }
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLHQYZPJTTK_state_machine",
          "name" : "装配简图图库_frm",
          "uri" : "728f78a2-3ba0-41bc-b42b-369a7fbb3a00",
          "code" : "DGMOMGLHQYZPJTTK_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "装配简图",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLHQYZPJTTK_state_machine",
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
            "id" : "9a51b1d8-367c-4ede-97f6-95dcd7a58fc7",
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
              "value" : "Load1",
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
            "id" : "52c78bef-9d23-4b94-a253-f49a0a995e93",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"cancelChanges\":true,\"width\":\"1200\",\"height\":\"800\",\"title\":\"\"}"
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_0638"
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"LoadAndAdd1\"}"
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "4f66c68f-421b-43ec-a22a-afe37ddf93cd",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"cancelChanges\":true,\"width\":\"1200\",\"height\":\"800\",\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_0638",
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
            "isInvalid" : false
          }, {
            "id" : "190eadc2-ca40-4a18-8315-3f4b6553a394",
            "code" : "rootviewmodelopenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"cancelChanges\":true,\"width\":\"1200\",\"height\":\"800\",\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_0638",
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
            "isInvalid" : false
          }, {
            "id" : "dbc9fb99-61a8-4e62-b0ce-e4d69385754b",
            "code" : "rootviewmodelmymethod1",
            "name" : "自定义调用弹窗1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog2"
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "b3c9d917-0af0-4055-992d-89bc80f60de0",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "ebd63caf-9a95-485e-a957-005097aecf96",
            "code" : "rootviewmodelmymethod2",
            "name" : "自定义调用弹窗2",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog3"
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "b3c9d917-0af0-4055-992d-89bc80f60de0",
            "isInvalid" : false,
            "isNewGenerated" : false,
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
          "name" : "装配简图",
          "fields" : [ {
            "type" : "Form",
            "id" : "f4dc733f-7dda-426d-8b14-0a1099c70a5a",
            "fieldName" : "diagramName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1a1fe30e-7413-4d22-a1d7-8e4b78370155",
            "fieldName" : "diagramCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0860ee7b-b8a4-4168-a569-10ad23900906",
            "fieldName" : "diagramFileimg",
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
                  "id" : "73e5d149-2c20-43e3-b6ff-1073bd93b0e1",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "73e5d149-2c20-43e3-b6ff-1073bd93b0e1",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "698a6d0e-5c34-4f3e-b10c-c658140686a6",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "698a6d0e-5c34-4f3e-b10c-c658140686a6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "f4dc733f-7dda-426d-8b14-0a1099c70a5a",
                  "labelCode" : "DiagramName",
                  "code" : "DiagramName",
                  "name" : "简图名称",
                  "control" : {
                    "id" : "f4dc733f-7dda-426d-8b14-0a1099c70a5a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1a1fe30e-7413-4d22-a1d7-8e4b78370155",
                  "labelCode" : "DiagramCode",
                  "code" : "DiagramCode",
                  "name" : "简图编号",
                  "control" : {
                    "id" : "1a1fe30e-7413-4d22-a1d7-8e4b78370155",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "35ced85a-4fd6-49ff-a18a-f466a068f905",
                  "labelCode" : "DiagramFileUP.AttachmentId",
                  "code" : "AttachmentId",
                  "name" : "附件Id",
                  "control" : {
                    "id" : "35ced85a-4fd6-49ff-a18a-f466a068f905",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "35ced85a-1497-4526-86f9-290aab400e0b",
                  "labelCode" : "DiagramFileUP.FileName",
                  "code" : "FileName",
                  "name" : "附件名称",
                  "control" : {
                    "id" : "35ced85a-1497-4526-86f9-290aab400e0b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "35ced85a-dd56-4cab-a54b-577a65f9eb6e",
                  "labelCode" : "DiagramFileUP.FileSize",
                  "code" : "FileSize",
                  "name" : "附件大小",
                  "control" : {
                    "id" : "35ced85a-dd56-4cab-a54b-577a65f9eb6e",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 8,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "35ced85a-a1f5-4f6c-9c82-ddb10864c652",
                  "labelCode" : "DiagramFileUP.FileCreateTime",
                  "code" : "FileCreateTime",
                  "name" : "附件上传时间",
                  "control" : {
                    "id" : "35ced85a-a1f5-4f6c-9c82-ddb10864c652",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "FileCreateTime",
                    "endFieldCode" : "FileCreateTime"
                  }
                }, {
                  "id" : "0860ee7b-b8a4-4168-a569-10ad23900906",
                  "labelCode" : "DiagramFileimg",
                  "code" : "DiagramFileimg",
                  "name" : "简图图片",
                  "control" : {
                    "id" : "0860ee7b-b8a4-4168-a569-10ad23900906",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "fdac0b52-be87-4e4b-beb8-65af1d002b7b",
                  "labelCode" : "MomCreateEdit",
                  "code" : "MomCreateEdit",
                  "name" : "数据新增和更新的人和时间",
                  "control" : {
                    "id" : "fdac0b52-be87-4e4b-beb8-65af1d002b7b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c1e2df26-8662-49e5-817d-65016653f54c",
                  "labelCode" : "MomlsAbandon",
                  "code" : "MomlsAbandon",
                  "name" : "是否弃用(0:否，1: 是)",
                  "control" : {
                    "id" : "c1e2df26-8662-49e5-817d-65016653f54c",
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
                }, {
                  "id" : "eccfb600-c61c-4490-9813-a095d72ec2a2",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "eccfb600-c61c-4490-9813-a095d72ec2a2",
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
                  "id" : "f4dc733f-7dda-426d-8b14-0a1099c70a5a",
                  "labelCode" : "DiagramName",
                  "code" : "DiagramName",
                  "name" : "简图名称",
                  "control" : {
                    "id" : "f4dc733f-7dda-426d-8b14-0a1099c70a5a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1a1fe30e-7413-4d22-a1d7-8e4b78370155",
                  "labelCode" : "DiagramCode",
                  "code" : "DiagramCode",
                  "name" : "简图编号",
                  "control" : {
                    "id" : "1a1fe30e-7413-4d22-a1d7-8e4b78370155",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "DGMOMGLHQYZPJTTK",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'装配简图图库'}}</h4>"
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
                "id" : "modalcontainer_0638",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "DGMOMGLHQYZPJTWH-x5d7-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "DGMOMGLHQYZPJTWH-x5d7-component-DGMOMGLHQYZPJTWH-root-component"
              }, {
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true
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
              "dataSource" : "dgmomhqyzpjts",
              "fields" : [ {
                "id" : "diagramName_f4dc733f_5zew",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "简图名称",
                "captionTemplate" : null,
                "dataField" : "diagramName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "diagramName",
                  "field" : "f4dc733f-7dda-426d-8b14-0a1099c70a5a",
                  "fullPath" : "DiagramName"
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
                "id" : "diagramCode_1a1fe30e_lfoo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "简图编号",
                "captionTemplate" : null,
                "dataField" : "diagramCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "diagramCode",
                  "field" : "1a1fe30e-7413-4d22-a1d7-8e4b78370155",
                  "fullPath" : "DiagramCode"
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
                "id" : "diagramFileimg_0860ee7b_p14a",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "简图图片",
                "binding" : {
                  "type" : "Form",
                  "path" : "diagramFileimg",
                  "field" : "0860ee7b-b8a4-4168-a569-10ad23900906",
                  "fullPath" : "DiagramFileimg"
                },
                "appearance" : null,
                "size" : {
                  "width" : 250
                },
                "readonly" : false,
                "dataField" : "diagramFileimg",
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
                "localizationType" : "Date",
                "colTemplate" : "<img src=\"{{ ctx.rowData['diagramFileUP']? (ctx.rowData['diagramFileUP']['attachmentId'] | imageIdToUrl): '' }}\"  style=\"width: 100%\">"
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
              "showLineNumber" : false,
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
              "rowHeight" : 50,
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
            "host" : "e19b9297-c540-4931-b466-278949ba5335",
            "handler" : "RemoveRows"
          }, {
            "host" : "9a51b1d8-367c-4ede-97f6-95dcd7a58fc7",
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
          "id" : "b3c9d917-0af0-4055-992d-89bc80f60de0",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-front/metadata/components",
          "name" : "DGMOMGLHQYZPJTTK_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "dbc9fb99-61a8-4e62-b0ce-e4d69385754b",
            "handler" : "mymethod"
          }, {
            "host" : "ebd63caf-9a95-485e-a957-005097aecf96",
            "handler" : "mymethod"
          } ],
          "code" : "DGMOMGLHQYZPJTTK_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "52c78bef-9d23-4b94-a253-f49a0a995e93",
            "handler" : "openDialog"
          }, {
            "host" : "4f66c68f-421b-43ec-a22a-afe37ddf93cd",
            "handler" : "openDialog"
          }, {
            "host" : "190eadc2-ca40-4a18-8315-3f4b6553a394",
            "handler" : "openDialog"
          } ]
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyhjjtwh-front",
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
          "sourceComponent" : "DGMOMGLHQYZPJTWH-x5d7-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "DGMOMGLHQYZPJTTK",
          "invoke" : "load",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "75838d8a-8d6c-411d-b131-7ad55aa6de58",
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
                "id" : "52c78bef-9d23-4b94-a253-f49a0a995e93",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"cancelChanges\":true,\"width\":\"1200\",\"height\":\"800\",\"title\":\"\"}"
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_0638"
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"LoadAndAdd1\"}"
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
                "id" : "dbc9fb99-61a8-4e62-b0ce-e4d69385754b",
                "label" : "rootviewmodelmymethod1",
                "name" : "自定义调用弹窗1",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog2"
                } ],
                "cmpId" : "b3c9d917-0af0-4055-992d-89bc80f60de0",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "b3c9d917-0af0-4055-992d-89bc80f60de0",
                "label" : "DGMOMGLHQYZPJTTK_frm_Controller",
                "name" : "装配简图图库_frm_Controller"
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
                "id" : "ebd63caf-9a95-485e-a957-005097aecf96",
                "label" : "rootviewmodelmymethod2",
                "name" : "自定义调用弹窗2",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog3"
                } ],
                "cmpId" : "b3c9d917-0af0-4055-992d-89bc80f60de0",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "b3c9d917-0af0-4055-992d-89bc80f60de0",
                "label" : "DGMOMGLHQYZPJTTK_frm_Controller",
                "name" : "装配简图图库_frm_Controller"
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
                "id" : "9a51b1d8-367c-4ede-97f6-95dcd7a58fc7",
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
                  "value" : "Load1",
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
          "id" : "DGMOMGLHQYZPJTWH-x5d7-component",
          "uri" : "498016aa-9658-45f3-a67f-eebc52849a38",
          "name" : "装配简图维护",
          "code" : "DGMOMGLHQYZPJTWH",
          "fileName" : "DGMOMGLHQYZPJTWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveclick",
              "name" : "点击保存",
              "event" : "click",
              "path" : "root-component.root-layout.page-layout.page-container.footer-buttons.button-save",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_0638",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqyhjjtwh-front",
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}