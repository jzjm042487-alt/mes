{
  "Header" : {
    "Code" : "LJTHHelpList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
    "CertId" : null,
    "Name" : "零件帮助列表",
    "FileName" : "LJTHHelpList.frm",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "44ecf90d-cb66-40ba-a5cc-475ea7551113",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "f31f6f7e-3ba3-474e-81ca-c4fe7c2e0027",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
      "Code" : "LJTHHelpList.frm",
      "Name" : "LJTHHelpList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "44ecf90d-cb66-40ba-a5cc-475ea7551113",
    "Contents" : {
      "module" : {
        "id" : "LJTHHelpList",
        "code" : "LJTHHelpList",
        "name" : "零件帮助列表",
        "caption" : "零件帮助列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-04-30T07:18:36.372Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "afbe3afa-6d87-453f-8495-63a76624643a",
          "eapiCode" : "LJTHHelpVo",
          "eapiName" : "零件帮助vo",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/bff",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front",
          "name" : "零件帮助vo",
          "id" : "dfb617ae-e454-4e72-baa6-d96fd4026533",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/LJTHHelpVo",
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "零件帮助vo",
            "id" : "0ccea2a3-ae87-4978-9ec5-247ccb2731ef",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "ID",
                "id" : "0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id",
                "code" : "ID"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "零件图号",
                "id" : "4e9b5cb2-1867-4075-9098-af6fc46bdc00",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "PartDrawingNumber",
                "originalId" : "4e9b5cb2-1867-4075-9098-af6fc46bdc00",
                "label" : "partDrawingNumber",
                "bindingField" : "partDrawingNumber",
                "bindingPath" : "partDrawingNumber",
                "code" : "PartDrawingNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "工艺路线",
                "id" : "96ff9ce9-ef35-4c09-bb99-4130d9b2663a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ProcessRouteLine",
                "originalId" : "96ff9ce9-ef35-4c09-bb99-4130d9b2663a",
                "label" : "processRouteLine",
                "bindingField" : "processRouteLine",
                "bindingPath" : "processRouteLine",
                "code" : "ProcessRouteLine"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "零件编码",
                "id" : "bb236412-e365-40d4-8b69-f3500ab7204e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "PartDrawingCode",
                "originalId" : "bb236412-e365-40d4-8b69-f3500ab7204e",
                "label" : "partDrawingCode",
                "bindingField" : "partDrawingCode",
                "bindingPath" : "partDrawingCode",
                "code" : "PartDrawingCode"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "零件名称",
                "id" : "bc36ada7-e5d0-4a8a-8b86-f97c63331eb1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "PartDrawingName",
                "originalId" : "bc36ada7-e5d0-4a8a-8b86-f97c63331eb1",
                "label" : "partDrawingName",
                "bindingField" : "partDrawingName",
                "bindingPath" : "partDrawingName",
                "code" : "PartDrawingName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "零件规格",
                "id" : "3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "PartSpecifications",
                "originalId" : "3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5",
                "label" : "partSpecifications",
                "bindingField" : "partSpecifications",
                "bindingPath" : "partSpecifications",
                "code" : "PartSpecifications"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "零件数量",
                "id" : "1da6dfac-4cd2-4fda-9757-51ccb403c6d5",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "PartNumber",
                "originalId" : "1da6dfac-4cd2-4fda-9757-51ccb403c6d5",
                "label" : "partNumber",
                "bindingField" : "partNumber",
                "bindingPath" : "partNumber",
                "code" : "PartNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "材料",
                "id" : "86594f87-9be8-46c7-8db3-5a6a485feac3",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomMaterial",
                "originalId" : "86594f87-9be8-46c7-8db3-5a6a485feac3",
                "label" : "momMaterial",
                "bindingField" : "momMaterial",
                "bindingPath" : "momMaterial",
                "code" : "MomMaterial"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "重量",
                "id" : "8eb00ac2-243e-4501-a6ce-9f492f8c0d34",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomWeight",
                "originalId" : "8eb00ac2-243e-4501-a6ce-9f492f8c0d34",
                "label" : "momWeight",
                "bindingField" : "momWeight",
                "bindingPath" : "momWeight",
                "code" : "MomWeight"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "name" : "部件图号",
                "id" : "6a17747b-d311-4e16-95b1-21f46027de9b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomPartNumber",
                "originalId" : "6a17747b-d311-4e16-95b1-21f46027de9b",
                "label" : "momPartNumber",
                "bindingField" : "momPartNumber",
                "bindingPath" : "momPartNumber",
                "code" : "MomPartNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "部件guid",
                "id" : "31e540bc-695f-4b4b-9b5d-3ec4e450d01c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBJGUID",
                "label" : "momBJGUID",
                "bindingField" : "momBJGUID",
                "bindingPath" : "momBJGUID",
                "originalId" : "31e540bc-695f-4b4b-9b5d-3ec4e450d01c",
                "code" : "MomBJGUID"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "name" : "LJTHHelpVo",
              "displayName" : "零件帮助vo"
            },
            "label" : "ljthHelpVos",
            "code" : "LJTHHelpVo"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "variables" : [ ],
          "code" : "LJTHHelpVo"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "LJTHHelpList_state_machine",
          "name" : "零件帮助列表_frm",
          "uri" : "df41b9e3-22cf-4f38-ba2e-3a7521d46d7b",
          "code" : "LJTHHelpList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "零件帮助vo",
          "fields" : [ ],
          "stateMachine" : "LJTHHelpList_state_machine",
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
            "id" : "199ede8e-558b-499a-bb83-a4a935bdc006",
            "code" : "rootviewmodelinit1",
            "name" : "init1",
            "params" : [ ],
            "handlerName" : "init",
            "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "bfe63f21-4cb8-492f-aa6e-e84ad3dd8ea2",
            "code" : "rootviewmodelinit21",
            "name" : "init21",
            "params" : [ ],
            "handlerName" : "init2",
            "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "5ed4c8b3-8f20-4746-9458-519734b088e3",
            "code" : "rootviewmodelFilter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "[{\"filterField\":\"MomPartNumber\",\"value\":\"{UISTATE~/#{root-component}/originalFilterConditionList}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":0,\"compare\":0,\"expresstype\":0}]",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "ee9e44b4-49a6-422b-b848-31888fc4310a",
            "code" : "toolBarItemClick",
            "name" : "确定点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "48ba60d7-4cac-4dd8-89b6-a72f977b2e41",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a002481c-befc-4a21-802b-287df5558b51",
            "code" : "rootviewmodelinit22",
            "name" : "init22",
            "params" : [ ],
            "handlerName" : "init2",
            "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "004c0f1c-8040-4384-8bbf-6ae742db47fb",
            "code" : "toolBarItemClick2",
            "name" : "按钮点击事件2",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1aae2dc1-59d4-467c-b8c8-3aefd756b8c5",
            "code" : "rootviewmodelrukusearch1",
            "name" : "入库搜索点击事件1",
            "params" : [ ],
            "handlerName" : "rukusearch",
            "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "24fd630e-566e-43a4-8913-67288d48660a",
            "code" : "rootviewmodeltuikusearch1",
            "name" : "退库搜索点击事件1",
            "params" : [ ],
            "handlerName" : "tuikusearch",
            "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "af8c2c73-086d-47ae-ba02-260851743b50",
            "code" : "partDrawingNamePreEventCmd",
            "name" : "零件名称帮助前事件",
            "params" : [ ],
            "handlerName" : "partDrawingNamePreEventCmd",
            "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ {
            "id" : "ad1250a9-fe0c-4dcf-81fe-9c2c52608c66",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          }, {
            "id" : "d1e13384-cf24-452c-badf-c493b5a925be",
            "code" : "selectdatas",
            "name" : "selectdatas",
            "type" : "Array",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "零件帮助vo",
          "fields" : [ {
            "type" : "Form",
            "id" : "4e9b5cb2-1867-4075-9098-af6fc46bdc00",
            "fieldName" : "partDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "96ff9ce9-ef35-4c09-bb99-4130d9b2663a",
            "fieldName" : "processRouteLine",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bb236412-e365-40d4-8b69-f3500ab7204e",
            "fieldName" : "partDrawingCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "bc36ada7-e5d0-4a8a-8b86-f97c63331eb1",
            "fieldName" : "partDrawingName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5",
            "fieldName" : "partSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1da6dfac-4cd2-4fda-9757-51ccb403c6d5",
            "fieldName" : "partNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "86594f87-9be8-46c7-8db3-5a6a485feac3",
            "fieldName" : "momMaterial",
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
              "value" : "datagridcomponentviewmodelinit21",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          }, {
            "id" : "42aafc7a-63bc-416a-89a3-d7be6a867053",
            "code" : "datagridcomponentviewmodelinit21",
            "name" : "init21",
            "params" : [ ],
            "handlerName" : "init2",
            "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          }, {
            "id" : "710c5b1f-f928-4500-be2c-a5478cd7b1b6",
            "code" : "datagridcomponentviewmodelinit22",
            "name" : "init22",
            "params" : [ ],
            "handlerName" : "init2",
            "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "data-grid-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : true,
            "pageSize" : 50,
            "pageList" : "50,100,200,500,2000"
          },
          "enableValidation" : false,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "rootviewmodelinit1",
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
                  "id" : "0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "ID",
                  "control" : {
                    "id" : "0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : "",
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : null,
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  }
                }, {
                  "id" : "4e9b5cb2-1867-4075-9098-af6fc46bdc00",
                  "labelCode" : "PartDrawingNumber",
                  "code" : "PartDrawingNumber",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "4e9b5cb2-1867-4075-9098-af6fc46bdc00",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "96ff9ce9-ef35-4c09-bb99-4130d9b2663a",
                  "labelCode" : "ProcessRouteLine",
                  "code" : "ProcessRouteLine",
                  "name" : "工艺路线",
                  "control" : {
                    "id" : "96ff9ce9-ef35-4c09-bb99-4130d9b2663a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bb236412-e365-40d4-8b69-f3500ab7204e",
                  "labelCode" : "PartDrawingCode",
                  "code" : "PartDrawingCode",
                  "name" : "零件编码",
                  "control" : {
                    "id" : "bb236412-e365-40d4-8b69-f3500ab7204e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bc36ada7-e5d0-4a8a-8b86-f97c63331eb1",
                  "labelCode" : "PartDrawingName",
                  "code" : "PartDrawingName",
                  "name" : "零件名称",
                  "control" : {
                    "id" : "bc36ada7-e5d0-4a8a-8b86-f97c63331eb1",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "d1bb6e14-c30e-46e0-ba36-7e25b72dd018",
                    "uri" : "LJTHHelpVo.partDrawingName",
                    "idField" : "id",
                    "valueField" : "plmName",
                    "textField" : "plmName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : true,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : 400,
                    "conditions" : [ ],
                    "pageList" : "50,100,200,500",
                    "pageSize" : 50,
                    "displayFields" : "",
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : null,
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    },
                    "preEventCmd" : "partDrawingNamePreEventCmd"
                  }
                }, {
                  "id" : "3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5",
                  "labelCode" : "PartSpecifications",
                  "code" : "PartSpecifications",
                  "name" : "零件规格",
                  "control" : {
                    "id" : "3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : "",
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : null,
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  }
                }, {
                  "id" : "1da6dfac-4cd2-4fda-9757-51ccb403c6d5",
                  "labelCode" : "PartNumber",
                  "code" : "PartNumber",
                  "name" : "零件数量",
                  "control" : {
                    "id" : "1da6dfac-4cd2-4fda-9757-51ccb403c6d5",
                    "controltype" : "number",
                    "require" : false,
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  },
                  "placeHolder" : "",
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "86594f87-9be8-46c7-8db3-5a6a485feac3",
                  "labelCode" : "MomMaterial",
                  "code" : "MomMaterial",
                  "name" : "材料",
                  "control" : {
                    "id" : "86594f87-9be8-46c7-8db3-5a6a485feac3",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "8eb00ac2-243e-4501-a6ce-9f492f8c0d34",
                  "labelCode" : "MomWeight",
                  "code" : "MomWeight",
                  "name" : "重量",
                  "control" : {
                    "id" : "8eb00ac2-243e-4501-a6ce-9f492f8c0d34",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "4e9b5cb2-1867-4075-9098-af6fc46bdc00",
                  "labelCode" : "PartDrawingNumber",
                  "code" : "PartDrawingNumber",
                  "name" : "零件图号",
                  "control" : {
                    "id" : "4e9b5cb2-1867-4075-9098-af6fc46bdc00",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "96ff9ce9-ef35-4c09-bb99-4130d9b2663a",
                  "labelCode" : "ProcessRouteLine",
                  "code" : "ProcessRouteLine",
                  "name" : "工艺路线",
                  "control" : {
                    "id" : "96ff9ce9-ef35-4c09-bb99-4130d9b2663a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "bb236412-e365-40d4-8b69-f3500ab7204e",
                  "labelCode" : "PartDrawingCode",
                  "code" : "PartDrawingCode",
                  "name" : "零件编码",
                  "control" : {
                    "id" : "bb236412-e365-40d4-8b69-f3500ab7204e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5",
                  "labelCode" : "PartSpecifications",
                  "code" : "PartSpecifications",
                  "name" : "零件规格",
                  "control" : {
                    "id" : "3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : "",
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : null,
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  }
                }, {
                  "id" : "bc36ada7-e5d0-4a8a-8b86-f97c63331eb1",
                  "labelCode" : "PartDrawingName",
                  "code" : "PartDrawingName",
                  "name" : "零件名称",
                  "control" : {
                    "id" : "bc36ada7-e5d0-4a8a-8b86-f97c63331eb1",
                    "controltype" : "combolist-help",
                    "require" : false,
                    "className" : "",
                    "helpId" : "d1bb6e14-c30e-46e0-ba36-7e25b72dd018",
                    "uri" : "LJTHHelpVo.partDrawingName",
                    "idField" : "id",
                    "valueField" : "plmName",
                    "textField" : "plmName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : true,
                    "expandLevel" : -1,
                    "panelHeight" : null,
                    "panelWidth" : 400,
                    "conditions" : [ ],
                    "pageList" : "50,100,200,500",
                    "pageSize" : 50,
                    "displayFields" : "",
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : null,
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    },
                    "preEventCmd" : "partDrawingNamePreEventCmd"
                  }
                } ],
                "formId" : "LJTHHelpList",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "onQuery" : "rootviewmodelinit21",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'零件帮助列表'}}</h4>"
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
                    "visible" : false,
                    "click" : "Add1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : false,
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canView']",
                    "text" : "查看",
                    "visible" : false,
                    "click" : "View1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : false,
                    "click" : "Remove1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "toolBarItem-plgq",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "确定",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick",
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "toolBarItem-zej2",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "按钮",
                    "items" : [ ],
                    "visible" : false,
                    "click" : "toolBarItemClick2",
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
              "dataSource" : "ljthHelpVos",
              "fields" : [ {
                "id" : "partDrawingNumber_4e9b5cb2_vp3t",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "partDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "partDrawingNumber",
                  "field" : "4e9b5cb2-1867-4075-9098-af6fc46bdc00",
                  "fullPath" : "PartDrawingNumber"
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
                "id" : "partDrawingName_bc36ada7_dxmh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件名称",
                "captionTemplate" : null,
                "dataField" : "partDrawingName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "partDrawingName",
                  "field" : "bc36ada7-e5d0-4a8a-8b86-f97c63331eb1",
                  "fullPath" : "PartDrawingName"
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
                "id" : "momMaterial_86594f87_1uh9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材料",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterial",
                  "field" : "86594f87-9be8-46c7-8db3-5a6a485feac3",
                  "fullPath" : "MomMaterial"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterial",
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
                "id" : "partSpecifications_3fb80bc9_3hwx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件规格",
                "captionTemplate" : null,
                "dataField" : "partSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "partSpecifications",
                  "field" : "3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5",
                  "fullPath" : "PartSpecifications"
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
                "id" : "partNumber_1da6dfac_mxn6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "partNumber",
                  "field" : "1da6dfac-4cd2-4fda-9757-51ccb403c6d5",
                  "fullPath" : "PartNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "partNumber",
                "dataType" : "number",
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
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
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
                "captionTipStyler" : ""
              }, {
                "id" : "processRouteLine_96ff9ce9_je36",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工艺路线",
                "captionTemplate" : null,
                "dataField" : "processRouteLine",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "processRouteLine",
                  "field" : "96ff9ce9-ef35-4c09-bb99-4130d9b2663a",
                  "fullPath" : "ProcessRouteLine"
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
                "id" : "partDrawingCode_bb236412_iybk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件编码",
                "captionTemplate" : null,
                "dataField" : "partDrawingCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "partDrawingCode",
                  "field" : "bb236412-e365-40d4-8b69-f3500ab7204e",
                  "fullPath" : "PartDrawingCode"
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
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : true,
              "selectable" : null,
              "showCheckbox" : true,
              "showAllCheckbox" : true,
              "checkOnSelect" : true,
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
              "onSelectionChange" : null,
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "pageChange" : "datagridcomponentviewmodelinit21",
              "pageSizeChanged" : "datagridcomponentviewmodelinit22",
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
              "showPageSize" : true,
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
              "showGotoInput" : true,
              "scrollBarShowMode" : "auto",
              "showScrollArrow" : false,
              "footerPosition" : "bottom",
              "footerStyler" : null,
              "selectOnEditing" : false,
              "selectionMode" : "custom",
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
              "pageList" : "50,100,200,500,2000",
              "pageSize" : 50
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
            "host" : "48ba60d7-4cac-4dd8-89b6-a72f977b2e41",
            "handler" : "Close"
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
          }, {
            "host" : "5ed4c8b3-8f20-4746-9458-519734b088e3",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "c369d044-320f-4197-9a93-c6bfc7285f16",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
          "name" : "LJTHHelpList_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "199ede8e-558b-499a-bb83-a4a935bdc006",
            "handler" : "init"
          }, {
            "host" : "bfe63f21-4cb8-492f-aa6e-e84ad3dd8ea2",
            "handler" : "init2"
          }, {
            "host" : "ee9e44b4-49a6-422b-b848-31888fc4310a",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "42aafc7a-63bc-416a-89a3-d7be6a867053",
            "handler" : "init2"
          }, {
            "host" : "290f2f60-c5e6-43bc-8e29-15a43cbefd38",
            "handler" : "init2"
          }, {
            "host" : "68d462cd-e81a-4575-a033-50b528c57b23",
            "handler" : "init2"
          }, {
            "host" : "710c5b1f-f928-4500-be2c-a5478cd7b1b6",
            "handler" : "init2"
          }, {
            "host" : "a002481c-befc-4a21-802b-287df5558b51",
            "handler" : "init2"
          }, {
            "host" : "004c0f1c-8040-4384-8bbf-6ae742db47fb",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "1aae2dc1-59d4-467c-b8c8-3aefd756b8c5",
            "handler" : "rukusearch"
          }, {
            "host" : "24fd630e-566e-43a4-8913-67288d48660a",
            "handler" : "tuikusearch"
          }, {
            "host" : "af8c2c73-086d-47ae-ba02-260851743b50",
            "handler" : "partDrawingNamePreEventCmd"
          } ],
          "code" : "LJTHHelpList_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglfgmljejkljcrk-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "addclick",
            "name" : "添加数据",
            "event" : "click",
            "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-plgq",
            "params" : [ {
              "code" : "selectinfo",
              "name" : "selectinfo",
              "value" : "{UISTATE~/#{root-component}/selectdatas}"
            } ],
            "type" : "controlEvent"
          } ],
          "commands" : [ ],
          "states" : [ {
            "code" : "selectdatas",
            "name" : "选中的数据",
            "state" : "selectdatas",
            "path" : "root-viewmodel.selectdatas"
          } ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "44ecf90d-cb66-40ba-a5cc-475ea7551113",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "bc36ada7-e5d0-4a8a-8b86-f97c63331eb1",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "preEventCmd",
                "name" : "帮助前事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "af8c2c73-086d-47ae-ba02-260851743b50",
                "label" : "partDrawingNamePreEventCmd",
                "name" : "零件名称帮助前事件",
                "handlerName" : "partDrawingNamePreEventCmd",
                "params" : [ ],
                "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "label" : "LJTHHelpList_frm_Controller",
                "name" : "零件帮助列表_frm_Controller"
              }
            } ]
          }
        }, {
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
                "id" : "bfe63f21-4cb8-492f-aa6e-e84ad3dd8ea2",
                "label" : "rootviewmodelinit21",
                "name" : "init21",
                "handlerName" : "init2",
                "params" : [ ],
                "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "label" : "LJTHHelpList_frm_Controller",
                "name" : "零件帮助列表_frm_Controller"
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
                "id" : "77556491-41c0-4356-8ccf-25e39817060e",
                "label" : "Add1",
                "name" : "在新页签中新增数据",
                "handlerName" : "Add",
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
                "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
                "label" : "Edit1",
                "name" : "在新页签中编辑数据",
                "handlerName" : "Edit",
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
                "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
                "label" : "View1",
                "name" : "在新页签中查看数据",
                "handlerName" : "View",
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
                "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
                "label" : "Remove1",
                "name" : "删除当前数据",
                "handlerName" : "Remove",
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
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-plgq",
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
                "id" : "ee9e44b4-49a6-422b-b848-31888fc4310a",
                "label" : "toolBarItemClick",
                "name" : "确定点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "label" : "LJTHHelpList_frm_Controller",
                "name" : "零件帮助列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-zej2",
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
                "id" : "004c0f1c-8040-4384-8bbf-6ae742db47fb",
                "label" : "toolBarItemClick2",
                "name" : "按钮点击事件2",
                "handlerName" : "toolBarItemClick2",
                "params" : [ ],
                "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "label" : "LJTHHelpList_frm_Controller",
                "name" : "零件帮助列表_frm_Controller"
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
                "id" : "199ede8e-558b-499a-bb83-a4a935bdc006",
                "label" : "rootviewmodelinit1",
                "name" : "init1",
                "handlerName" : "init",
                "params" : [ ],
                "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "label" : "LJTHHelpList_frm_Controller",
                "name" : "零件帮助列表_frm_Controller"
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
                "id" : "42aafc7a-63bc-416a-89a3-d7be6a867053",
                "label" : "datagridcomponentviewmodelinit21",
                "name" : "init21",
                "handlerName" : "init2",
                "params" : [ ],
                "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "label" : "LJTHHelpList_frm_Controller",
                "name" : "零件帮助列表_frm_Controller"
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
                "id" : "710c5b1f-f928-4500-be2c-a5478cd7b1b6",
                "label" : "datagridcomponentviewmodelinit22",
                "name" : "init22",
                "handlerName" : "init2",
                "params" : [ ],
                "cmpId" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "c369d044-320f-4197-9a93-c6bfc7285f16",
                "label" : "LJTHHelpList_frm_Controller",
                "name" : "零件帮助列表_frm_Controller"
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
                  "value" : "datagridcomponentviewmodelinit21",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
                  "defaultValue" : null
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
        "customClass" : {
          "root-component" : ".f-cmp-inputgroup{\r\nwidth: 500px\r\n}"
        }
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}