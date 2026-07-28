{
  "Header" : {
    "Code" : "WeldDiagramParamWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
    "CertId" : null,
    "Name" : "焊接简图参数维护",
    "FileName" : "WeldDiagramParamWH.frm",
    "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132",
    "Language" : null,
    "Extendable" : false,
    "ID" : "9d563bbe-3bf4-4ffc-b599-6acce6a16a07",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "bcea7852-6944-4999-81bf-c4f618476204",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
      "Code" : "WeldDiagramParamWH.frm",
      "Name" : "WeldDiagramParamWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "CreationDate" : null,
    "Id" : "9d563bbe-3bf4-4ffc-b599-6acce6a16a07",
    "Contents" : {
      "module" : {
        "id" : "WeldDiagramParamWH",
        "code" : "WeldDiagramParamWH",
        "name" : "焊接简图参数维护",
        "caption" : "焊接简图参数维护",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-08-21T08:20:44.284Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-fill-in-form-template",
        "templateId" : "card-fill-in-form-template",
        "schemas" : [ {
          "eapiId" : "b4536e70-11e2-4fdf-b017-abcba62cf67c",
          "eapiCode" : "WeldDiagramParamWH_frm",
          "eapiName" : "焊接简图参数维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
          "name" : "焊接简图参数维护_frm",
          "id" : "c6f2a16b-9a5f-47b5-a3bf-f2c94e9fbd02",
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/WeldDiagramParamWH_frm",
          "entities" : [ {
            "name" : "焊接简图维护",
            "id" : "2f9adc5f-b7a7-48b0-8c65-f31f9033c13c",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "multiLanguage" : false,
                "name" : "主键",
                "id" : "fccc9ffd-e545-403e-85c7-623e90566f4b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "fccc9ffd-e545-403e-85c7-623e90566f4b",
                "code" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "版本",
                "id" : "b08c2297-a291-4bea-969b-eba3ad9accd1",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "b08c2297-a291-4bea-969b-eba3ad9accd1",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "简图编号",
                "id" : "a8b3ba0a-f6ef-4dcf-8aed-27092740499e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDiagram",
                "label" : "momDiagram",
                "originalId" : "a8b3ba0a-f6ef-4dcf-8aed-27092740499e",
                "code" : "MomDiagram",
                "bindingPath" : "momDiagram",
                "bindingField" : "momDiagram"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "管子长度",
                "id" : "24cd1dc8-a115-4e87-81aa-accaf51ce9ca",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomPipelength",
                "label" : "momPipelength",
                "originalId" : "24cd1dc8-a115-4e87-81aa-accaf51ce9ca",
                "code" : "MomPipelength",
                "bindingPath" : "momPipelength",
                "bindingField" : "momPipelength"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "气割形式",
                "id" : "04c15fd4-ebc5-42d3-9411-99b79f464d90",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomGasCutting",
                "label" : "momGasCutting",
                "originalId" : "04c15fd4-ebc5-42d3-9411-99b79f464d90",
                "code" : "MomGasCutting",
                "bindingPath" : "momGasCutting",
                "bindingField" : "momGasCutting"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "焊接位置1",
                "id" : "d154005e-3f0f-433f-b176-32cff2d7d971",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomWeldPos1",
                "label" : "momWeldPos1",
                "originalId" : "d154005e-3f0f-433f-b176-32cff2d7d971",
                "code" : "MomWeldPos1",
                "bindingPath" : "momWeldPos1",
                "bindingField" : "momWeldPos1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "节距",
                "id" : "877ab412-dcd1-4bef-954a-3c2295974632",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomPitch",
                "label" : "momPitch",
                "originalId" : "877ab412-dcd1-4bef-954a-3c2295974632",
                "code" : "MomPitch",
                "bindingPath" : "momPitch",
                "bindingField" : "momPitch"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "斜率",
                "id" : "f5a324e5-d881-40b4-a272-5319e1002a03",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomSlope",
                "label" : "momSlope",
                "originalId" : "f5a324e5-d881-40b4-a272-5319e1002a03",
                "code" : "MomSlope",
                "bindingPath" : "momSlope",
                "bindingField" : "momSlope"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "数据新增和更新的人和时间",
                "id" : "cb87d763-e48f-424d-b8a0-138dde4ef639",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "cb87d763-e48f-424d-b8a0-138dde4ef639",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "aa3371fc-2388-4ee8-8212-ac36d30aee18",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomlsAbandon",
                "label" : "momlsAbandon",
                "originalId" : "aa3371fc-2388-4ee8-8212-ac36d30aee18",
                "code" : "MomlsAbandon",
                "bindingPath" : "momlsAbandon",
                "bindingField" : "momlsAbandon"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "4daf1048-99fc-4ef2-8b67-1a018bdb65c3",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "4daf1048-99fc-4ef2-8b67-1a018bdb65c3",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "焊接位置2",
                "id" : "54aecb8e-9093-41c5-b0d0-a64cd3a72682",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomWeldPos2",
                "label" : "momWeldPos2",
                "originalId" : "54aecb8e-9093-41c5-b0d0-a64cd3a72682",
                "code" : "MomWeldPos2",
                "bindingPath" : "momWeldPos2",
                "bindingField" : "momWeldPos2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "扁钢方位",
                "id" : "fe922713-7627-4a60-a2ed-66c7c54f4ca3",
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
                    "name" : "上下",
                    "value" : "SX"
                  }, {
                    "name" : "左右",
                    "value" : "ZY"
                  }, {
                    "name" : "下上",
                    "value" : "XS"
                  }, {
                    "name" : "右左",
                    "value" : "YZ"
                  } ]
                },
                "path" : "MomFlatSteelOrientation",
                "label" : "momFlatSteelOrientation",
                "originalId" : "fe922713-7627-4a60-a2ed-66c7c54f4ca3",
                "code" : "MomFlatSteelOrientation",
                "bindingPath" : "momFlatSteelOrientation",
                "bindingField" : "momFlatSteelOrientation"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "name" : "扁钢位置一",
                "id" : "4319840b-9912-4333-87c0-fc1d91ae0103",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomFlatSteelPost1",
                "code" : "MomFlatSteelPost1",
                "label" : "momFlatSteelPost1",
                "originalId" : "4319840b-9912-4333-87c0-fc1d91ae0103",
                "bindingField" : "momFlatSteelPost1",
                "bindingPath" : "momFlatSteelPost1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "name" : "扁钢位置二",
                "id" : "bf261fb0-4b41-48ae-b60c-9c0c51c5f351",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomFlatSteelPost2",
                "code" : "MomFlatSteelPost2",
                "label" : "momFlatSteelPost2",
                "originalId" : "bf261fb0-4b41-48ae-b60c-9c0c51c5f351",
                "bindingField" : "momFlatSteelPost2",
                "bindingPath" : "momFlatSteelPost2"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "id" : "6ee7dd88-7c59-441b-91e7-a33134ea642d",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "code" : "MomISendVal",
                "path" : "MomISendVal",
                "bindingPath" : "momISendVal",
                "bindingField" : "momISendVal",
                "originalId" : "6ee7dd88-7c59-441b-91e7-a33134ea642d",
                "label" : "momISendVal",
                "name" : "是否传值"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "defaultValue" : "",
                "id" : "eec17806-73be-4fb4-9f89-a0a04fd9156e",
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
                    "name" : "矩形简图",
                    "value" : "0"
                  }, {
                    "name" : "斜率简图",
                    "value" : "1"
                  }, {
                    "name" : "简图3",
                    "value" : "2"
                  } ],
                  "name" : "Enum"
                },
                "code" : "MomDrawType",
                "path" : "MomDrawType",
                "bindingPath" : "momDrawType",
                "bindingField" : "momDrawType",
                "originalId" : "eec17806-73be-4fb4-9f89-a0a04fd9156e",
                "label" : "momDrawType",
                "name" : "简图类型"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "label" : "momSelDraw",
                "originalId" : "adea3ba6-5b49-4b44-af4a-02fff8755127",
                "path" : "MomSelDraw",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "adea3ba6-5b49-4b44-af4a-02fff8755127",
                "bindingField" : "momSelDraw",
                "bindingPath" : "momSelDraw",
                "code" : "MomSelDraw",
                "name" : "选择简图"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "label" : "momBgImage",
                "originalId" : "b09ce011-3be1-4d51-ad9c-c1fd2db8f673",
                "path" : "MomBgImage",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "b09ce011-3be1-4d51-ad9c-c1fd2db8f673",
                "bindingField" : "momBgImage",
                "bindingPath" : "momBgImage",
                "code" : "MomBgImage",
                "name" : "背景图"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "id" : "dadc9709-a709-47cc-abde-0ea736631e0b",
                "path" : "MomDrawNoView",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "label" : "momDrawNoView",
                "code" : "MomDrawNoView",
                "originalId" : "dadc9709-a709-47cc-abde-0ea736631e0b",
                "bindingPath" : "momDrawNoView",
                "bindingField" : "momDrawNoView",
                "name" : "简图id"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "name" : "DGMOMGLHQYHJJTWH",
              "displayName" : "焊接简图维护"
            },
            "label" : "dgmomglhqyhjjtwhs",
            "code" : "DGMOMGLHQYHJJTWH"
          } ],
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "WeldDiagramParamWH_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "WeldDiagramParamWH_state_machine",
          "name" : "焊接简图参数维护_frm",
          "uri" : "35fdde26-9d14-42a5-bbf8-b9ffb51ff054",
          "code" : "WeldDiagramParamWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "焊接简图维护",
          "fields" : [ ],
          "stateMachine" : "WeldDiagramParamWH_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
            "code" : "Load1",
            "name" : "执行加载页面后初始方法",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "246a275c-88c9-4c8a-aa82-be6a950a4325",
            "code" : "LoadAndAdd1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadAndAdd",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "70acc053-fa15-45be-851c-cf694e1bcaf7",
            "code" : "LoadAndView1",
            "name" : "查看一条数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待查看数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            }, {
              "name" : "transitionActionParamName",
              "shownName" : "状态迁移动作参数编号",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadAndView",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3e72ee6f-8f7b-4f29-aa0e-5887f2861117",
            "code" : "LoadAndEdit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待编辑数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            }, {
              "name" : "transitionActionParamName",
              "shownName" : "状态迁移动作参数编号",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadAndEdit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f90aadfa-988c-4da5-a5db-1416c3333794",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "31b814db-01e4-407d-8fad-0f08dbb01999",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "保存成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Save",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c8504c24-33e8-487a-91ce-2218b803fe01",
            "code" : "ChangeItem1",
            "name" : "切换上一条或下一条1",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "prev",
              "defaultValue" : null
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4a0cfb1a-1262-41a2-aeb9-c8edd5c09683",
            "code" : "ChangeItem2",
            "name" : "切换上一条或下一条2",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "next",
              "defaultValue" : null
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "358d7b87-1620-4e3f-a3c4-f974687f5c2e",
            "code" : "rootviewmodelSaveAndClose1",
            "name" : "保存并关闭1",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "SaveAndClose",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "b75d6013-b01b-44dc-b49d-2af81692d42f",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "98c8b616-713b-4a8e-8e45-d6cfad2d5d00",
            "code" : "rootviewmodelmyedit1",
            "name" : "自定义编辑1",
            "params" : [ ],
            "handlerName" : "myedit",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "6fbd1ad8-68fd-4c77-a4b5-2207e3e12691",
            "code" : "rootviewmodelmyview1",
            "name" : "自定义查看1",
            "params" : [ ],
            "handlerName" : "myview",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8bc10699-4d72-4f5d-bfa2-8adeaaf294c3",
            "code" : "rootviewmodelmyadd1",
            "name" : "自定义新增1",
            "params" : [ ],
            "handlerName" : "myadd",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "dbcdd951-8872-4d89-bfae-488e6fd752b5",
            "code" : "toolBarItemClick",
            "name" : "赋值null勿删点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "62271bec-15c5-4335-bda1-216744af03ec",
            "code" : "rootviewmodelmomSelDrawLookupPicked11",
            "name" : "选择简图帮助后视图初始化事件1",
            "params" : [ ],
            "handlerName" : "momSelDrawLookupPicked1",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "焊接简图维护",
          "fields" : [ {
            "type" : "Form",
            "id" : "a8b3ba0a-f6ef-4dcf-8aed-27092740499e",
            "fieldName" : "momDiagram",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "简图编号",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "24cd1dc8-a115-4e87-81aa-accaf51ce9ca",
            "fieldName" : "momPipelength",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            },
            "valueChanged" : "momPipelengthFieldValueChanged"
          }, {
            "type" : "Form",
            "id" : "04c15fd4-ebc5-42d3-9411-99b79f464d90",
            "fieldName" : "momGasCutting",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "d154005e-3f0f-433f-b176-32cff2d7d971",
            "fieldName" : "momWeldPos1",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            },
            "valueChanged" : "momWeldPos1FieldValueChanged"
          }, {
            "type" : "Form",
            "id" : "877ab412-dcd1-4bef-954a-3c2295974632",
            "fieldName" : "momPitch",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              }
            },
            "valueChanged" : "momPitchFieldValueChanged"
          }, {
            "type" : "Form",
            "id" : "f5a324e5-d881-40b4-a272-5319e1002a03",
            "fieldName" : "momSlope",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "valueChanging" : null,
            "valueChanged" : null,
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "54aecb8e-9093-41c5-b0d0-a64cd3a72682",
            "fieldName" : "momWeldPos2",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            },
            "valueChanged" : "momWeldPos2FieldValueChanged"
          }, {
            "type" : "Form",
            "id" : "fe922713-7627-4a60-a2ed-66c7c54f4ca3",
            "fieldName" : "momFlatSteelOrientation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change",
            "fieldSchema" : {
              "require" : true
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "4319840b-9912-4333-87c0-fc1d91ae0103",
            "fieldName" : "momFlatSteelPost1",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "momFlatSteelPost1FieldValueChanged",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "扁钢位置1",
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "bf261fb0-4b41-48ae-b60c-9c0c51c5f351",
            "fieldName" : "momFlatSteelPost2",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "momFlatSteelPost2FieldValueChanged",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "扁钢位置2",
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "6ee7dd88-7c59-441b-91e7-a33134ea642d",
            "fieldName" : "momISendVal",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : "basicformviewmodelmomISendValFieldValueChange1",
            "updateOn" : "change",
            "fieldSchema" : {
              "editor" : {
                "$type" : "SwitchField"
              },
              "name" : "是否传值",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "adea3ba6-5b49-4b44-af4a-02fff8755127",
            "fieldName" : "momSelDraw",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHJJTWH.momSelDraw",
                  "displayName" : "简图选择",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "diagramName",
                "displayType" : "List",
                "mapFields" : "{'momISendVal':'momISendVal','diagramName':'momSelDraw','diagramFileUP.attachmentId':'momDrawNoView'}",
                "helpId" : "a4fe1808-93ff-436f-b766-907a469e7aa1"
              },
              "name" : "选择简图",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "dadc9709-a709-47cc-abde-0ea736631e0b",
            "fieldName" : "momDrawNoView",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "简图id",
              "require" : false,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "5c44c64d-6013-4ea3-92dd-c692197ece08",
            "code" : "momPipelengthFieldValueChanged",
            "name" : "管子长度绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momPipelengthFieldValueChanged",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "edaae514-ba7a-47eb-8f96-b81494065adf",
            "code" : "momPitchFieldValueChanged",
            "name" : "节距绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momPitchFieldValueChanged",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1781b1b2-f4e9-4853-a970-d9139b184b74",
            "code" : "momFlatSteelPost1FieldValueChanged",
            "name" : "扁钢位置1绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momFlatSteelPost1FieldValueChanged",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1880202e-c4fc-4716-aeb9-5f5b5a228731",
            "code" : "momFlatSteelPost2FieldValueChanged",
            "name" : "扁钢位置2绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momFlatSteelPost2FieldValueChanged",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8129f914-b405-4fca-8697-adebcbb314ce",
            "code" : "momWeldPos1FieldValueChanged",
            "name" : "焊接位置1绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momWeldPos1FieldValueChanged",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7581c100-5a67-43e7-af79-386cbc0179b5",
            "code" : "momWeldPos2FieldValueChanged",
            "name" : "焊接位置2绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momWeldPos2FieldValueChanged",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3867426f-0d56-4f47-bf61-fcb05e2308bd",
            "code" : "momSelDrawLookupPicked",
            "name" : "选择简图帮助后事件",
            "params" : [ ],
            "handlerName" : "momSelDrawLookupPicked",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "75c260aa-150a-43ee-b555-3c42c4670821",
            "code" : "basicformviewmodelmomISendValFieldValueChange1",
            "name" : "是否传值绑定字段值变化后事件1",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{basic-form-component}/momISendVal}",
              "defaultValue" : null
            } ],
            "handlerName" : "momISendValFieldValueChange",
            "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "basic-form-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "viewModel" : "root-viewmodel",
          "componentType" : "Frame",
          "onInit" : "Load1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-card  f-page-is-midcard"
            },
            "size" : null,
            "contents" : [ {
              "id" : "page-layout",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-layout"
              },
              "size" : null,
              "contents" : [ {
                "id" : "page-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-page-container d-block"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "page-header",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-page-header",
                    "style" : "width:100%;"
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
                        "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'焊接简图参数维护'}}</h4>"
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
                        "text" : "新增",
                        "appearance" : {
                          "class" : "btn-primary"
                        },
                        "disable" : "!viewModel.stateMachine['canAdd']",
                        "visible" : true,
                        "click" : "Add1",
                        "items" : [ ],
                        "usageMode" : "button",
                        "modalConfig" : null
                      }, {
                        "id" : "button-edit",
                        "type" : "ToolBarItem",
                        "text" : "编辑",
                        "appearance" : null,
                        "disable" : "!viewModel.stateMachine['canEdit']",
                        "visible" : true,
                        "click" : "Edit1",
                        "items" : [ ],
                        "usageMode" : "button",
                        "modalConfig" : null
                      }, {
                        "id" : "toolBarItem-obke",
                        "type" : "ToolBarItem",
                        "appearance" : null,
                        "disable" : false,
                        "text" : "赋值null勿删",
                        "items" : [ ],
                        "visible" : false,
                        "click" : "toolBarItemClick",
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
                  "isLikeCardContainer" : false,
                  "inlineStyle" : null
                }, {
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
                }, {
                  "id" : "htmltemplate_0254",
                  "type" : "HtmlTemplate",
                  "html" : "<div style=\"border: 2px solid; height: 350px;font-size:25px;font-wight:bolder;overflow:hidden;\">\r\n\t<div>\r\n\t\t<div style=\"border-radius: 5px;color: #8dcb58; line-height: 55px; width: 150px; border: 1px solid #9f9f9f; margin: 5px 0 0 5px;\">\r\n\t\t\t<span style=\"padding-left: 10px;\">简图预览:</span>\r\n\t\t</div>\r\n\t\t<div>\r\n\t\t\t<div id=\"myDiv1\" style=\"width: 100%;height: 200px; position: relative;background-image: url();background-size: 100% 100%;background-position: center;min-width: 200px;min-height: 100px;\">\r\n\t\t\t\t<img id=\"myImage\" style=\"width: 100%;height: 200px; position: relative;min-width: 200px;min-height: 100px;\" src=\"{{ viewModel.bindingData['momBgImage'] ? (viewModel.bindingData['momBgImage'] | imageIdToUrl): '' }}\">\r\n\t\t\t\t<div class=\"nullvalue\">\r\n\t\t\t\t\t<div style=\"position: absolute; top: 45%; left: 1%;\" *ngIf=\"viewModel.bindingData.getValue(['momFlatSteelOrientation'])=== 'ZY'\">左</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div class=\"nullvalue\">\r\n\t\t\t\t\t<div style=\"position: absolute; top: 42%; right: 10%;\" *ngIf=\"viewModel.bindingData.getValue(['momFlatSteelOrientation'])=== 'ZY'\">右</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div class=\"nullvalue\">\r\n\t\t\t\t\t<div style=\"position: absolute; top: 45%; left: 1%;\" *ngIf=\"viewModel.bindingData.getValue(['momFlatSteelOrientation'])=== 'SX'\">上</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div class=\"nullvalue\">\r\n\t\t\t\t\t<div style=\"position: absolute; top: 42%; right: 10%;\" *ngIf=\"viewModel.bindingData.getValue(['momFlatSteelOrientation'])=== 'SX'\">下</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div class=\"nullvalue\">\r\n\t\t\t\t\t<div style=\"position: absolute; top: 45%; left: 1%;\" *ngIf=\"viewModel.bindingData.getValue(['momFlatSteelOrientation'])=== 'XS'\">下</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div class=\"nullvalue\">\r\n\t\t\t\t\t<div style=\"position: absolute; top: 42%; right: 10%;\" *ngIf=\"viewModel.bindingData.getValue(['momFlatSteelOrientation'])=== 'XS'\">上</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div class=\"nullvalue\">\r\n\t\t\t\t\t<div style=\"position: absolute; top: 45%; left: 1%;\" *ngIf=\"viewModel.bindingData.getValue(['momFlatSteelOrientation'])=== 'YZ'\">右</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div class=\"nullvalue\">\r\n\t\t\t\t\t<div style=\"position: absolute; top: 42%; right: 10%;\" *ngIf=\"viewModel.bindingData.getValue(['momFlatSteelOrientation'])=== 'YZ'\">左</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div style=\"position: absolute; top: 12%; left: 33%;\"><span style=\"display:none\">中上</span>\r\n\t\t\t\t\t<div class=\"nullvalue flatsteel\">{{viewModel.bindingData.getValue(['momPipelength'])-(viewModel.bindingData.getValue(['momFlatSteelPost1'])+viewModel.bindingData.getValue(['momFlatSteelPost2']))}}</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div style=\"position: absolute; top: 66%; left:33%;\"><span style=\"display:none\">中下</span>\r\n\t\t\t\t\t<div class=\"nullvalue weld\">{{viewModel.bindingData.getValue(['momPipelength'])-(viewModel.bindingData.getValue(['momWeldPos1'])+viewModel.bindingData.getValue(['momWeldPos2']))}}</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div style=\"position: absolute; top: 12%; left: 17%;\"><span style=\"display:none\">左上</span>\r\n\t\t\t\t\t<div class=\"nullvalue momFlatSteelPost1\">{{viewModel.bindingData.getValue(['momFlatSteelPost1'])}}</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div style=\"position: absolute; top: 12%; right: 13%;\"><span style=\"display:none\">右上</span>\r\n\t\t\t\t\t<div class=\"nullvalue momFlatSteelPost2\">{{viewModel.bindingData.getValue(['momFlatSteelPost2'])}}</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div style=\"position: absolute; top: 66%; left: 13%;\"><span style=\"display:none\">左下</span>\r\n\t\t\t\t\t<div class=\"nullvalue momWeldPos1\">{{viewModel.bindingData.getValue(['momWeldPos1'])}}</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div style=\"position: absolute; top: 66%; right: 25%;\"><span style=\"display:none\">右下</span>\r\n\t\t\t\t\t<div class=\"nullvalue momWeldPos2\">{{viewModel.bindingData.getValue(['momWeldPos2'])}}</div>\r\n\t\t\t\t</div>\r\n\t\t\t\t<div style=\"position: absolute; top: 12%; left: 45%;\"><span style=\"display:none\">注释文字</span><span class=\"nullvalue\" style=\"z-index:66\">(扁钢位置)</span></div>\r\n\t\t\t\t<div style=\"position: absolute; top: 66%; left:45%;\"><span style=\"display:none\">注释文字</span><span class=\"nullvalue\" style=\"z-index:66\">(焊接)</span></div>\r\n\t\t\t</div>\r\n\t\t</div>\r\n\t</div>\r\n</div>"
                }, {
                  "id" : "footer-buttons",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-btn-wrapper d-block"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "button-save",
                    "type" : "Button",
                    "text" : "保存",
                    "appearance" : {
                      "class" : "btn btn-secondary btn-lg"
                    },
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "rootviewmodelSaveAndClose1",
                    "dataSourceType" : "static",
                    "usageMode" : "button"
                  }, {
                    "id" : "button-cancel",
                    "type" : "Button",
                    "text" : "取消",
                    "appearance" : {
                      "class" : "btn btn-secondary btn-lg"
                    },
                    "disable" : false,
                    "visible" : true,
                    "click" : "rootviewmodelClose1",
                    "dataSourceType" : "static",
                    "usageMode" : "button"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "isLikeCardContainer" : false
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
          "id" : "basic-form-component",
          "type" : "Component",
          "viewModel" : "basic-form-viewmodel",
          "componentType" : "form-col-2",
          "appearance" : {
            "class" : "f-struct-wrapper"
          },
          "onInit" : null,
          "contents" : [ {
            "id" : "basic-form-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-form f-section-in-mainsubcard"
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
            "showHeader" : true,
            "headerTemplate" : "",
            "titleTemplate" : "",
            "extendedHeaderAreaTemplate" : "",
            "toolbarTemplate" : "",
            "extendedAreaTemplate" : "",
            "contents" : [ {
              "id" : "basic-form-layout",
              "type" : "Form",
              "appearance" : {
                "class" : "f-form-layout farris-form-auto farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "momDiagram_a8b3ba0a_sepq",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "简图编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDiagram",
                  "field" : "a8b3ba0a-f6ef-4dcf-8aed-27092740499e",
                  "fullPath" : "MomDiagram"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momDiagram",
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
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "momPipelength_24cd1dc8_q5wt",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "管子长度",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momPipelength",
                  "field" : "24cd1dc8-a115-4e87-81aa-accaf51ce9ca",
                  "fullPath" : "MomPipelength"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momPipelength",
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanged" : "momPipelengthFieldValueChanged"
              }, {
                "id" : "momSlope_f5a324e5_t11f",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "斜率",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momSlope",
                  "field" : "f5a324e5-d881-40b4-a272-5319e1002a03",
                  "fullPath" : "MomSlope"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momSlope",
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null
              }, {
                "id" : "momPitch_877ab412_0zrc",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "节距",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momPitch",
                  "field" : "877ab412-dcd1-4bef-954a-3c2295974632",
                  "fullPath" : "MomPitch"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momPitch",
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanged" : "momPitchFieldValueChanged"
              }, {
                "id" : "momGasCutting_04c15fd4_sdjf",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "气割形式",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momGasCutting",
                  "field" : "04c15fd4-ebc5-42d3-9411-99b79f464d90",
                  "fullPath" : "MomGasCutting"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "path" : "momGasCutting",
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
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
              }, {
                "id" : "momFlatSteelOrientation_fe922713_dfwh",
                "type" : "EnumField",
                "titleSourceType" : "static",
                "title" : "扁钢方位",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momFlatSteelOrientation",
                  "field" : "fe922713-7627-4a60-a2ed-66c7c54f4ca3",
                  "fullPath" : "MomFlatSteelOrientation"
                },
                "placeHolder" : "",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "enumData" : [ {
                  "name" : "上下",
                  "value" : "SX"
                }, {
                  "name" : "左右",
                  "value" : "ZY"
                }, {
                  "name" : "下上",
                  "value" : "XS"
                }, {
                  "name" : "右左",
                  "value" : "YZ"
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
                "path" : "momFlatSteelOrientation",
                "viewType" : "text",
                "noSearch" : false,
                "maxSearchLength" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "change",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null
              }, {
                "id" : "momFlatSteelPost1_4319840b_4wez",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "扁钢位置1",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momFlatSteelPost1",
                  "field" : "4319840b-9912-4333-87c0-fc1d91ae0103",
                  "fullPath" : "MomFlatSteelPost1"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momFlatSteelPost1",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "momFlatSteelPost1FieldValueChanged"
              }, {
                "id" : "momFlatSteelPost2_bf261fb0_s3t0",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "扁钢位置2",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momFlatSteelPost2",
                  "field" : "bf261fb0-4b41-48ae-b60c-9c0c51c5f351",
                  "fullPath" : "MomFlatSteelPost2"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momFlatSteelPost2",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "momFlatSteelPost2FieldValueChanged"
              }, {
                "id" : "momWeldPos1_d154005e_vws7",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "焊接位置1",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldPos1",
                  "field" : "d154005e-3f0f-433f-b176-32cff2d7d971",
                  "fullPath" : "MomWeldPos1"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momWeldPos1",
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanged" : "momWeldPos1FieldValueChanged"
              }, {
                "id" : "momWeldPos2_54aecb8e_q4tq",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "焊接位置2",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWeldPos2",
                  "field" : "54aecb8e-9093-41c5-b0d0-a64cd3a72682",
                  "fullPath" : "MomWeldPos2"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momWeldPos2",
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanged" : "momWeldPos2FieldValueChanged"
              }, {
                "id" : "momSelDraw_adea3ba6_029f",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "选择简图",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momSelDraw",
                  "field" : "adea3ba6-5b49-4b44-af4a-02fff8755127",
                  "fullPath" : "MomSelDraw"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHJJTWH.momSelDraw",
                  "displayName" : "简图选择",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "diagramName",
                "valueField" : "id",
                "displayType" : "List",
                "multiSelect" : false,
                "pageList" : "10,20,30,50",
                "pageSize" : 20,
                "pageIndex" : null,
                "pagination" : null,
                "dialogTitle" : "",
                "showMaxButton" : null,
                "showCloseButton" : null,
                "resizable" : null,
                "buttonAlign" : null,
                "mapFields" : "{'momISendVal':'momISendVal','diagramName':'momSelDraw','diagramFileUP.attachmentId':'momDrawNoView'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 36,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : null,
                "lookupPicked" : "momSelDrawLookupPicked",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "enableExtendLoadMethod" : true,
                "editable" : false,
                "enableFullTree" : false,
                "enableClear" : true,
                "clear" : null,
                "loadTreeDataType" : "default",
                "expandLevel" : -1,
                "enableCascade" : false,
                "cascadeStatus" : "enable",
                "onShown" : null,
                "onHidden" : null,
                "beforeShow" : null,
                "beforeHide" : null,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "textAlign" : "left",
                "useExtendInfo" : false,
                "extInfoFields" : null,
                "extInfoFormatter" : null,
                "customFormatter" : null,
                "customNavFormatter" : null,
                "selectFirstInNav" : false,
                "loadDataWhenOpen" : true,
                "onlySelectLeaf" : "default",
                "viewType" : "text",
                "autoHeight" : false,
                "maxHeight" : 500,
                "autoWidth" : true,
                "showHeader" : true,
                "beforeSelectData" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "enableContextMenu" : false,
                "quickSelect" : {
                  "enable" : false,
                  "showItemsCount" : 10,
                  "formatter" : null,
                  "showMore" : true
                },
                "treeToList" : false,
                "navTreeToList" : false,
                "showNavigation" : true,
                "showCascadeControl" : true,
                "linkConfig" : {
                  "enable" : false,
                  "config" : [ ]
                },
                "path" : "momSelDraw",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "a4fe1808-93ff-436f-b766-907a469e7aa1"
              }, {
                "id" : "momISendVal_6ee7dd88_6g3h",
                "type" : "SwitchField",
                "controlSource" : "Farris",
                "titleSourceType" : "static",
                "title" : "是否传值",
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "binding" : {
                  "type" : "Form",
                  "path" : "momISendVal",
                  "field" : "6ee7dd88-7c59-441b-91e7-a33134ea642d",
                  "fullPath" : "MomISendVal"
                },
                "visible" : true,
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "square" : false,
                "checkedLabel" : "",
                "uncheckedLabel" : "",
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "path" : "momISendVal",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "change",
                "fieldValueChanging" : null,
                "fieldValueChanged" : "basicformviewmodelmomISendValFieldValueChange1"
              }, {
                "id" : "momDrawNoView_dadc9709_v4up",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "简图id",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDrawNoView",
                  "field" : "dadc9709-a709-47cc-abde-0ea736631e0b",
                  "fullPath" : "MomDrawNoView"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 36,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : false,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momDrawNoView",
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
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              } ],
              "controlsInline" : true,
              "formAutoIntl" : true,
              "visible" : true,
              "labelAutoOverflow" : false
            } ],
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
          "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "CardController.webcmd",
          "refedHandlers" : [ {
            "host" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
            "handler" : "Load"
          }, {
            "host" : "246a275c-88c9-4c8a-aa82-be6a950a4325",
            "handler" : "LoadAndAdd"
          }, {
            "host" : "70acc053-fa15-45be-851c-cf694e1bcaf7",
            "handler" : "LoadAndView"
          }, {
            "host" : "3e72ee6f-8f7b-4f29-aa0e-5887f2861117",
            "handler" : "LoadAndEdit"
          }, {
            "host" : "f90aadfa-988c-4da5-a5db-1416c3333794",
            "handler" : "Add"
          }, {
            "host" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
            "handler" : "Edit"
          }, {
            "host" : "31b814db-01e4-407d-8fad-0f08dbb01999",
            "handler" : "Save"
          }, {
            "host" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
            "handler" : "Cancel"
          }, {
            "host" : "c8504c24-33e8-487a-91ce-2218b803fe01",
            "handler" : "ChangeItem"
          }, {
            "host" : "4a0cfb1a-1262-41a2-aeb9-c8edd5c09683",
            "handler" : "ChangeItem"
          }, {
            "host" : "358d7b87-1620-4e3f-a3c4-f974687f5c2e",
            "handler" : "SaveAndClose"
          }, {
            "host" : "f5a76daa-f05c-4973-b1c4-50315ce2b309",
            "handler" : "SaveAndClose"
          }, {
            "host" : "b75d6013-b01b-44dc-b49d-2af81692d42f",
            "handler" : "Close"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "9d734a29-0a36-4063-ae64-107397d6f114",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-front/metadata/components",
          "name" : "WeldDiagramParamWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "98c8b616-713b-4a8e-8e45-d6cfad2d5d00",
            "handler" : "myedit"
          }, {
            "host" : "6fbd1ad8-68fd-4c77-a4b5-2207e3e12691",
            "handler" : "myview"
          }, {
            "host" : "8bc10699-4d72-4f5d-bfa2-8adeaaf294c3",
            "handler" : "myadd"
          }, {
            "host" : "eac08009-0eec-415e-842f-437e1e3e23ee",
            "handler" : "componentOnInit"
          }, {
            "host" : "e923c0bb-b447-404d-865a-142ea3266765",
            "handler" : "componentOnInit"
          }, {
            "host" : "dbcdd951-8872-4d89-bfae-488e6fd752b5",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "0bb2289f-2c09-4132-8355-41eee26fdb68",
            "handler" : "componentOnInit"
          }, {
            "host" : "5c44c64d-6013-4ea3-92dd-c692197ece08",
            "handler" : "momPipelengthFieldValueChanged"
          }, {
            "host" : "edaae514-ba7a-47eb-8f96-b81494065adf",
            "handler" : "momPitchFieldValueChanged"
          }, {
            "host" : "1781b1b2-f4e9-4853-a970-d9139b184b74",
            "handler" : "momFlatSteelPost1FieldValueChanged"
          }, {
            "host" : "1880202e-c4fc-4716-aeb9-5f5b5a228731",
            "handler" : "momFlatSteelPost2FieldValueChanged"
          }, {
            "host" : "8129f914-b405-4fca-8697-adebcbb314ce",
            "handler" : "momWeldPos1FieldValueChanged"
          }, {
            "host" : "7581c100-5a67-43e7-af79-386cbc0179b5",
            "handler" : "momWeldPos2FieldValueChanged"
          }, {
            "host" : "3867426f-0d56-4f47-bf61-fcb05e2308bd",
            "handler" : "momSelDrawLookupPicked"
          }, {
            "host" : "75c260aa-150a-43ee-b555-3c42c4670821",
            "handler" : "momISendValFieldValueChange"
          }, {
            "host" : "62271bec-15c5-4335-bda1-216744af03ec",
            "handler" : "momSelDrawLookupPicked1"
          } ],
          "code" : "WeldDiagramParamWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyhjjtwh-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ {
            "code" : "SaveClilk",
            "name" : "点击保存",
            "event" : "click",
            "path" : "root-component.root-layout.page-layout.page-container.footer-buttons.button-save",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "a8b3ba0a-f6ef-4dcf-8aed-27092740499e",
          "expression" : [ {
            "id" : "a8b3ba0a-f6ef-4dcf-8aed-27092740499e_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"(/^[0-9a-zA-Z]+$/).test(DGMOMGLHQYHJJTWH.momDiagram)\",\"sexpr\":\"\"}",
            "message" : "只能输入 数字+字母,不允许输入特殊字符!"
          } ]
        }, {
          "fieldId" : "24cd1dc8-a115-4e87-81aa-accaf51ce9ca",
          "expression" : [ ]
        }, {
          "fieldId" : "f5a324e5-d881-40b4-a272-5319e1002a03",
          "expression" : [ ]
        }, {
          "fieldId" : "877ab412-dcd1-4bef-954a-3c2295974632",
          "expression" : [ ]
        }, {
          "fieldId" : "d154005e-3f0f-433f-b176-32cff2d7d971",
          "expression" : [ ]
        }, {
          "fieldId" : "54aecb8e-9093-41c5-b0d0-a64cd3a72682",
          "expression" : [ ]
        }, {
          "fieldId" : "4319840b-9912-4333-87c0-fc1d91ae0103",
          "expression" : [ ]
        }, {
          "fieldId" : "bf261fb0-4b41-48ae-b60c-9c0c51c5f351",
          "expression" : [ ]
        } ],
        "metadataId" : "9d563bbe-3bf4-4ffc-b599-6acce6a16a07",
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
                "id" : "f90aadfa-988c-4da5-a5db-1416c3333794",
                "label" : "Add1",
                "name" : "新增一条数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Create",
                  "defaultValue" : null
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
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
                "id" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
                "label" : "Edit1",
                "name" : "编辑当前数据",
                "handlerName" : "Edit",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Edit",
                  "defaultValue" : null
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-obke",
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
                "id" : "dbcdd951-8872-4d89-bfae-488e6fd752b5",
                "label" : "toolBarItemClick",
                "name" : "赋值null勿删点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "label" : "WeldDiagramParamWH_frm_Controller",
                "name" : "焊接简图参数维护_frm_Controller"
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
                "id" : "358d7b87-1620-4e3f-a3c4-f974687f5c2e",
                "label" : "rootviewmodelSaveAndClose1",
                "name" : "保存并关闭1",
                "handlerName" : "SaveAndClose",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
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
                "id" : "b75d6013-b01b-44dc-b49d-2af81692d42f",
                "label" : "rootviewmodelClose1",
                "name" : "关闭1",
                "handlerName" : "Close",
                "params" : [ ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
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
                "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
                "label" : "Load1",
                "name" : "执行加载页面后初始方法",
                "handlerName" : "Load",
                "params" : [ {
                  "name" : "action",
                  "shownName" : "初始方法",
                  "value" : "{UISTATE~/#{root-component}/action}",
                  "defaultValue" : null
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momPipelength_24cd1dc8_q5wt",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "5c44c64d-6013-4ea3-92dd-c692197ece08",
                "label" : "momPipelengthFieldValueChanged",
                "name" : "管子长度绑定字段值变化后事件",
                "handlerName" : "momPipelengthFieldValueChanged",
                "params" : [ ],
                "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "label" : "WeldDiagramParamWH_frm_Controller",
                "name" : "焊接简图参数维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momPitch_877ab412_0zrc",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "edaae514-ba7a-47eb-8f96-b81494065adf",
                "label" : "momPitchFieldValueChanged",
                "name" : "节距绑定字段值变化后事件",
                "handlerName" : "momPitchFieldValueChanged",
                "params" : [ ],
                "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "label" : "WeldDiagramParamWH_frm_Controller",
                "name" : "焊接简图参数维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momFlatSteelPost1_4319840b_4wez",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "1781b1b2-f4e9-4853-a970-d9139b184b74",
                "label" : "momFlatSteelPost1FieldValueChanged",
                "name" : "扁钢位置1绑定字段值变化后事件",
                "handlerName" : "momFlatSteelPost1FieldValueChanged",
                "params" : [ ],
                "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "label" : "WeldDiagramParamWH_frm_Controller",
                "name" : "焊接简图参数维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momFlatSteelPost2_bf261fb0_s3t0",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "1880202e-c4fc-4716-aeb9-5f5b5a228731",
                "label" : "momFlatSteelPost2FieldValueChanged",
                "name" : "扁钢位置2绑定字段值变化后事件",
                "handlerName" : "momFlatSteelPost2FieldValueChanged",
                "params" : [ ],
                "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "label" : "WeldDiagramParamWH_frm_Controller",
                "name" : "焊接简图参数维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momWeldPos1_d154005e_vws7",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "8129f914-b405-4fca-8697-adebcbb314ce",
                "label" : "momWeldPos1FieldValueChanged",
                "name" : "焊接位置1绑定字段值变化后事件",
                "handlerName" : "momWeldPos1FieldValueChanged",
                "params" : [ ],
                "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "label" : "WeldDiagramParamWH_frm_Controller",
                "name" : "焊接简图参数维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momWeldPos2_54aecb8e_q4tq",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "7581c100-5a67-43e7-af79-386cbc0179b5",
                "label" : "momWeldPos2FieldValueChanged",
                "name" : "焊接位置2绑定字段值变化后事件",
                "handlerName" : "momWeldPos2FieldValueChanged",
                "params" : [ ],
                "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "label" : "WeldDiagramParamWH_frm_Controller",
                "name" : "焊接简图参数维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momSelDraw_adea3ba6_029f",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicked",
                "name" : "帮助后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "3867426f-0d56-4f47-bf61-fcb05e2308bd",
                "label" : "momSelDrawLookupPicked",
                "name" : "选择简图帮助后事件",
                "handlerName" : "momSelDrawLookupPicked",
                "params" : [ ],
                "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "label" : "WeldDiagramParamWH_frm_Controller",
                "name" : "焊接简图参数维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momISendVal_6ee7dd88_6g3h",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "75c260aa-150a-43ee-b555-3c42c4670821",
                "label" : "basicformviewmodelmomISendValFieldValueChange1",
                "name" : "是否传值绑定字段值变化后事件1",
                "handlerName" : "momISendValFieldValueChange",
                "params" : [ {
                  "name" : "val",
                  "shownName" : "val",
                  "value" : "{DATA~/#{basic-form-component}/momISendVal}",
                  "defaultValue" : null
                } ],
                "cmpId" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "9d734a29-0a36-4063-ae64-107397d6f114",
                "label" : "WeldDiagramParamWH_frm_Controller",
                "name" : "焊接简图参数维护_frm_Controller"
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
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}