{
  "Header" : {
    "Code" : "DGMOMGLHQYJHCNWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Front",
    "CertId" : null,
    "Name" : "机焊产能维护",
    "FileName" : "DGMOMGLHQYJHCNWH.frm",
    "BizobjectID" : "ed3e8d37-5655-7441-b2ca-3f07db1c7073",
    "Language" : null,
    "Extendable" : false,
    "ID" : "d31f416b-64f2-4b6b-bb22-32f3670b37f9",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "88a81a5b-1550-4261-a787-ca9d7296ce02",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Front",
      "Code" : "DGMOMGLHQYJHCNWH.frm",
      "Name" : "DGMOMGLHQYJHCNWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ed3e8d37-5655-7441-b2ca-3f07db1c7073"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "d31f416b-64f2-4b6b-bb22-32f3670b37f9",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYJHCNWH",
        "code" : "DGMOMGLHQYJHCNWH",
        "name" : "机焊产能维护",
        "caption" : "机焊产能维护",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-11-15T04:55:46.950Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "59dee498-e6ca-464d-b11b-a049a7c5f1ed",
          "eapiCode" : "DGMOMGLHQYJHCNWH_frm",
          "eapiName" : "机焊产能维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYJHCN/bo-dgmomglhqyjhcn-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Front",
          "name" : "机焊产能维护_frm",
          "id" : "a9ccda47-f1d3-446e-bceb-adb01b24ac95",
          "entities" : [ {
            "name" : "机焊产能",
            "id" : "ae22afc0-0d18-4490-a151-11bdab51b63a",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : true,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "主键",
                "id" : "13e6a29e-d66a-4d19-bc21-85282e900bba",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "13e6a29e-d66a-4d19-bc21-85282e900bba",
                "bindingField" : "id",
                "bindingPath" : "id",
                "code" : "ID"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "版本",
                "id" : "c279e603-2dff-4812-9255-aafc83993b90",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "c279e603-2dff-4812-9255-aafc83993b90",
                "bindingField" : "version",
                "bindingPath" : "version",
                "code" : "Version"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "壁厚下限值",
                "id" : "1d47f770-1d51-4407-8c64-37fc619ca9a2",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomLowerLimitWallThickness",
                "label" : "momLowerLimitWallThickness",
                "originalId" : "1d47f770-1d51-4407-8c64-37fc619ca9a2",
                "bindingField" : "momLowerLimitWallThickness",
                "bindingPath" : "momLowerLimitWallThickness",
                "code" : "MomLowerLimitWallThickness"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "下限值比较符",
                "id" : "00df7da8-e94f-46d0-bee5-468791ecfff1",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "＞",
                    "value" : "0"
                  }, {
                    "name" : "≥",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "MomLowerLimitOperator",
                "label" : "momLowerLimitOperator",
                "originalId" : "00df7da8-e94f-46d0-bee5-468791ecfff1",
                "bindingField" : "momLowerLimitOperator",
                "bindingPath" : "momLowerLimitOperator",
                "code" : "MomLowerLimitOperator"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "壁厚上限值",
                "id" : "53a2ae9e-06f6-4021-ac60-6d822a3d7f55",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomUpperLimitWallThickness",
                "label" : "momUpperLimitWallThickness",
                "originalId" : "53a2ae9e-06f6-4021-ac60-6d822a3d7f55",
                "bindingField" : "momUpperLimitWallThickness",
                "bindingPath" : "momUpperLimitWallThickness",
                "code" : "MomUpperLimitWallThickness"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "上限值比较符",
                "id" : "5376893f-387b-47ec-8b8b-38656e444f80",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "＜",
                    "value" : "0"
                  }, {
                    "name" : "≤",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "MomUpperLimitOperator",
                "label" : "momUpperLimitOperator",
                "originalId" : "5376893f-387b-47ec-8b8b-38656e444f80",
                "bindingField" : "momUpperLimitOperator",
                "bindingPath" : "momUpperLimitOperator",
                "code" : "MomUpperLimitOperator"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "头数",
                "id" : "20ddec46-2413-4449-86dc-3a2f842d34a4",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 0
                },
                "path" : "MomHeadNumber",
                "label" : "momHeadNumber",
                "originalId" : "20ddec46-2413-4449-86dc-3a2f842d34a4",
                "bindingField" : "momHeadNumber",
                "bindingPath" : "momHeadNumber",
                "code" : "MomHeadNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "单头焊接时间",
                "id" : "0d0be479-d846-422e-a4e0-c4728814b4da",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 0,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 0
                },
                "path" : "MomSingleHeadWeldTime",
                "label" : "momSingleHeadWeldTime",
                "originalId" : "0d0be479-d846-422e-a4e0-c4728814b4da",
                "bindingField" : "momSingleHeadWeldTime",
                "bindingPath" : "momSingleHeadWeldTime",
                "code" : "MomSingleHeadWeldTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "require" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "name" : "数据状态",
                "id" : "d055e072-1f13-453d-8555-1b24954dd808",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "d055e072-1f13-453d-8555-1b24954dd808",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "code" : "MomDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "9e939372-a89d-4f63-9633-66f3afb570bf",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo9e93",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "创建人",
                    "id" : "9e939372-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "code" : "CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "创建时间",
                    "id" : "9e939372-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "code" : "CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "最后修改人",
                    "id" : "9e939372-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "code" : "LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "name" : "最后修改时间",
                    "id" : "9e939372-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "code" : "LastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "9e939372-a89d-4f63-9633-66f3afb570bf",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "code" : "MomCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "readonly" : false,
                "name" : "线别",
                "id" : "ce4683b5-8959-43d7-a8b8-1df6927d7892",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "name" : "自动线",
                    "value" : "0"
                  }, {
                    "name" : "手工线",
                    "value" : "1"
                  } ]
                },
                "path" : "MomLineType",
                "originalId" : "ce4683b5-8959-43d7-a8b8-1df6927d7892",
                "label" : "momLineType",
                "code" : "MomLineType",
                "bindingField" : "momLineType",
                "bindingPath" : "momLineType"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "code" : "MomProcessingType",
                "path" : "MomProcessingType",
                "originalId" : "02dfcae1-07f0-405f-bbae-0b174f637e25",
                "bindingPath" : "momProcessingType",
                "bindingField" : "momProcessingType",
                "label" : "momProcessingType",
                "name" : "加工类别",
                "id" : "02dfcae1-07f0-405f-bbae-0b174f637e25",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  },
                  "enumValues" : [ {
                    "name" : "机焊",
                    "value" : "0"
                  }, {
                    "name" : "手氩",
                    "value" : "1"
                  } ],
                  "name" : "Enum",
                  "displayName" : "枚举"
                }
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "id" : "c0e0cd2a-0ee6-4778-9be5-92d20cca2d14",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "originalId" : "c0e0cd2a-0ee6-4778-9be5-92d20cca2d14",
                "label" : "momRangeUpper",
                "code" : "MomRangeUpper",
                "bindingField" : "momRangeUpper",
                "bindingPath" : "momRangeUpper",
                "name" : "外径范围上限",
                "path" : "MomRangeUpper"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "defaultValue" : "",
                "readonly" : false,
                "id" : "bb861a7d-7b5c-4eea-a555-04679b303326",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "precision" : 2,
                  "length" : 18,
                  "name" : "Number"
                },
                "originalId" : "bb861a7d-7b5c-4eea-a555-04679b303326",
                "label" : "momRangeLower",
                "code" : "MomRangeLower",
                "bindingField" : "momRangeLower",
                "bindingPath" : "momRangeLower",
                "name" : "外径范围下限",
                "path" : "MomRangeLower"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "id" : "f501f3d7-fd8d-4279-b6e8-8082d7f5d50d",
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
                    "name" : "<",
                    "value" : "0"
                  }, {
                    "name" : "≤",
                    "value" : "1"
                  } ],
                  "name" : "Enum"
                },
                "path" : "MomRangeUpperOperator",
                "originalId" : "f501f3d7-fd8d-4279-b6e8-8082d7f5d50d",
                "bindingField" : "momRangeUpperOperator",
                "bindingPath" : "momRangeUpperOperator",
                "code" : "MomRangeUpperOperator",
                "label" : "momRangeUpperOperator",
                "name" : "外径范围上限符"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "id" : "fb1fc7ae-44c2-412a-a097-266c526afe02",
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
                    "name" : ">",
                    "value" : "0"
                  }, {
                    "name" : "≥",
                    "value" : "1"
                  } ],
                  "name" : "Enum"
                },
                "path" : "MomRangeLowerOperator",
                "originalId" : "fb1fc7ae-44c2-412a-a097-266c526afe02",
                "bindingField" : "momRangeLowerOperator",
                "bindingPath" : "momRangeLowerOperator",
                "code" : "MomRangeLowerOperator",
                "label" : "momRangeLowerOperator",
                "name" : "外径范围下限符"
              } ],
              "entities" : [ ],
              "primary" : "id",
              "name" : "DGMOMGLHQYJHCN",
              "displayName" : "机焊产能"
            },
            "label" : "dgmomglhqyjhcns",
            "code" : "DGMOMGLHQYJHCN"
          } ],
          "sourceType" : "vo",
          "variables" : [ ],
          "code" : "DGMOMGLHQYJHCNWH_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYJHCNWH_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          }
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLHQYJHCNWH_state_machine",
          "name" : "机焊产能维护_frm",
          "uri" : "5def466d-1eb3-44bd-8064-b444baf3777c",
          "code" : "DGMOMGLHQYJHCNWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "机焊产能",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLHQYJHCNWH_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "code" : "Load1",
            "name" : "加载列表数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "[{\"filterField\":\"ID\",\"value\":\"{UISTATE~/#{root-component}/ids}\",\"lbracket\":\"\",\"rbracket\":\"\",\"relation\":0,\"compare\":\"14\",\"expresstype\":0}]",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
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
            "id" : "fe7a36f8-769f-49ce-aaa6-7ff9c3197a78",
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
              "value" : "#{root-component}",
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
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "6d1180ba-1b2e-47bb-a720-b14d18ac2ea1",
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
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "6bec151b-99d6-4106-b490-d041fea67659",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "e6f892e5-a0d3-4987-9b03-dfb508d16178",
            "code" : "rootviewmodelmysave1",
            "name" : "自定义保存关闭1",
            "params" : [ ],
            "handlerName" : "mysave",
            "cmpId" : "4d80a87c-230e-41d7-9127-65af220ad3ef",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "36dc4ad5-5aaa-4eee-b83b-b4d426f99513",
            "code" : "rootviewmodelmyload1",
            "name" : "自定义load1",
            "params" : [ ],
            "handlerName" : "myload",
            "cmpId" : "4d80a87c-230e-41d7-9127-65af220ad3ef",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "e7c0652b-ac79-4cd8-afbd-4e8d7a7cb616",
            "code" : "rootviewmodelmyedel1",
            "name" : "自定义删除1",
            "params" : [ ],
            "handlerName" : "myedel",
            "cmpId" : "4d80a87c-230e-41d7-9127-65af220ad3ef",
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
          "name" : "机焊产能",
          "fields" : [ {
            "type" : "Form",
            "id" : "1d47f770-1d51-4407-8c64-37fc619ca9a2",
            "fieldName" : "momLowerLimitWallThickness",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              },
              "require" : false
            }
          }, {
            "type" : "Form",
            "id" : "00df7da8-e94f-46d0-bee5-468791ecfff1",
            "fieldName" : "momLowerLimitOperator",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "53a2ae9e-06f6-4021-ac60-6d822a3d7f55",
            "fieldName" : "momUpperLimitWallThickness",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "5376893f-387b-47ec-8b8b-38656e444f80",
            "fieldName" : "momUpperLimitOperator",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "20ddec46-2413-4449-86dc-3a2f842d34a4",
            "fieldName" : "momHeadNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "0d0be479-d846-422e-a4e0-c4728814b4da",
            "fieldName" : "momSingleHeadWeldTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "ce4683b5-8959-43d7-a8b8-1df6927d7892",
            "fieldName" : "momLineType",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "02dfcae1-07f0-405f-bbae-0b174f637e25",
            "fieldName" : "momProcessingType",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "bb861a7d-7b5c-4eea-a555-04679b303326",
            "fieldName" : "momRangeLower",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "maxValue" : null,
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "c0e0cd2a-0ee6-4778-9be5-92d20cca2d14",
            "fieldName" : "momRangeUpper",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "f501f3d7-fd8d-4279-b6e8-8082d7f5d50d",
            "fieldName" : "momRangeUpperOperator",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "fb1fc7ae-44c2-412a-a097-266c526afe02",
            "fieldName" : "momRangeLowerOperator",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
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
          "onInit" : "rootviewmodelmyload1",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'机焊产能维护'}}</h4>"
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
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "rootviewmodelopenBatchEditDialog1",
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
                    "click" : "rootviewmodelmysave1",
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
                    "click" : "rootviewmodelClose1",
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
                    "click" : "rootviewmodelmyedel1",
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
              "dataSource" : "dgmomglhqyjhcns",
              "fields" : [ {
                "id" : "momLineType_ce4683b5_5zqh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "线别",
                "binding" : {
                  "type" : "Form",
                  "path" : "momLineType",
                  "field" : "ce4683b5-8959-43d7-a8b8-1df6927d7892",
                  "fullPath" : "MomLineType"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momLineType",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momLineType_ce4683b5_1d0o",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "线别",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momLineType",
                    "field" : "ce4683b5-8959-43d7-a8b8-1df6927d7892",
                    "fullPath" : "MomLineType"
                  },
                  "placeHolder" : "",
                  "require" : true,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "自动线",
                    "value" : "0"
                  }, {
                    "name" : "手工线",
                    "value" : "1"
                  } ],
                  "idField" : "value",
                  "textField" : "name",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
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
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momLineType",
                  "readonly" : false,
                  "updateOn" : "change",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "自动线",
                  "value" : "0"
                }, {
                  "name" : "手工线",
                  "value" : "1"
                } ],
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
                  "type" : "enum"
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
                "enableBatchEdit" : true
              }, {
                "id" : "momProcessingType_02dfcae1_4zu4",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "加工类别",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessingType",
                  "field" : "02dfcae1-07f0-405f-bbae-0b174f637e25",
                  "fullPath" : "MomProcessingType"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProcessingType",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momProcessingType_02dfcae1_cyj9",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "加工类别",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momProcessingType",
                    "field" : "02dfcae1-07f0-405f-bbae-0b174f637e25",
                    "fullPath" : "MomProcessingType"
                  },
                  "placeHolder" : "",
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "机焊",
                    "value" : "0"
                  }, {
                    "name" : "手氩",
                    "value" : "1"
                  } ],
                  "idField" : "value",
                  "textField" : "name",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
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
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momProcessingType",
                  "readonly" : false
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "机焊",
                  "value" : "0"
                }, {
                  "name" : "手氩",
                  "value" : "1"
                } ],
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
                  "type" : "enum"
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
                "id" : "momLowerLimitWallThickness_1d47f770_8txt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚下限值",
                "captionTemplate" : null,
                "dataField" : "momLowerLimitWallThickness",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momLowerLimitWallThickness",
                  "field" : "1d47f770-1d51-4407-8c64-37fc619ca9a2",
                  "fullPath" : "MomLowerLimitWallThickness"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momLowerLimitWallThickness_1d47f770_lxos",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "壁厚下限值",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momLowerLimitWallThickness",
                    "field" : "1d47f770-1d51-4407-8c64-37fc619ca9a2"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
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
                  "path" : "momLowerLimitWallThickness",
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
                  "precision" : 2,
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
                "id" : "momLowerLimitOperator_00df7da8_494k",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "下限值比较符",
                "captionTemplate" : null,
                "dataField" : "momLowerLimitOperator",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momLowerLimitOperator",
                  "field" : "00df7da8-e94f-46d0-bee5-468791ecfff1",
                  "fullPath" : "MomLowerLimitOperator"
                },
                "enumData" : [ {
                  "name" : "＞",
                  "value" : "0"
                }, {
                  "name" : "≥",
                  "value" : "1"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momLowerLimitOperator_00df7da8_78rh",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "下限值比较符",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momLowerLimitOperator",
                    "field" : "00df7da8-e94f-46d0-bee5-468791ecfff1"
                  },
                  "placeHolder" : "",
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "＞",
                    "value" : "0"
                  }, {
                    "name" : "≥",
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
                  "path" : "momLowerLimitOperator",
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
                "id" : "momUpperLimitWallThickness_53a2ae9e_xu5v",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "壁厚上限值",
                "captionTemplate" : null,
                "dataField" : "momUpperLimitWallThickness",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momUpperLimitWallThickness",
                  "field" : "53a2ae9e-06f6-4021-ac60-6d822a3d7f55",
                  "fullPath" : "MomUpperLimitWallThickness"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momUpperLimitWallThickness_53a2ae9e_hpdi",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "壁厚上限值",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momUpperLimitWallThickness",
                    "field" : "53a2ae9e-06f6-4021-ac60-6d822a3d7f55"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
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
                  "path" : "momUpperLimitWallThickness",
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
                  "precision" : 2,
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
                "id" : "momUpperLimitOperator_5376893f_2y57",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "上限值比较符",
                "captionTemplate" : null,
                "dataField" : "momUpperLimitOperator",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momUpperLimitOperator",
                  "field" : "5376893f-387b-47ec-8b8b-38656e444f80",
                  "fullPath" : "MomUpperLimitOperator"
                },
                "enumData" : [ {
                  "name" : "＜",
                  "value" : "0"
                }, {
                  "name" : "≤",
                  "value" : "1"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momUpperLimitOperator_5376893f_l6cx",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "上限值比较符",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momUpperLimitOperator",
                    "field" : "5376893f-387b-47ec-8b8b-38656e444f80"
                  },
                  "placeHolder" : "",
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "＜",
                    "value" : "0"
                  }, {
                    "name" : "≤",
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
                  "path" : "momUpperLimitOperator",
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "change"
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
                "id" : "momRangeLower_bb861a7d_8kou",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "外径范围下限",
                "binding" : {
                  "type" : "Form",
                  "path" : "momRangeLower",
                  "field" : "bb861a7d-7b5c-4eea-a555-04679b303326",
                  "fullPath" : "MomRangeLower"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momRangeLower",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momRangeLower_bb861a7d_6lj4",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "外径范围下限",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momRangeLower",
                    "field" : "bb861a7d-7b5c-4eea-a555-04679b303326",
                    "fullPath" : "MomRangeLower"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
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
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momRangeLower",
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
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
                "id" : "momRangeUpperOperator_f501f3d7_qnpo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "外径范围上限符",
                "binding" : {
                  "type" : "Form",
                  "path" : "momRangeUpperOperator",
                  "field" : "f501f3d7-fd8d-4279-b6e8-8082d7f5d50d",
                  "fullPath" : "MomRangeUpperOperator"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momRangeUpperOperator",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momRangeUpperOperator_f501f3d7_thnz",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "外径范围上限符",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momRangeUpperOperator",
                    "field" : "f501f3d7-fd8d-4279-b6e8-8082d7f5d50d",
                    "fullPath" : "MomRangeUpperOperator"
                  },
                  "placeHolder" : "",
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "<",
                    "value" : "0"
                  }, {
                    "name" : "≤",
                    "value" : "1"
                  } ],
                  "idField" : "value",
                  "textField" : "name",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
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
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momRangeUpperOperator",
                  "readonly" : false
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "<",
                  "value" : "0"
                }, {
                  "name" : "≤",
                  "value" : "1"
                } ],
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
                  "type" : "enum"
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
                "id" : "momRangeUpper_c0e0cd2a_4y8x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "外径范围上限",
                "binding" : {
                  "type" : "Form",
                  "path" : "momRangeUpper",
                  "field" : "c0e0cd2a-0ee6-4778-9be5-92d20cca2d14",
                  "fullPath" : "MomRangeUpper"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momRangeUpper",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momRangeUpper_c0e0cd2a_mgzi",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "外径范围上限",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momRangeUpper",
                    "field" : "c0e0cd2a-0ee6-4778-9be5-92d20cca2d14",
                    "fullPath" : "MomRangeUpper"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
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
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momRangeUpper",
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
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
                "id" : "momRangeLowerOperator_fb1fc7ae_kt19",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "外径范围下限符",
                "binding" : {
                  "type" : "Form",
                  "path" : "momRangeLowerOperator",
                  "field" : "fb1fc7ae-44c2-412a-a097-266c526afe02",
                  "fullPath" : "MomRangeLowerOperator"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momRangeLowerOperator",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momRangeLowerOperator_fb1fc7ae_5kbd",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "外径范围下限符",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momRangeLowerOperator",
                    "field" : "fb1fc7ae-44c2-412a-a097-266c526afe02",
                    "fullPath" : "MomRangeLowerOperator"
                  },
                  "placeHolder" : "",
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : ">",
                    "value" : "0"
                  }, {
                    "name" : "≥",
                    "value" : "1"
                  } ],
                  "idField" : "value",
                  "textField" : "name",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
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
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momRangeLowerOperator",
                  "readonly" : false
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : ">",
                  "value" : "0"
                }, {
                  "name" : "≥",
                  "value" : "1"
                } ],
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
                  "type" : "enum"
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
                "id" : "momHeadNumber_20ddec46_vlmx",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "头数",
                "captionTemplate" : null,
                "dataField" : "momHeadNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHeadNumber",
                  "field" : "20ddec46-2413-4449-86dc-3a2f842d34a4",
                  "fullPath" : "MomHeadNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momHeadNumber_20ddec46_i77y",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "头数",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momHeadNumber",
                    "field" : "20ddec46-2413-4449-86dc-3a2f842d34a4"
                  },
                  "readonly" : false,
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 0,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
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
                  "path" : "momHeadNumber",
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
                "id" : "momSingleHeadWeldTime_0d0be479_d90r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单头焊接时间",
                "captionTemplate" : null,
                "dataField" : "momSingleHeadWeldTime",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momSingleHeadWeldTime",
                  "field" : "0d0be479-d846-422e-a4e0-c4728814b4da",
                  "fullPath" : "MomSingleHeadWeldTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momSingleHeadWeldTime_0d0be479_xd9n",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "单头焊接时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momSingleHeadWeldTime",
                    "field" : "0d0be479-d846-422e-a4e0-c4728814b4da"
                  },
                  "readonly" : false,
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 0,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : 0,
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
                  "path" : "momSingleHeadWeldTime",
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
            "host" : "6d1180ba-1b2e-47bb-a720-b14d18ac2ea1",
            "handler" : "openBatchEditDialog"
          }, {
            "host" : "6bec151b-99d6-4106-b490-d041fea67659",
            "handler" : "Close"
          }, {
            "host" : "3eaaad70-7f02-49b3-b13d-4b587304025a",
            "handler" : "Close"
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
            "host" : "fe7a36f8-769f-49ce-aaa6-7ff9c3197a78",
            "handler" : "RemoveRows"
          } ]
        }, {
          "id" : "4d80a87c-230e-41d7-9127-65af220ad3ef",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYJHCN/bo-dgmomglhqyjhcn-front/metadata/components",
          "name" : "DGMOMGLHQYJHCNWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "e6f892e5-a0d3-4987-9b03-dfb508d16178",
            "handler" : "mysave"
          }, {
            "host" : "36dc4ad5-5aaa-4eee-b83b-b4d426f99513",
            "handler" : "myload"
          }, {
            "host" : "e7c0652b-ac79-4cd8-afbd-4e8d7a7cb616",
            "handler" : "myedel"
          } ],
          "code" : "DGMOMGLHQYJHCNWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYJHCN.DGMOMGLHQYJHCN.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyjhcn-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "savecilck",
            "name" : "点击保存",
            "event" : "click",
            "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-save",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "53a2ae9e-06f6-4021-ac60-6d822a3d7f55",
          "expression" : [ ]
        }, {
          "fieldId" : "1d47f770-1d51-4407-8c64-37fc619ca9a2",
          "expression" : [ {
            "id" : "1d47f770-1d51-4407-8c64-37fc619ca9a2_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"if(DGMOMGLHQYJHCN.momUpperLimitWallThickness !=null){\\r\\n    DGMOMGLHQYJHCN.momLowerLimitWallThickness<DGMOMGLHQYJHCN.momUpperLimitWallThickness\\r\\n}\",\"sexpr\":\"\"}",
            "message" : "壁厚下限值不能大于壁厚上限值!"
          } ]
        }, {
          "fieldId" : "0d0be479-d846-422e-a4e0-c4728814b4da",
          "expression" : [ {
            "id" : "0d0be479-d846-422e-a4e0-c4728814b4da_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMGLHQYJHCN.momSingleHeadWeldTime>0\",\"sexpr\":\"\"}",
            "message" : "不能为0！"
          } ]
        }, {
          "fieldId" : "20ddec46-2413-4449-86dc-3a2f842d34a4",
          "expression" : [ {
            "id" : "20ddec46-2413-4449-86dc-3a2f842d34a4_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"DGMOMGLHQYJHCN.momHeadNumber>0\",\"sexpr\":\"\"}",
            "message" : "不能为0！"
          } ]
        } ],
        "metadataId" : "d31f416b-64f2-4b6b-bb22-32f3670b37f9",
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
                "id" : "6d1180ba-1b2e-47bb-a720-b14d18ac2ea1",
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
                "id" : "e6f892e5-a0d3-4987-9b03-dfb508d16178",
                "label" : "rootviewmodelmysave1",
                "name" : "自定义保存关闭1",
                "handlerName" : "mysave",
                "params" : [ ],
                "cmpId" : "4d80a87c-230e-41d7-9127-65af220ad3ef",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "4d80a87c-230e-41d7-9127-65af220ad3ef",
                "label" : "DGMOMGLHQYJHCNWH_frm_Controller",
                "name" : "机焊产能维护_frm_Controller"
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
                "id" : "6bec151b-99d6-4106-b490-d041fea67659",
                "label" : "rootviewmodelClose1",
                "name" : "关闭1",
                "handlerName" : "Close",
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
                "id" : "e7c0652b-ac79-4cd8-afbd-4e8d7a7cb616",
                "label" : "rootviewmodelmyedel1",
                "name" : "自定义删除1",
                "handlerName" : "myedel",
                "params" : [ ],
                "cmpId" : "4d80a87c-230e-41d7-9127-65af220ad3ef",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "4d80a87c-230e-41d7-9127-65af220ad3ef",
                "label" : "DGMOMGLHQYJHCNWH_frm_Controller",
                "name" : "机焊产能维护_frm_Controller"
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
                "id" : "36dc4ad5-5aaa-4eee-b83b-b4d426f99513",
                "label" : "rootviewmodelmyload1",
                "name" : "自定义load1",
                "handlerName" : "myload",
                "params" : [ ],
                "cmpId" : "4d80a87c-230e-41d7-9127-65af220ad3ef",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "4d80a87c-230e-41d7-9127-65af220ad3ef",
                "label" : "DGMOMGLHQYJHCNWH_frm_Controller",
                "name" : "机焊产能维护_frm_Controller"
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYJHCN/bo-dgmomglhqyjhcn-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}