{
  "Header" : {
    "Code" : "WGTQQList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Front",
    "CertId" : null,
    "Name" : "弯管提前期列表",
    "FileName" : "WGTQQList.frm",
    "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694",
    "Language" : null,
    "Extendable" : false,
    "ID" : "cb281b7d-3346-49d7-a044-c6f02f458d89",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "70b54bd3-8955-4cd1-8f31-87e44f1b4736",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Front",
      "Code" : "WGTQQList.frm",
      "Name" : "WGTQQList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "67ea7515-dd9d-6934-9d9f-fa30c4fa4694"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "WGTQQList",
        "code" : "WGTQQList",
        "name" : "弯管提前期列表",
        "caption" : "弯管提前期列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-02-01T07:25:21.888Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "a8c96735-487d-4c5e-8c1b-1a81b6260b19",
          "eapiCode" : "WGTQQList_frm",
          "eapiName" : "弯管提前期列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMGXTQQ/bo-dgmomglsymgxtqq-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Front",
          "entities" : [ {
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
                "originalId" : "292301a1-ecd8-4d82-bc5f-6e0d5ff6aabc",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "id" : "292301a1-ecd8-4d82-bc5f-6e0d5ff6aabc",
                "code" : "ID",
                "label" : "id",
                "bindingPath" : "id",
                "bindingField" : "id",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "772fcddd-6d0a-4873-b8d5-af6bd4451ad1",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "id" : "772fcddd-6d0a-4873-b8d5-af6bd4451ad1",
                "code" : "Version",
                "label" : "version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "49505a39-9a98-420e-9be5-e2c18f13634b",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "enumValues" : [ {
                    "name" : "自动线",
                    "value" : "0"
                  }, {
                    "name" : "手工线",
                    "value" : "1"
                  } ],
                  "name" : "Enum"
                },
                "path" : "MomLineType",
                "id" : "49505a39-9a98-420e-9be5-e2c18f13634b",
                "code" : "MomLineType",
                "label" : "momLineType",
                "bindingPath" : "momLineType",
                "bindingField" : "momLineType",
                "name" : "线别"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "8437df8b-6c17-43c1-893f-1afafa9a052c",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "enumValues" : [ {
                    "name" : "单R",
                    "value" : "0"
                  }, {
                    "name" : "双R",
                    "value" : "1"
                  }, {
                    "name" : "手弯",
                    "value" : "2"
                  }, {
                    "name" : "挤压",
                    "value" : "3"
                  } ],
                  "name" : "Enum"
                },
                "path" : "RNumber",
                "id" : "8437df8b-6c17-43c1-893f-1afafa9a052c",
                "code" : "RNumber",
                "label" : "rNumber",
                "bindingPath" : "rNumber",
                "bindingField" : "rNumber",
                "name" : "R数量"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "b8a2735e-e67c-46f7-b9c6-a78dfddc4adc",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 0,
                  "length" : 0,
                  "name" : "Number"
                },
                "path" : "MomLeadTime",
                "id" : "b8a2735e-e67c-46f7-b9c6-a78dfddc4adc",
                "code" : "MomLeadTime",
                "label" : "momLeadTime",
                "bindingPath" : "momLeadTime",
                "bindingField" : "momLeadTime",
                "name" : "提前期(h)"
              }, {
                "$type" : "ComplexField",
                "originalId" : "41fac3f2-9beb-4df5-a1f6-18be4ca56f6e",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo41fa",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "id" : "41fac3f2-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "id" : "41fac3f2-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "id" : "41fac3f2-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "id" : "41fac3f2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "id" : "41fac3f2-9beb-4df5-a1f6-18be4ca56f6e",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "originalId" : "a457d857-8972-42f3-9b1f-b0e6c185b4d0",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "id" : "a457d857-8972-42f3-9b1f-b0e6c185b4d0",
                "code" : "MomDataState",
                "label" : "momDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              } ],
              "displayName" : "弯管工序提前期",
              "name" : "DGMOMGLSYMWGGXTQQ"
            },
            "id" : "2a3a0fd3-29c9-4a9b-9300-016697bb6d3e",
            "code" : "DGMOMGLSYMWGGXTQQ",
            "label" : "dgmomglsymwggxtqqs",
            "name" : "弯管工序提前期"
          } ],
          "sourceType" : "vo",
          "variables" : [ ],
          "id" : "ff04ee80-7188-475e-99ac-2b2aef856a6b",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/WGTQQList_frm",
          "code" : "WGTQQList_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "name" : "弯管提前期列表_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "WGTQQList_state_machine",
          "name" : "弯管提前期列表_frm",
          "uri" : "07771142-b054-4a28-bdcd-0dd78ca22a01",
          "code" : "WGTQQList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMGXTQQ.DGMOMGLSYMGXTQQ.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "弯管工序提前期",
          "fields" : [ ],
          "stateMachine" : "WGTQQList_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "code" : "Load1",
            "name" : "加载列表数据",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Save",
              "defaultValue" : null
            }, {
              "name" : "commandName",
              "shownName" : "保存后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "保存成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Save",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            }, {
              "name" : "loadCmdName",
              "shownName" : "取消后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "ifSave",
              "shownName" : "是否保存",
              "value" : "{STATEMACHINE~/renderStates/canEdit}",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1dd39509-64c0-4880-8c20-ea5d1226082a",
            "code" : "rootviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}"
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : ""
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : ""
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : ""
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "弯管工序提前期",
          "fields" : [ {
            "type" : "Form",
            "id" : "49505a39-9a98-420e-9be5-e2c18f13634b",
            "fieldName" : "momLineType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "8437df8b-6c17-43c1-893f-1afafa9a052c",
            "fieldName" : "rNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "b8a2735e-e67c-46f7-b9c6-a78dfddc4adc",
            "fieldName" : "momLeadTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 1
              },
              "name" : "提前期(天)"
            }
          }, {
            "type" : "Form",
            "id" : "41fac3f2-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "41fac3f2-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "41fac3f2-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "41fac3f2-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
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
            "id" : "8de6c6dd-8b0d-40a6-a0a4-e12dd59693ed",
            "code" : "rootviewmodelopenBatchEditDialog1",
            "name" : "批量编辑列表数据1",
            "params" : [ {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "#{data-grid-component}"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit"
            } ],
            "handlerName" : "openBatchEditDialog",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "isInvalid" : false,
            "isNewGenerated" : true,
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
              "class" : "f-page f-page-is-managelist"
            },
            "size" : null,
            "contents" : [ {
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'弯管提前期列表'}}</h4>"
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
                  }, {
                    "id" : "toolBarItem-yvt5",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "批量编辑",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "root-viewmodel.data-grid-component-viewmodel.rootviewmodelopenBatchEditDialog1",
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
              "dataSource" : "dgmomglsymwggxtqqs",
              "fields" : [ {
                "id" : "momLineType_49505a39_lhnr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "线别",
                "captionTemplate" : null,
                "dataField" : "momLineType",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momLineType",
                  "field" : "49505a39-9a98-420e-9be5-e2c18f13634b",
                  "fullPath" : "MomLineType"
                },
                "enumData" : [ {
                  "name" : "自动线",
                  "value" : "0"
                }, {
                  "name" : "手工线",
                  "value" : "1"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momLineType_49505a39_ejub",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "线别",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momLineType",
                    "field" : "49505a39-9a98-420e-9be5-e2c18f13634b"
                  },
                  "placeHolder" : "",
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "自动线",
                    "value" : "0"
                  }, {
                    "name" : "手工线",
                    "value" : "1"
                  } ],
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "idField" : "value",
                  "textField" : "name",
                  "multiSelect" : false,
                  "uri" : "",
                  "autoWidth" : true,
                  "enableClear" : false,
                  "onClear" : null,
                  "valueChanged" : null,
                  "onShown" : null,
                  "onHidden" : null,
                  "editable" : false,
                  "enableCancelSelected" : false,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "dataSourceType" : "static",
                  "path" : "momLineType",
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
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
                "enableBatchEdit" : true
              }, {
                "id" : "rNumber_8437df8b_yejk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "R数量",
                "captionTemplate" : null,
                "dataField" : "rNumber",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "rNumber",
                  "field" : "8437df8b-6c17-43c1-893f-1afafa9a052c",
                  "fullPath" : "RNumber"
                },
                "enumData" : [ {
                  "name" : "单R",
                  "value" : "0"
                }, {
                  "name" : "双R",
                  "value" : "1"
                }, {
                  "name" : "手弯",
                  "value" : "2"
                }, {
                  "name" : "挤压",
                  "value" : "3"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "rNumber_8437df8b_33f3",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "R数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "rNumber",
                    "field" : "8437df8b-6c17-43c1-893f-1afafa9a052c"
                  },
                  "placeHolder" : "",
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "单R",
                    "value" : "0"
                  }, {
                    "name" : "双R",
                    "value" : "1"
                  }, {
                    "name" : "手弯",
                    "value" : "2"
                  }, {
                    "name" : "挤压",
                    "value" : "3"
                  } ],
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "idField" : "value",
                  "textField" : "name",
                  "multiSelect" : false,
                  "uri" : "",
                  "autoWidth" : true,
                  "enableClear" : false,
                  "onClear" : null,
                  "valueChanged" : null,
                  "onShown" : null,
                  "onHidden" : null,
                  "editable" : false,
                  "enableCancelSelected" : false,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "dataSourceType" : "static",
                  "path" : "rNumber",
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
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
                "enableBatchEdit" : true
              }, {
                "id" : "momLeadTime_b8a2735e_lgdt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "提前期(天)",
                "captionTemplate" : null,
                "dataField" : "momLeadTime",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momLeadTime",
                  "field" : "b8a2735e-e67c-46f7-b9c6-a78dfddc4adc",
                  "fullPath" : "MomLeadTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momLeadTime_b8a2735e_2j21",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "提前期(天)",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momLeadTime",
                    "field" : "b8a2735e-e67c-46f7-b9c6-a78dfddc4adc"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 0,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 1,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 0,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "momLeadTime",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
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
                  "type" : "number",
                  "precision" : 0,
                  "thousand" : ",",
                  "decimal" : "."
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
                "enableBatchEdit" : true
              }, {
                "id" : "momCreateEdit_CreatedBy_41fac3f2_eg0g",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "41fac3f2-cbd0-415b-b9b5-2dd85c02e3d8",
                  "fullPath" : "MomCreateEdit.CreatedBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_CreatedBy_41fac3f2_o98g",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "创建人",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_CreatedBy",
                    "field" : "41fac3f2-cbd0-415b-b9b5-2dd85c02e3d8"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 256,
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
                  "path" : "momCreateEdit.createdBy",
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
              }, {
                "id" : "momCreateEdit_CreatedOn_41fac3f2_zy6c",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "41fac3f2-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "MomCreateEdit.CreatedOn"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_CreatedOn_41fac3f2_ol20",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "创建时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_CreatedOn",
                    "field" : "41fac3f2-1961-459e-8e08-c613ea144d1c"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "validation" : null,
                  "value" : null,
                  "editable" : true,
                  "dateRange" : false,
                  "showTime" : true,
                  "showType" : 1,
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss",
                  "returnFormat" : "yyyy-MM-dd HH:mm:ss",
                  "maxValue" : null,
                  "minValue" : null,
                  "disableDates" : [ ],
                  "showWeekNumbers" : false,
                  "dateRangeDatesDelimiter" : "~",
                  "shortcuts" : [ ],
                  "fieldType" : "DateTime",
                  "useDefault" : false,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "localization" : false,
                  "path" : "momCreateEdit.createdOn",
                  "localizationType" : "DateTime",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "hourStep" : 1,
                  "minuteStep" : 1,
                  "secondStep" : 1,
                  "firstDayOfWeek" : "mo",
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "localizationType" : "DateTime",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : true
              }, {
                "id" : "momCreateEdit_LastChangedBy_41fac3f2_kyd6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "41fac3f2-db7d-4441-a911-2d11ca7e8a44",
                  "fullPath" : "MomCreateEdit.LastChangedBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_LastChangedBy_41fac3f2_sa99",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "最后修改人",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_LastChangedBy",
                    "field" : "41fac3f2-db7d-4441-a911-2d11ca7e8a44"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 256,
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
                  "path" : "momCreateEdit.lastChangedBy",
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
              }, {
                "id" : "momCreateEdit_LastChangedOn_41fac3f2_qzlt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "41fac3f2-495b-4f29-a8fa-30644dd72fe6",
                  "fullPath" : "MomCreateEdit.LastChangedOn"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momCreateEdit_LastChangedOn_41fac3f2_gop5",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "最后修改时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCreateEdit_LastChangedOn",
                    "field" : "41fac3f2-495b-4f29-a8fa-30644dd72fe6"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "validation" : null,
                  "value" : null,
                  "editable" : true,
                  "dateRange" : false,
                  "showTime" : true,
                  "showType" : 1,
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss",
                  "returnFormat" : "yyyy-MM-dd HH:mm:ss",
                  "maxValue" : null,
                  "minValue" : null,
                  "disableDates" : [ ],
                  "showWeekNumbers" : false,
                  "dateRangeDatesDelimiter" : "~",
                  "shortcuts" : [ ],
                  "fieldType" : "DateTime",
                  "useDefault" : false,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "localization" : false,
                  "path" : "momCreateEdit.lastChangedOn",
                  "localizationType" : "DateTime",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "hourStep" : 1,
                  "minuteStep" : 1,
                  "secondStep" : 1,
                  "firstDayOfWeek" : "mo",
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "localizationType" : "DateTime",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : true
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
          }, {
            "host" : "8de6c6dd-8b0d-40a6-a0a4-e12dd59693ed",
            "handler" : "openBatchEditDialog"
          } ],
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "1dd39509-64c0-4880-8c20-ea5d1226082a",
            "handler" : "RemoveRows"
          } ]
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglsymgxtqq-front",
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
        "metadataId" : "cb281b7d-3346-49d7-a044-c6f02f458d89",
        "actions" : [ {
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
                  "value" : "Create",
                  "defaultValue" : null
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
                  "value" : "Edit",
                  "defaultValue" : null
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
                  "value" : "Save",
                  "defaultValue" : null
                }, {
                  "name" : "commandName",
                  "shownName" : "保存后回调方法",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "frameId",
                  "shownName" : "目标组件",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "successMsg",
                  "shownName" : "保存成功提示信息",
                  "value" : "",
                  "defaultValue" : null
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
                  "value" : "Cancel",
                  "defaultValue" : null
                }, {
                  "name" : "loadCmdName",
                  "shownName" : "取消后回调方法",
                  "value" : "",
                  "defaultValue" : null
                }, {
                  "name" : "loadCmdFrameId",
                  "shownName" : "目标组件",
                  "value" : "",
                  "defaultValue" : null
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
                "id" : "1dd39509-64c0-4880-8c20-ea5d1226082a",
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
                  "value" : ""
                }, {
                  "name" : "refreshCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : ""
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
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
            "id" : "toolBarItem-yvt5",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "8de6c6dd-8b0d-40a6-a0a4-e12dd59693ed",
                "label" : "rootviewmodelopenBatchEditDialog1",
                "name" : "批量编辑列表数据1",
                "handlerName" : "openBatchEditDialog",
                "params" : [ {
                  "name" : "frameId",
                  "shownName" : "目标组件",
                  "value" : "#{data-grid-component}"
                }, {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Edit"
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : true,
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
    "Id" : "cb281b7d-3346-49d7-a044-c6f02f458d89",
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMGXTQQ/bo-dgmomglsymgxtqq-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}