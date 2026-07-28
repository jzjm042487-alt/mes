{
  "Header" : {
    "Code" : "DGMOMGLHQYYDDZBList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
    "CertId" : null,
    "Name" : "硬度对照列表",
    "FileName" : "DGMOMGLHQYYDDZBList.frm",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "82379e4b-59a5-4c57-8e23-24ca79df696c",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "487089a5-2894-465a-85af-f108054a0f43",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
      "Code" : "DGMOMGLHQYYDDZBList.frm",
      "Name" : "DGMOMGLHQYYDDZBList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "82379e4b-59a5-4c57-8e23-24ca79df696c",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYYDDZBList",
        "code" : "DGMOMGLHQYYDDZBList",
        "name" : "硬度对照列表",
        "caption" : "硬度对照列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-01-06T08:15:37.093Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "9c5a9d5f-5f7e-4334-99b3-49deaad61fca",
          "eapiCode" : "DGMOMGLHQYYDDZBList_frm",
          "eapiName" : "硬度对照列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front",
          "name" : "硬度对照列表_frm",
          "id" : "ed4e9964-d704-40cf-b2e4-9983f3002526",
          "entities" : [ {
            "name" : "硬度对照表",
            "id" : "285e2ee3-900b-44f6-90e8-7712e0662438",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : true,
                "name" : "主键",
                "id" : "a733970d-7cc8-4857-a392-590020634e91",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "a733970d-7cc8-4857-a392-590020634e91",
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "版本",
                "id" : "5d359bb1-d4d7-4476-a1f9-8974cf0e3d31",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "5d359bb1-d4d7-4476-a1f9-8974cf0e3d31",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "部件号",
                "id" : "c5da1faa-533e-49e7-a8cc-ff8ab7b60f13",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomPartNo",
                "label" : "momPartNo",
                "originalId" : "c5da1faa-533e-49e7-a8cc-ff8ab7b60f13",
                "code" : "MomPartNo",
                "bindingField" : "momPartNo",
                "bindingPath" : "momPartNo"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "材质规格",
                "id" : "f81267d5-cc54-47a9-bedd-380a8488fb84",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 1000,
                  "name" : "String"
                },
                "path" : "MomMaterial",
                "label" : "momMaterial",
                "originalId" : "f81267d5-cc54-47a9-bedd-380a8488fb84",
                "code" : "MomMaterial",
                "bindingField" : "momMaterial",
                "bindingPath" : "momMaterial"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "母材实测值HB",
                "id" : "efff0c9f-b866-40c8-9b13-c6cef70577a8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 1000,
                  "name" : "String"
                },
                "path" : "MomMcscz1",
                "label" : "momMcscz1",
                "originalId" : "efff0c9f-b866-40c8-9b13-c6cef70577a8",
                "code" : "MomMcscz1",
                "bindingField" : "momMcscz1",
                "bindingPath" : "momMcscz1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "母材平均值HB",
                "id" : "d52e4416-c87e-4c05-8fab-4f61a048c2c4",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 1000,
                  "name" : "String"
                },
                "path" : "MomMcpjz1",
                "label" : "momMcpjz1",
                "originalId" : "d52e4416-c87e-4c05-8fab-4f61a048c2c4",
                "code" : "MomMcpjz1",
                "bindingField" : "momMcpjz1",
                "bindingPath" : "momMcpjz1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "修正值",
                "id" : "67080233-9883-4100-b686-34689f954657",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomCorrectedValue",
                "label" : "momCorrectedValue",
                "originalId" : "67080233-9883-4100-b686-34689f954657",
                "code" : "MomCorrectedValue",
                "bindingField" : "momCorrectedValue",
                "bindingPath" : "momCorrectedValue"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "7d16a0ec-fb14-4cef-a425-793d29095e9f",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo7d16",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建人",
                    "id" : "7d16a0ec-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "7d16a0ec-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "7d16a0ec-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "7d16a0ec-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "7d16a0ec-fb14-4cef-a425-793d29095e9f",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "multiLanguage" : false,
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "78278b24-e5e1-4e03-b0bc-b60e5d3acd36",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "78278b24-e5e1-4e03-b0bc-b60e5d3acd36",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "母材实测值HBHLD",
                "id" : "893c2bfe-9df5-408f-ab01-cda4cf564f17",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 1000,
                  "name" : "String"
                },
                "path" : "MomMcscz2",
                "originalId" : "893c2bfe-9df5-408f-ab01-cda4cf564f17",
                "code" : "MomMcscz2",
                "label" : "momMcscz2",
                "bindingPath" : "momMcscz2",
                "bindingField" : "momMcscz2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "name" : "母材平均值HBHLD",
                "id" : "9afe0333-5d30-4658-931c-579ca3bc77cb",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 1000,
                  "name" : "String"
                },
                "path" : "MomMcpjz2",
                "originalId" : "9afe0333-5d30-4658-931c-579ca3bc77cb",
                "code" : "MomMcpjz2",
                "label" : "momMcpjz2",
                "bindingPath" : "momMcpjz2",
                "bindingField" : "momMcpjz2"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "displayName" : "硬度对照表",
              "name" : "DGMOMGLSYMYDDZB"
            },
            "label" : "dgmomglsymyddzbs",
            "code" : "DGMOMGLSYMYDDZB"
          } ],
          "sourceType" : "vo",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "DGMOMGLHQYYDDZBList_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYYDDZBList_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLHQYYDDZBList_state_machine",
          "name" : "硬度对照列表_frm",
          "uri" : "7aa5424f-b1e2-462b-bd5e-cf6d7bd39b7a",
          "code" : "DGMOMGLHQYYDDZBList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "硬度对照表",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLHQYYDDZBList_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "code" : "Load1",
            "name" : "加载列表数据",
            "params" : [ ],
            "handlerName" : "Load",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create"
            } ],
            "handlerName" : "Add",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit"
            } ],
            "handlerName" : "Edit",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Save"
            } ],
            "handlerName" : "Save",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            }, {
              "name" : "ifSave",
              "shownName" : "是否保存",
              "value" : "{STATEMACHINE~/renderStates/canEdit}"
            } ],
            "handlerName" : "Remove",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "df6a1f07-8f87-493a-8e44-bf38b93573f9",
            "code" : "toolBarItemClick",
            "name" : "删除点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "9adee516-203b-4f79-a103-79aca51cce1b",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : true
          }, {
            "id" : "9ae38e7a-efc4-43d8-88f0-e1e036d6b508",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}"
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "Load1"
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{data-grid-component}"
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "dd13e435-1740-4a08-8c11-b9acb07ef102",
            "code" : "rootviewmodelFilter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/root-component/originalFilterConditionList}"
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ {
            "id" : "d95d5cc1-2f0a-487b-ad17-57847d0fea9f",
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
          "name" : "硬度对照表",
          "fields" : [ {
            "type" : "Form",
            "id" : "f81267d5-cc54-47a9-bedd-380a8488fb84",
            "fieldName" : "momMaterial",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "67080233-9883-4100-b686-34689f954657",
            "fieldName" : "momCorrectedValue",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "efff0c9f-b866-40c8-9b13-c6cef70577a8",
            "fieldName" : "momMcscz1",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : "momMcscz1FieldValueChanged",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "d52e4416-c87e-4c05-8fab-4f61a048c2c4",
            "fieldName" : "momMcpjz1",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "893c2bfe-9df5-408f-ab01-cda4cf564f17",
            "fieldName" : "momMcscz2",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : "momMcscz1FieldValueChanged",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "9afe0333-5d30-4658-931c-579ca3bc77cb",
            "fieldName" : "momMcpjz2",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "Load1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d98d0f4-629c-41a4-a31e-310ed8ee2724",
            "code" : "momMcscz1FieldValueChanged",
            "name" : "母材实测值HB绑定字段值变化后事件",
            "params" : [ {
              "name" : "hb",
              "shownName" : "hb",
              "value" : "{DATA~/#{data-grid-component}/momMcscz1}"
            }, {
              "name" : "hbhcd",
              "shownName" : "hbhcd",
              "value" : "{DATA~/#{data-grid-component}/momMcscz2}"
            } ],
            "handlerName" : "momMcscz1FieldValueChanged",
            "cmpId" : "9adee516-203b-4f79-a103-79aca51cce1b",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          }, {
            "id" : "cca6e633-f2b5-4ae1-ae8f-a8dcae1cd49e",
            "code" : "momMcpjz1FieldValueChanged",
            "name" : "母材平均值HB绑定字段值变化后事件",
            "params" : [ {
              "name" : "pjz1",
              "shownName" : "pjz1",
              "value" : "{DATA~/#{data-grid-component}/momMcpjz1}"
            }, {
              "name" : "pjz2",
              "shownName" : "pjz2",
              "value" : "{DATA~/#{data-grid-component}/momMcpjz2}"
            } ],
            "handlerName" : "momMcpjz1FieldValueChanged",
            "cmpId" : "9adee516-203b-4f79-a103-79aca51cce1b",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : true,
            "pageSize" : 20,
            "pageList" : "10,20,30,50,100"
          },
          "enableValidation" : true,
          "allowEmpty" : true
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
              "class" : "f-page f-page-is-managelist f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-container-nvo5",
              "type" : "Section",
              "appearance" : {
                "class" : "f-section-scheme f-section-in-managelist"
              },
              "visible" : true,
              "mainTitle" : "",
              "subTitle" : "",
              "headerClass" : "",
              "titleClass" : "",
              "extendedHeaderAreaClass" : "",
              "toolbarClass" : "",
              "extendedAreaClass" : "",
              "contentTemplateClass" : "",
              "fill" : false,
              "expanded" : true,
              "enableMaximize" : false,
              "enableAccordion" : false,
              "accordionMode" : "default",
              "showHeader" : false,
              "headerTemplate" : "",
              "titleTemplate" : "",
              "extendedHeaderAreaTemplate" : "",
              "toolbarTemplate" : "",
              "extendedAreaTemplate" : "",
              "contents" : [ {
                "id" : "query-scheme-nvo5",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "f81267d5-cc54-47a9-bedd-380a8488fb84",
                  "labelCode" : "MomMaterial",
                  "code" : "MomMaterial",
                  "name" : "材质规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "f81267d5-cc54-47a9-bedd-380a8488fb84",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "efff0c9f-b866-40c8-9b13-c6cef70577a8",
                  "labelCode" : "MomMcscz1",
                  "code" : "MomMcscz1",
                  "name" : "母材实测值HB",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "efff0c9f-b866-40c8-9b13-c6cef70577a8",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "d52e4416-c87e-4c05-8fab-4f61a048c2c4",
                  "labelCode" : "MomMcpjz1",
                  "code" : "MomMcpjz1",
                  "name" : "母材平均值HB",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d52e4416-c87e-4c05-8fab-4f61a048c2c4",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "67080233-9883-4100-b686-34689f954657",
                  "labelCode" : "MomCorrectedValue",
                  "code" : "MomCorrectedValue",
                  "name" : "修正值",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "67080233-9883-4100-b686-34689f954657",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "f81267d5-cc54-47a9-bedd-380a8488fb84",
                  "labelCode" : "MomMaterial",
                  "code" : "MomMaterial",
                  "name" : "材质规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "f81267d5-cc54-47a9-bedd-380a8488fb84",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "efff0c9f-b866-40c8-9b13-c6cef70577a8",
                  "labelCode" : "MomMcscz1",
                  "code" : "MomMcscz1",
                  "name" : "母材实测值HB",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "efff0c9f-b866-40c8-9b13-c6cef70577a8",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "d52e4416-c87e-4c05-8fab-4f61a048c2c4",
                  "labelCode" : "MomMcpjz1",
                  "code" : "MomMcpjz1",
                  "name" : "母材平均值HB",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d52e4416-c87e-4c05-8fab-4f61a048c2c4",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "67080233-9883-4100-b686-34689f954657",
                  "labelCode" : "MomCorrectedValue",
                  "code" : "MomCorrectedValue",
                  "name" : "修正值",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "67080233-9883-4100-b686-34689f954657",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "formId" : "DGMOMGLHQYYDDZBList",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "isControlInline" : true,
                "visible" : true,
                "onQuery" : "rootviewmodelFilter1",
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选"
              } ],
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'硬度对照列表'}}</h4>"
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
                    "visible" : true,
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "text" : "保存",
                    "visible" : true,
                    "click" : "Save1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "text" : "取消",
                    "visible" : true,
                    "click" : "Cancel1",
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
            "enableAccordion" : "true",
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
              "dataSource" : "dgmomglsymyddzbs",
              "fields" : [ {
                "id" : "momMaterial_f81267d5_9t90",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "材质规格",
                "captionTemplate" : null,
                "dataField" : "momMaterial",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterial",
                  "field" : "f81267d5-cc54-47a9-bedd-380a8488fb84",
                  "fullPath" : "MomMaterial"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momMaterial_f81267d5_vn7n",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "材质规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterial",
                    "field" : "f81267d5-cc54-47a9-bedd-380a8488fb84"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 1000,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momMaterial",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500
                },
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
                "id" : "momMcscz1_efff0c9f_httx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材实测值HB",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMcscz1",
                  "field" : "efff0c9f-b866-40c8-9b13-c6cef70577a8",
                  "fullPath" : "MomMcscz1"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMcscz1",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momMcscz1_efff0c9f_0z6b",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "母材实测值HB",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMcscz1",
                    "field" : "efff0c9f-b866-40c8-9b13-c6cef70577a8",
                    "fullPath" : "MomMcscz1"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 1000,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momMcscz1",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : "momMcscz1FieldValueChanged"
                },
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
                "id" : "momMcpjz1_d52e4416_8j75",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材平均值HB",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMcpjz1",
                  "field" : "d52e4416-c87e-4c05-8fab-4f61a048c2c4",
                  "fullPath" : "MomMcpjz1"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momMcpjz1",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momMcpjz1_d52e4416_jdy8",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "母材平均值HB",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMcpjz1",
                    "field" : "d52e4416-c87e-4c05-8fab-4f61a048c2c4",
                    "fullPath" : "MomMcpjz1"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 1000,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momMcpjz1",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null
                },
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
                "id" : "momMcscz2_893c2bfe_xc2t",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材实测值HBHLD",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMcscz2",
                  "field" : "893c2bfe-9df5-408f-ab01-cda4cf564f17",
                  "fullPath" : "MomMcscz2"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMcscz2",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momMcscz2_893c2bfe_2ihl",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "母材实测值HBHLD",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMcscz2",
                    "field" : "893c2bfe-9df5-408f-ab01-cda4cf564f17",
                    "fullPath" : "MomMcscz2"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 1000,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momMcscz2",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : "momMcscz1FieldValueChanged"
                },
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
                "id" : "momMcpjz2_9afe0333_hg30",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "母材平均值HBHLD",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMcpjz2",
                  "field" : "9afe0333-5d30-4658-931c-579ca3bc77cb",
                  "fullPath" : "MomMcpjz2"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momMcpjz2",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momMcpjz2_9afe0333_wuum",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "母材平均值HBHLD",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMcpjz2",
                    "field" : "9afe0333-5d30-4658-931c-579ca3bc77cb",
                    "fullPath" : "MomMcpjz2"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 1000,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momMcpjz2",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null
                },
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
                "id" : "momCorrectedValue_67080233_rjay",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "修正值",
                "captionTemplate" : null,
                "dataField" : "momCorrectedValue",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCorrectedValue",
                  "field" : "67080233-9883-4100-b686-34689f954657",
                  "fullPath" : "MomCorrectedValue"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCorrectedValue_67080233_15p0",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "修正值",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCorrectedValue",
                    "field" : "67080233-9883-4100-b686-34689f954657"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 36,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momCorrectedValue",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur"
                },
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
                "readonly" : true,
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
              "onSelectionChange" : "",
              "fieldEditable" : true,
              "appendRow" : null,
              "disable" : false,
              "fitColumns" : true,
              "autoFitColumns" : false,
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
              "editable" : "viewModel.stateMachine['editable']",
              "pagination" : true,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : false,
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
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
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
          "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "EditableListController.webcmd",
          "refedHandlers" : [ {
            "host" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "handler" : "Load"
          }, {
            "host" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "handler" : "Add"
          }, {
            "host" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "handler" : "Edit"
          }, {
            "host" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "handler" : "Save"
          }, {
            "host" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "handler" : "Cancel"
          }, {
            "host" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "handler" : "Remove"
          }, {
            "host" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "handler" : "ChangePage"
          } ],
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "9adee516-203b-4f79-a103-79aca51cce1b",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "DGMOMGLHQYYDDZBList_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "df6a1f07-8f87-493a-8e44-bf38b93573f9",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "0d98d0f4-629c-41a4-a31e-310ed8ee2724",
            "handler" : "momMcscz1FieldValueChanged"
          }, {
            "host" : "cca6e633-f2b5-4ae1-ae8f-a8dcae1cd49e",
            "handler" : "momMcpjz1FieldValueChanged"
          } ],
          "code" : "DGMOMGLHQYYDDZBList_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Front"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "9ae38e7a-efc4-43d8-88f0-e1e036d6b508",
            "handler" : "RemoveRows"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "dd13e435-1740-4a08-8c11-b9acb07ef102",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqywgzx-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "82379e4b-59a5-4c57-8e23-24ca79df696c",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-nvo5",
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
                "id" : "dd13e435-1740-4a08-8c11-b9acb07ef102",
                "label" : "rootviewmodelFilter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/root-component/originalFilterConditionList}"
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : ""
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
                "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
                "label" : "Add1",
                "name" : "新增一条数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Create"
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
                "label" : "Edit1",
                "name" : "编辑当前数据",
                "handlerName" : "Edit",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Edit"
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-save",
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
                "id" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
                "label" : "Save1",
                "name" : "保存变更",
                "handlerName" : "Save",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Save"
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-cancel",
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
                "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
                "label" : "Cancel1",
                "name" : "取消变更",
                "handlerName" : "Cancel",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel"
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "9ae38e7a-efc4-43d8-88f0-e1e036d6b508",
                "label" : "rootviewmodelRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除数据的标识",
                  "value" : "{UISTATE~/#{data-grid-component}/ids}"
                }, {
                  "name" : "refreshCommandName",
                  "shownName" : "删除后回调方法",
                  "value" : "Load1"
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{data-grid-component}"
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
                  "value" : ""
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
                "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
                "label" : "Load1",
                "name" : "加载列表数据",
                "handlerName" : "Load",
                "params" : [ ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momMcscz1_efff0c9f_0z6b",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "0d98d0f4-629c-41a4-a31e-310ed8ee2724",
                "label" : "momMcscz1FieldValueChanged",
                "name" : "母材实测值HB绑定字段值变化后事件",
                "handlerName" : "momMcscz1FieldValueChanged",
                "params" : [ {
                  "name" : "hb",
                  "shownName" : "hb",
                  "value" : "{DATA~/#{data-grid-component}/momMcscz1}"
                }, {
                  "name" : "hbhcd",
                  "shownName" : "hbhcd",
                  "value" : "{DATA~/#{data-grid-component}/momMcscz2}"
                } ],
                "cmpId" : "9adee516-203b-4f79-a103-79aca51cce1b",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9adee516-203b-4f79-a103-79aca51cce1b",
                "label" : "DGMOMGLHQYYDDZBList_frm_Controller",
                "name" : "硬度对照列表_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momMcscz2_893c2bfe_2ihl",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "0d98d0f4-629c-41a4-a31e-310ed8ee2724",
                "label" : "momMcscz1FieldValueChanged",
                "name" : "母材实测值HB绑定字段值变化后事件",
                "handlerName" : "momMcscz1FieldValueChanged",
                "params" : [ {
                  "name" : "hb",
                  "shownName" : "hb",
                  "value" : "{DATA~/#{data-grid-component}/momMcscz1}"
                }, {
                  "name" : "hbhcd",
                  "shownName" : "hbhcd",
                  "value" : "{DATA~/#{data-grid-component}/momMcscz2}"
                } ],
                "cmpId" : "9adee516-203b-4f79-a103-79aca51cce1b",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9adee516-203b-4f79-a103-79aca51cce1b",
                "label" : "DGMOMGLHQYYDDZBList_frm_Controller",
                "name" : "硬度对照列表_frm_Controller"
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
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Load1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Load1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
        "enableServerSideChangeDetection" : true
      }
    },
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}