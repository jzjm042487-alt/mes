{
  "Header" : {
    "Code" : "DGMOMGLSYMBZGLGLYHForm",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
    "CertId" : null,
    "Name" : "班组管理关联用户表单",
    "FileName" : "DGMOMGLSYMBZGLGLYHForm.frm",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "ID" : "3c68f84c-d654-4617-aeda-e6e7d1a6cfef",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "61e7b585-1831-4a4b-b066-7c9076378a6c",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
      "Code" : "DGMOMGLSYMBZGLGLYHForm.frm",
      "Name" : "DGMOMGLSYMBZGLGLYHForm.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "3c68f84c-d654-4617-aeda-e6e7d1a6cfef",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLSYMBZGLGLYHForm",
        "code" : "DGMOMGLSYMBZGLGLYHForm",
        "name" : "班组管理关联用户表单",
        "caption" : "班组管理关联用户表单",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-06-13T03:54:52.923Z",
        "updateVersion" : "190123",
        "showTitle" : true,
        "bootstrap" : "multi-select-component",
        "schemas" : [ {
          "sourceType" : "vo",
          "entities" : [ {
            "code" : "GspUserWithOrgName",
            "label" : "gspUserWithOrgNames",
            "name" : "系统用户",
            "id" : "c26fc00e-0aac-4846-b2ee-366e40a80dd0",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ ],
              "primary" : "id",
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "multiLanguage" : false,
                "code" : "id",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id",
                "name" : "ID",
                "id" : "8bbdc2f9-9718-4b3b-822b-c0fd660daaa6",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "8bbdc2f9-9718-4b3b-822b-c0fd660daaa6"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "code" : "name",
                "label" : "name",
                "bindingField" : "name",
                "bindingPath" : "name",
                "name" : "名称",
                "id" : "8802e453-1209-401b-811a-c1775a3841db",
                "type" : {
                  "$type" : "StringType",
                  "length" : 120,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "name",
                "originalId" : "8802e453-1209-401b-811a-c1775a3841db"
              }, {
                "$type" : "ComplexField",
                "code" : "sysorgid",
                "label" : "sysorgid",
                "bindingField" : "sysorgid",
                "bindingPath" : "sysorgid",
                "name" : "系统组织",
                "id" : "4df5f0f1-0b4c-4fb4-9a03-93b680a238f4",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "primary" : "sysorgid",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "code" : "sysorgid",
                    "label" : "sysorgid",
                    "bindingField" : "sysorgid",
                    "bindingPath" : "sysorgid.sysorgid",
                    "name" : "系统组织",
                    "id" : "5afca21a-7feb-4462-85d6-e2ec9ab51da4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "sysorgid.sysorgid",
                    "originalId" : "5afca21a-7feb-4462-85d6-e2ec9ab51da4"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "code" : "code",
                    "label" : "sysorgid_code",
                    "bindingField" : "sysorgid_sysorgid_code",
                    "bindingPath" : "sysorgid.sysorgid_code",
                    "name" : "编号",
                    "id" : "c6b7dd70-6e38-4fc1-810c-2dc20ced8e11",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "sysorgid.sysorgid_code",
                    "originalId" : "c6b7dd70-6e38-4fc1-810c-2dc20ced8e11"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "code" : "name",
                    "label" : "sysorgid_name",
                    "bindingField" : "sysorgid_sysorgid_name",
                    "bindingPath" : "sysorgid.sysorgid_name",
                    "name" : "名称",
                    "id" : "578458e1-cb29-42af-a6ae-7dfc4ff103ed",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "sysorgid.sysorgid_name",
                    "originalId" : "578458e1-cb29-42af-a6ae-7dfc4ff103ed"
                  } ],
                  "name" : "GspOrgViewTree5afc",
                  "displayName" : "树形系统组织视图"
                },
                "path" : "sysorgid",
                "originalId" : "4df5f0f1-0b4c-4fb4-9a03-93b680a238f4"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "所有页",
                "id" : "f89d32d7-e0cf-4b11-9c68-1df2c0a48722",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 0
                },
                "path" : "pagestotal",
                "label" : "pagestotal",
                "bindingField" : "pagestotal",
                "bindingPath" : "pagestotal",
                "originalId" : "f89d32d7-e0cf-4b11-9c68-1df2c0a48722",
                "code" : "pagestotal"
              } ],
              "name" : "GspUserWithOrgName",
              "displayName" : "系统用户"
            }
          } ],
          "variables" : [ ],
          "code" : "DGMOMGLSYMBZGLGLYHForm_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLSYMBZGLGLYHForm_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "name" : "班组管理关联用户表单_frm",
          "id" : "4a6423e0-92df-402b-b55b-8bb8b5e5e861",
          "eapiId" : "65eb6d05-a977-446b-b985-24f4bf0269b9",
          "eapiCode" : "DGMOMGLSYMBZGLGLYHForm_frm",
          "eapiName" : "班组管理关联用户表单_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "系统用户",
          "fields" : [ ],
          "commands" : [ {
            "id" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "code" : "Load1",
            "name" : "加载数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : ""
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Load",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "68268d72-854d-4485-b85d-8b7ac5bdf97a",
            "code" : "rootviewmodelLoad1",
            "name" : "执行加载页面后初始方法1",
            "params" : [ {
              "name" : "action",
              "shownName" : "初始方法",
              "value" : "{UISTATE~/#{root-component}/action}",
              "defaultValue" : null
            } ],
            "handlerName" : "Load",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9d3f924a-d955-4a3d-86a7-a9143b823035",
            "code" : "rootviewmodeladdActEmployee1",
            "name" : "addActEmployee",
            "params" : [ {
              "name" : "successMsg",
              "shownName" : "提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "addActEmployee",
            "cmpId" : "1a85b3e8-29ef-48fb-843a-01457854b55e",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "db77191a-4d0e-405c-905d-9c53b41a1d39",
            "code" : "rootviewmodelFilter1",
            "name" : "使用筛选条过滤列表数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "过滤回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "23919577-a631-4dbd-b32e-a391955cafe7",
            "code" : "rootviewmodelSearch1",
            "name" : "查询数据1",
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
              "value" : "100",
              "defaultValue" : null
            }, {
              "name" : "pageIndex",
              "shownName" : "当前页码",
              "value" : "1",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "c21eeb85-f4ec-4557-af7a-8898c46151b8",
            "code" : "rootviewmodelinit1",
            "name" : "init1",
            "params" : [ ],
            "handlerName" : "init",
            "cmpId" : "1a85b3e8-29ef-48fb-843a-01457854b55e",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "serviceRefs" : [ ],
          "states" : [ {
            "id" : "550b6557-1bb8-4fc4-920e-cef64ed24218",
            "code" : "employeeIds",
            "name" : "所选人员的id集合",
            "type" : "String",
            "category" : "locale"
          }, {
            "id" : "4b921f6d-d75b-4138-b495-fd817e11239b",
            "code" : "page1",
            "name" : "当前页",
            "type" : "Number",
            "category" : "locale"
          }, {
            "id" : "7feaaaca-b901-4441-93f7-eefc52b7c927",
            "code" : "pagetotal",
            "name" : "所有页",
            "type" : "Number",
            "category" : "locale"
          }, {
            "id" : "1a952d1c-c444-4e9e-a1f0-4ea47943e4b2",
            "code" : "page2",
            "name" : "页码",
            "type" : "Number",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "parent" : null,
          "enableUnifiedSession" : false
        }, {
          "id" : "multi-select-component-viewmodel",
          "code" : "multi-select-component-viewmodel",
          "name" : "系统用户",
          "fields" : [ {
            "type" : "Variable",
            "id" : "56022598-5ad9-4ffc-8b3e-9b4aff35fd5e",
            "fieldName" : "employeeIds",
            "groupId" : "",
            "groupName" : ""
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "263259cb-5202-46bc-ac7f-566095161ae9",
            "code" : "multiselectcomponentviewmodelcancel1",
            "name" : "处理帮助弹窗取消按钮事件1",
            "params" : [ ],
            "handlerName" : "cancel",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4b5d8f9b-6f79-4f8f-adb1-6daddaa20ebb",
            "code" : "multiselectcomponentviewmodeladdActEmployee1",
            "name" : "addActEmployee1",
            "params" : [ {
              "name" : "successMsg",
              "shownName" : "提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "addActEmployee",
            "cmpId" : "1a85b3e8-29ef-48fb-843a-01457854b55e",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "62ab6372-16d9-4d02-954e-337d2d997b06",
            "code" : "multiselectcomponentviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "350f11cb-63d1-44c0-8e69-440efdee483b",
            "code" : "multiselectcomponentviewmodeladdActEmployee2",
            "name" : "addActEmployee2",
            "params" : [ {
              "name" : "successMsg",
              "shownName" : "提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "addActEmployee",
            "cmpId" : "1a85b3e8-29ef-48fb-843a-01457854b55e",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "52639204-5611-42dd-8685-fbf6ffe99f1f",
            "code" : "multiselectcomponentviewmodelinitSelectids1",
            "name" : "右侧回显1",
            "params" : [ ],
            "handlerName" : "initSelectids",
            "cmpId" : "6ba6251b-2254-483f-b3cc-bce56cfd368a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "multi-select-component"
          }, {
            "id" : "a0c584e6-7868-4005-8bcc-ea3758c197b1",
            "code" : "multiselectcomponentviewmodelAddWithDimension1",
            "name" : "在新页签中打开运行时定制页面新增数据1",
            "params" : [ {
              "name" : "funcId",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "dim1",
              "shownName" : "维度1",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "dim2",
              "shownName" : "维度2",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "metadataId",
              "shownName" : "元数据标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "destructuring",
              "shownName" : "是否解构参数",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "AddWithDimension",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "multi-select-component"
          }, {
            "id" : "3c911ed4-d1bc-41c1-abe8-b747f3e4da88",
            "code" : "multiselectcomponentviewmodelinitSelectids2",
            "name" : "右侧回显2",
            "params" : [ ],
            "handlerName" : "initSelectids",
            "cmpId" : "6ba6251b-2254-483f-b3cc-bce56cfd368a",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "multi-select-component"
          }, {
            "id" : "1d541689-e2a2-4905-9eec-4807c0109092",
            "code" : "multiselectcomponentviewmodelonNumberChange1",
            "name" : "翻页绑定字段值变化后事件1",
            "params" : [ ],
            "handlerName" : "onNumberChange",
            "cmpId" : "1a85b3e8-29ef-48fb-843a-01457854b55e",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9f6b0c87-fe84-4cf2-8f93-2f1850cf95f0",
            "code" : "multiselectcomponentviewmodelonNumberChange2",
            "name" : "翻页6662",
            "params" : [ ],
            "handlerName" : "onNumberChange",
            "cmpId" : "120dd6e2-8509-4ed5-ab03-31e66ad2cdef",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "multi-select-component"
          } ],
          "states" : [ {
            "id" : "56022598-5ad9-4ffc-8b3e-9b4aff35fd5e",
            "category" : "locale",
            "code" : "employeeIds",
            "name" : "所选人员的id集合",
            "type" : "String"
          } ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : false,
            "pageSize" : 20,
            "pageList" : "10,20,30,50,100"
          },
          "enableValidation" : false
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "Load1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "farris-main-area flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "main-container",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "flex-fill d-flex flex-column bg-white",
                "style" : "width:100%;"
              },
              "size" : null,
              "contents" : [ {
                "id" : "multi-select-component-ref",
                "type" : "ComponentRef",
                "component" : "multi-select-component",
                "visible" : true
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false,
              "inlineStyle" : null
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "draggable" : false,
            "isLikeCardContainer" : false
          } ],
          "afterViewInit" : null,
          "appearance" : null,
          "visible" : true
        }, {
          "id" : "multi-select-component",
          "type" : "Component",
          "componentType" : "multiSelect",
          "viewModel" : "multi-select-component-viewmodel",
          "appearance" : {
            "class" : "flex-fill d-flex flex-row"
          },
          "onInit" : "multiselectcomponentviewmodelinitSelectids2",
          "contents" : [ {
            "id" : "multi-select-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "d-flex flex-column w-100 m-3"
            },
            "size" : null,
            "contents" : [ {
              "id" : "multiSelect",
              "type" : "MultiSelect",
              "appearance" : {
                "class" : "flex-fill w-100"
              },
              "size" : null,
              "visible" : true,
              "binding" : {
                "type" : "Variable",
                "path" : "employeeIds",
                "field" : "56022598-5ad9-4ffc-8b3e-9b4aff35fd5e",
                "fullPath" : "employeeIds"
              },
              "dataSource" : "viewModel.bindingData",
              "idField" : "id",
              "valueField" : "name",
              "textField" : "sysorgid.sysorgid_name",
              "displayType" : "List",
              "showCascadeControl" : false,
              "enableTargetSort" : true,
              "fjmType" : "fjdField",
              "path" : "sysorgid.sysorgid_name"
            }, {
              "id" : "multi-select-toolbar-out",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "d-flex"
              },
              "size" : null,
              "contents" : [ {
                "id" : "multi-select-toolbar",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "d-flex col-10 justify-content mt-3"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "page-header-toolbar",
                  "type" : "ToolBar",
                  "appearance" : {
                    "class" : "col-8"
                  },
                  "size" : null,
                  "items" : [ {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "保存",
                    "visible" : true,
                    "click" : "multiselectcomponentviewmodeladdActEmployee2",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "取消",
                    "visible" : true,
                    "click" : "multiselectcomponentviewmodelClose1",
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
                "draggable" : false,
                "isLikeCardContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "draggable" : false,
            "isLikeCardContainer" : false
          } ],
          "afterViewInit" : null,
          "visible" : true
        } ],
        "webcmds" : [ {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "handler" : "Load"
          }, {
            "host" : "62ab6372-16d9-4d02-954e-337d2d997b06",
            "handler" : "Close"
          }, {
            "host" : "a0c584e6-7868-4005-8bcc-ea3758c197b1",
            "handler" : "AddWithDimension"
          }, {
            "host" : "db77191a-4d0e-405c-905d-9c53b41a1d39",
            "handler" : "Filter"
          }, {
            "host" : "23919577-a631-4dbd-b32e-a391955cafe7",
            "handler" : "Search"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "CardController.webcmd",
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "68268d72-854d-4485-b85d-8b7ac5bdf97a",
            "handler" : "Load"
          }, {
            "host" : "9c858b6a-416e-428e-9bb9-04b9572e399a",
            "handler" : "Save"
          }, {
            "host" : "30d1e12e-e1ab-4806-b032-da6a3f135b84",
            "handler" : "Save"
          }, {
            "host" : "9b9e37bb-f6d1-4d8b-8d27-05de605ee092",
            "handler" : "SaveAndClose"
          }, {
            "host" : "052f1a7f-2ef5-4969-99eb-5fac63744ab0",
            "handler" : "SaveAndClose"
          }, {
            "host" : "fe7ceb49-e9c0-4f1e-a130-09dfd104fed6",
            "handler" : "ChangeItem"
          } ]
        }, {
          "id" : "1a85b3e8-29ef-48fb-843a-01457854b55e",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "DGMOMGLSYMBZGLGLYHForm_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "d4654f55-44e4-4ba6-8a55-2fcf7543470f",
            "handler" : "method1"
          }, {
            "host" : "9d3f924a-d955-4a3d-86a7-a9143b823035",
            "handler" : "addActEmployee"
          }, {
            "host" : "0279a261-389b-4a96-91ec-673f4e2224bd",
            "handler" : "addActEmployee"
          }, {
            "host" : "0ae1eab9-0005-4616-ac52-010748beff49",
            "handler" : "addActEmployee"
          }, {
            "host" : "4b5d8f9b-6f79-4f8f-adb1-6daddaa20ebb",
            "handler" : "addActEmployee"
          }, {
            "host" : "c26e4cdc-8bcf-41fa-a071-263b87d92aad",
            "handler" : "method1"
          }, {
            "host" : "87b79350-cec2-4665-836d-55733f0e9cb7",
            "handler" : "addActEmployee"
          }, {
            "host" : "350f11cb-63d1-44c0-8e69-440efdee483b",
            "handler" : "addActEmployee"
          }, {
            "host" : "b8f242c1-8812-4538-a525-ba4608707977",
            "handler" : "nameFieldValueChanged"
          }, {
            "host" : "86f0299a-3402-4a70-a5bf-e8efa3538f63",
            "handler" : "sysorgidFieldValueChanged"
          }, {
            "host" : "02a54091-b26c-4c97-b6e0-f40d0a1d77b6",
            "handler" : "turnpageindexFieldValueChanged"
          }, {
            "host" : "1d541689-e2a2-4905-9eec-4807c0109092",
            "handler" : "onNumberChange"
          }, {
            "host" : "c21eeb85-f4ec-4557-af7a-8898c46151b8",
            "handler" : "init"
          } ],
          "code" : "DGMOMGLSYMBZGLGLYHForm_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "263259cb-5202-46bc-ac7f-566095161ae9",
            "handler" : "cancel"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "6ba6251b-2254-483f-b3cc-bce56cfd368a",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "DGMOMGLSYMBZGLGLYHForm_frm_ActEmployeeCmp.webcmd",
          "refedHandlers" : [ {
            "host" : "52639204-5611-42dd-8685-fbf6ffe99f1f",
            "handler" : "initSelectids"
          }, {
            "host" : "3c911ed4-d1bc-41c1-abe8-b747f3e4da88",
            "handler" : "initSelectids"
          } ],
          "code" : "DGMOMGLSYMBZGLGLYHForm_frm_ActEmployeeCmp",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        }, {
          "id" : "120dd6e2-8509-4ed5-ab03-31e66ad2cdef",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
          "name" : "DGMOMGLSYMBZGLGLYHForm_frm_DGMOMGLSYMBZGLGLYHFormFrmControllerService3.webcmd",
          "refedHandlers" : [ {
            "host" : "9f6b0c87-fe84-4cf2-8f93-2f1850cf95f0",
            "handler" : "onNumberChange"
          } ],
          "code" : "DGMOMGLSYMBZGLGLYHForm_frm_DGMOMGLSYMBZGLGLYHFormFrmControllerService3",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqysymbzgl-front",
        "showType" : "page",
        "toolbar" : {
          "items" : {
            "root-viewmodel" : [ {
              "id" : "toolBarItem-mzca",
              "type" : "ToolBarItem",
              "appearance" : {
                "class" : "btn-primary"
              },
              "disable" : false,
              "text" : "上一页",
              "items" : [ ],
              "visible" : true,
              "click" : "",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-33i5",
              "type" : "ToolBarItem",
              "appearance" : null,
              "disable" : false,
              "text" : "下一页",
              "items" : [ ],
              "visible" : true,
              "click" : "",
              "usageMode" : "button",
              "modalConfig" : null
            }, {
              "id" : "toolBarItem-iyyc",
              "type" : "ToolBarItem",
              "appearance" : null,
              "disable" : false,
              "text" : "按钮",
              "items" : [ ],
              "visible" : true,
              "click" : "",
              "usageMode" : "button",
              "modalConfig" : null
            } ]
          },
          "configs" : {
            "page" : {
              "header_7845" : [ "toolBarItem-mzca", "toolBarItem-33i5", "toolBarItem-iyyc" ]
            }
          }
        },
        "templateId" : "multi-select-component",
        "declarations" : {
          "events" : [ {
            "code" : "SaveClickEvent",
            "name" : "关联人员点击保存",
            "event" : "click",
            "path" : "multi-select-component.multi-select-layout.multi-select-toolbar-out.multi-select-toolbar.page-header-toolbar.button-save",
            "params" : [ {
              "code" : "employeeIds",
              "name" : "employeeIds",
              "value" : "{UISTATE~/#{multi-select-component}/ids}"
            } ],
            "type" : "controlEvent"
          } ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "3c68f84c-d654-4617-aeda-e6e7d1a6cfef",
        "actions" : [ {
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
                "id" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
                "label" : "Load1",
                "name" : "加载数据",
                "handlerName" : "Load",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : ""
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : ""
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
            "id" : "button-save",
            "viewModelId" : "multi-select-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "multi-select-component",
                "viewModelId" : "multi-select-component-viewmodel"
              },
              "command" : {
                "id" : "350f11cb-63d1-44c0-8e69-440efdee483b",
                "label" : "multiselectcomponentviewmodeladdActEmployee2",
                "name" : "addActEmployee2",
                "handlerName" : "addActEmployee",
                "params" : [ {
                  "name" : "successMsg",
                  "shownName" : "提示信息",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "1a85b3e8-29ef-48fb-843a-01457854b55e",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "1a85b3e8-29ef-48fb-843a-01457854b55e",
                "label" : "DGMOMGLSYMBZGLGLYHForm_frm_Controller",
                "name" : "班组管理关联用户表单_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-cancel",
            "viewModelId" : "multi-select-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "multi-select-component",
                "viewModelId" : "multi-select-component-viewmodel"
              },
              "command" : {
                "id" : "62ab6372-16d9-4d02-954e-337d2d997b06",
                "label" : "multiselectcomponentviewmodelClose1",
                "name" : "关闭1",
                "handlerName" : "Close",
                "params" : [ ],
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
            "id" : "multi-select-component",
            "viewModelId" : "multi-select-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onInit",
                "name" : "初始化事件"
              },
              "targetComponent" : {
                "id" : "multi-select-component",
                "viewModelId" : "multi-select-component-viewmodel"
              },
              "command" : {
                "id" : "3c911ed4-d1bc-41c1-abe8-b747f3e4da88",
                "label" : "multiselectcomponentviewmodelinitSelectids2",
                "name" : "右侧回显2",
                "handlerName" : "initSelectids",
                "params" : [ ],
                "cmpId" : "6ba6251b-2254-483f-b3cc-bce56cfd368a",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "6ba6251b-2254-483f-b3cc-bce56cfd368a",
                "label" : "DGMOMGLSYMBZGLGLYHForm_frm_ActEmployeeCmp",
                "name" : "班组管理关联用户表单_frm_已选择项用户的显示在穿梭框的右侧"
              }
            } ]
          }
        } ]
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}