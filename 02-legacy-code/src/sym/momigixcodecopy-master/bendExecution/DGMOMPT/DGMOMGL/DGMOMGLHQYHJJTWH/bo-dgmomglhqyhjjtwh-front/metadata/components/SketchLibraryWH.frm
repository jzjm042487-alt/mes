{
  "Header" : {
    "Code" : "SketchLibraryWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
    "CertId" : null,
    "Name" : "简图图库维护",
    "FileName" : "SketchLibraryWH.frm",
    "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132",
    "Language" : null,
    "Extendable" : false,
    "ID" : "a62863b3-3bfc-46b5-97f1-9765c1909fb9",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "6ae211fc-cee6-4039-8d5f-7d016746e575",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
      "Code" : "SketchLibraryWH.frm",
      "Name" : "SketchLibraryWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "fd347d3a-a2c3-70ec-bfee-ee052dfa8132"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Contents" : {
      "module" : {
        "id" : "SketchLibraryWH",
        "code" : "SketchLibraryWH",
        "name" : "简图图库维护",
        "caption" : "简图图库维护",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-09-01T02:57:22.607Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-fill-in-form-template",
        "templateId" : "card-fill-in-form-template",
        "schemas" : [ {
          "eapiId" : "b4895662-0a11-46ad-9468-31a596e219dd",
          "eapiCode" : "SketchLibraryWH_frm",
          "eapiName" : "简图图库维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front",
          "entities" : [ {
            "label" : "dgmomglhqyhjjttks",
            "type" : {
              "$type" : "EntityType",
              "entities" : [ ],
              "fields" : [ {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : true,
                "defaultValue" : "",
                "label" : "id",
                "originalId" : "f9dd084e-8d6f-408a-876e-e5c685031b50",
                "path" : "ID",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "f9dd084e-8d6f-408a-876e-e5c685031b50",
                "bindingField" : "id",
                "bindingPath" : "id",
                "code" : "ID",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "label" : "version",
                "originalId" : "4c758065-3163-4b0c-ab64-8745a4f35f76",
                "path" : "Version",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "4c758065-3163-4b0c-ab64-8745a4f35f76",
                "bindingField" : "version",
                "bindingPath" : "version",
                "code" : "Version",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "label" : "diagramName",
                "originalId" : "98038a1b-cab5-435e-a9a8-1907642fff5b",
                "path" : "DiagramName",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "98038a1b-cab5-435e-a9a8-1907642fff5b",
                "bindingField" : "diagramName",
                "bindingPath" : "diagramName",
                "code" : "DiagramName",
                "name" : "简图名称"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "label" : "diagramCode",
                "originalId" : "4bd9ff31-83bb-4406-b17d-21fee3b6f717",
                "path" : "DiagramCode",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "4bd9ff31-83bb-4406-b17d-21fee3b6f717",
                "bindingField" : "diagramCode",
                "bindingPath" : "diagramCode",
                "code" : "DiagramCode",
                "name" : "简图编号"
              }, {
                "$type" : "ComplexField",
                "label" : "diagramFileUP",
                "originalId" : "614d99de-609e-463c-a58c-2f0b0ac58343",
                "path" : "DiagramFileUP",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "label" : "attachmentId",
                    "originalId" : "ff73a947-4fd6-49ff-a18a-f466a068f905",
                    "path" : "DiagramFileUP.AttachmentId",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "614d99de-4fd6-49ff-a18a-f466a068f905",
                    "bindingField" : "diagramFileUP_AttachmentId",
                    "bindingPath" : "diagramFileUP.attachmentId",
                    "code" : "AttachmentId",
                    "name" : "附件Id"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "label" : "fileName",
                    "originalId" : "026b07a9-1497-4526-86f9-290aab400e0b",
                    "path" : "DiagramFileUP.FileName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 512,
                      "name" : "String"
                    },
                    "id" : "614d99de-1497-4526-86f9-290aab400e0b",
                    "bindingField" : "diagramFileUP_FileName",
                    "bindingPath" : "diagramFileUP.fileName",
                    "code" : "FileName",
                    "name" : "附件名称"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "label" : "fileSize",
                    "originalId" : "6369fb66-dd56-4cab-a54b-577a65f9eb6e",
                    "path" : "DiagramFileUP.FileSize",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 8,
                      "length" : 128,
                      "name" : "Number"
                    },
                    "id" : "614d99de-dd56-4cab-a54b-577a65f9eb6e",
                    "bindingField" : "diagramFileUP_FileSize",
                    "bindingPath" : "diagramFileUP.fileSize",
                    "code" : "FileSize",
                    "name" : "附件大小"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "label" : "fileCreateTime",
                    "originalId" : "ff677864-a1f5-4f6c-9c82-ddb10864c652",
                    "path" : "DiagramFileUP.FileCreateTime",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "614d99de-a1f5-4f6c-9c82-ddb10864c652",
                    "bindingField" : "diagramFileUP_FileCreateTime",
                    "bindingPath" : "diagramFileUP.fileCreateTime",
                    "code" : "FileCreateTime",
                    "name" : "附件上传时间"
                  } ],
                  "name" : "AttachmentInfo614d",
                  "displayName" : "附件信息"
                },
                "id" : "614d99de-609e-463c-a58c-2f0b0ac58343",
                "bindingField" : "diagramFileUP",
                "bindingPath" : "diagramFileUP",
                "code" : "DiagramFileUP",
                "name" : "简图上传"
              }, {
                "$type" : "SimpleField",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "label" : "diagramFileimg",
                "originalId" : "612c70ee-c6fa-49cd-81d6-7661c2fdacb3",
                "path" : "DiagramFileimg",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "612c70ee-c6fa-49cd-81d6-7661c2fdacb3",
                "bindingField" : "diagramFileimg",
                "bindingPath" : "diagramFileimg",
                "code" : "DiagramFileimg",
                "name" : "简图图片"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "defaultValue" : "",
                "multiLanguage" : false,
                "require" : false,
                "id" : "458ff765-bc3d-4b36-99fd-60da39465bfa",
                "path" : "MomISendVal",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "label" : "momISendVal",
                "code" : "MomISendVal",
                "originalId" : "458ff765-bc3d-4b36-99fd-60da39465bfa",
                "bindingPath" : "momISendVal",
                "bindingField" : "momISendVal",
                "name" : "是否传值"
              }, {
                "$type" : "ComplexField",
                "id" : "0672db43-9525-4e89-8c67-e2e8243600d4",
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo0672",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "name" : "创建人",
                    "id" : "0672db43-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "name" : "创建时间",
                    "id" : "0672db43-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "name" : "最后修改人",
                    "id" : "0672db43-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "name" : "最后修改时间",
                    "id" : "0672db43-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "originalId" : "0672db43-9525-4e89-8c67-e2e8243600d4",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "id" : "89c14226-290d-40de-9c44-a908b7442930",
                "path" : "MomlsAbandon",
                "label" : "momlsAbandon",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "code" : "MomlsAbandon",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon",
                "originalId" : "89c14226-290d-40de-9c44-a908b7442930",
                "name" : "是否弃用(0:否，1: 是)"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "id" : "b7e6764c-edc6-453f-b3d1-64f2c462db7f",
                "path" : "MomDataState",
                "label" : "momDataState",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "originalId" : "b7e6764c-edc6-453f-b3d1-64f2c462db7f",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "name" : "模板取值",
                "id" : "9675dfd8-6e57-40d8-9a94-7e87e5d88b6f",
                "type" : {
                  "$type" : "EnumType",
                  "name" : "Enum",
                  "displayName" : "枚举",
                  "enumValues" : [ {
                    "name" : "是",
                    "value" : "1"
                  }, {
                    "name" : "否",
                    "value" : "0"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "length" : 36,
                    "name" : "String",
                    "displayName" : "字符串"
                  }
                },
                "path" : "MomTemplateValue",
                "originalId" : "9675dfd8-6e57-40d8-9a94-7e87e5d88b6f",
                "code" : "MomTemplateValue",
                "label" : "momTemplateValue",
                "bindingPath" : "momTemplateValue",
                "bindingField" : "momTemplateValue"
              } ],
              "primary" : "id",
              "displayName" : "焊接简图图库",
              "name" : "DGMOMGLHQYHJJTTK"
            },
            "id" : "17e37323-bb6f-4eea-93d9-4071630b5bbd",
            "code" : "DGMOMGLHQYHJJTTK",
            "name" : "焊接简图图库"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "id" : "89628528-b2c8-4856-9f1c-b651f80b27a5",
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/SketchLibraryWH_frm",
          "code" : "SketchLibraryWH_frm",
          "variables" : [ ],
          "name" : "简图图库维护_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "SketchLibraryWH_state_machine",
          "name" : "简图图库维护_frm",
          "uri" : "23555652-7375-49d0-a693-af62073837e2",
          "code" : "SketchLibraryWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJJTWH.DGMOMGLHQYHJJTWH.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "焊接简图图库",
          "fields" : [ ],
          "stateMachine" : "SketchLibraryWH_state_machine",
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
            "isInvalid" : false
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
            "id" : "a91751af-ac00-4c47-bd68-c265816295d1",
            "code" : "rootviewmodelUploadAndUpdateRow1",
            "name" : "上传并更新行1",
            "params" : [ {
              "name" : "attachmentInfoFieldPath",
              "shownName" : "附件信息字段路径",
              "value" : "/diagramFileUP"
            }, {
              "name" : "rootDirId",
              "shownName" : "根目录id",
              "value" : "default-root"
            }, {
              "name" : "subDirName",
              "shownName" : "子目录名称",
              "value" : ""
            }, {
              "name" : "fileType",
              "shownName" : "附件类型（如.txt,.doc）",
              "value" : ""
            }, {
              "name" : "id",
              "shownName" : "数据id",
              "value" : ""
            } ],
            "handlerName" : "UploadAndUpdateRow",
            "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "132e17a7-5718-48c3-8e3a-ff251bc48536",
            "code" : "rootviewmodeluploadHeadImage1",
            "name" : "上传图片1",
            "params" : [ ],
            "handlerName" : "uploadHeadImage",
            "cmpId" : "c69c3634-312b-4be2-a7c2-8b23987f4a02",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "e1aea7c0-7456-43a2-a4b3-79ae366a1865",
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
            "id" : "0f5b4cc0-095c-4880-9398-75489137ef25",
            "code" : "rootviewmodelSaveAndClose1",
            "name" : "保存并关闭1",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            } ],
            "handlerName" : "SaveAndClose",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "焊接简图图库",
          "fields" : [ {
            "type" : "Form",
            "id" : "98038a1b-cab5-435e-a9a8-1907642fff5b",
            "fieldName" : "diagramName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          }, {
            "type" : "Form",
            "id" : "4bd9ff31-83bb-4406-b17d-21fee3b6f717",
            "fieldName" : "diagramCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "614d99de-1497-4526-86f9-290aab400e0b",
            "fieldName" : "diagramFileUP_FileName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "附件名称",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "614d99de-4fd6-49ff-a18a-f466a068f905",
            "fieldName" : "diagramFileUP_AttachmentId",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "614d99de-dd56-4cab-a54b-577a65f9eb6e",
            "fieldName" : "diagramFileUP_FileSize",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "614d99de-a1f5-4f6c-9c82-ddb10864c652",
            "fieldName" : "diagramFileUP_FileCreateTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "9675dfd8-6e57-40d8-9a94-7e87e5d88b6f",
            "fieldName" : "momTemplateValue",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : {
              "editor" : {
                "$type" : "RadioGroup"
              },
              "name" : "模板取值",
              "require" : false,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "260d2cc3-ab15-4802-b371-d74edf553129",
            "code" : "basicformviewmodeluploadHeadImage1",
            "name" : "上传图片1",
            "params" : [ ],
            "handlerName" : "uploadHeadImage",
            "cmpId" : "c69c3634-312b-4be2-a7c2-8b23987f4a02",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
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
                  "class" : "f-page-container d-block",
                  "style" : "width:100%;"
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
                        "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'简图图库维护'}}</h4>"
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
                        "id" : "toolBarItem-oyko",
                        "type" : "ToolBarItem",
                        "appearance" : null,
                        "disable" : false,
                        "text" : "上传",
                        "items" : [ ],
                        "visible" : false,
                        "click" : "rootviewmodelUploadAndUpdateRow1",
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
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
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
                    "disable" : "!viewModel.stateMachine['canCancel']",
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
                "isLikeCardContainer" : false,
                "inlineStyle" : null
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
          "onInit" : "",
          "contents" : [ {
            "id" : "basic-form-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-form f-section-in-mainsubcard"
            },
            "visible" : true,
            "mainTitle" : "填报信息",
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
                "id" : "diagramName_98038a1b_iqq8",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "简图名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "diagramName",
                  "field" : "98038a1b-cab5-435e-a9a8-1907642fff5b",
                  "fullPath" : "DiagramName"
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
                "path" : "diagramName",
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
                "id" : "diagramCode_4bd9ff31_0y87",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "简图编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "diagramCode",
                  "field" : "4bd9ff31-83bb-4406-b17d-21fee3b6f717",
                  "fullPath" : "DiagramCode"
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
                "path" : "diagramCode",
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
                "id" : "momTemplateValue_9675dfd8_1t0c",
                "type" : "RadioGroup",
                "titleSourceType" : "static",
                "title" : "模板取值",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTemplateValue",
                  "field" : "9675dfd8-6e57-40d8-9a94-7e87e5d88b6f",
                  "fullPath" : "MomTemplateValue"
                },
                "placeHolder" : "",
                "enumData" : [ {
                  "name" : "是",
                  "value" : "1"
                }, {
                  "name" : "否",
                  "value" : "0"
                } ],
                "isHorizontal" : true,
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "dataSourceType" : "static",
                "textField" : "name",
                "valueField" : "value",
                "path" : "momTemplateValue",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "change",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "diagramFileUP_AttachmentId_614d99de_ylwp",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "附件Id",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "diagramFileUP_AttachmentId",
                  "field" : "614d99de-4fd6-49ff-a18a-f466a068f905",
                  "fullPath" : "DiagramFileUP.AttachmentId"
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
                "path" : "diagramFileUP.attachmentId",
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
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "diagramFileUP_FileName_614d99de_dq2r",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "附件名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "diagramFileUP_FileName",
                  "field" : "614d99de-1497-4526-86f9-290aab400e0b",
                  "fullPath" : "DiagramFileUP.FileName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 512,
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
                "path" : "diagramFileUP.fileName",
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
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "diagramFileUP_FileSize_614d99de_kley",
                "type" : "NumericBox",
                "titleSourceType" : "static",
                "title" : "附件大小",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "diagramFileUP_FileSize",
                  "field" : "614d99de-dd56-4cab-a54b-577a65f9eb6e",
                  "fullPath" : "DiagramFileUP.FileSize"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "textAlign" : "left",
                "precisionSourceType" : "static",
                "precision" : 8,
                "validation" : null,
                "maxValue" : null,
                "minValue" : null,
                "step" : 1,
                "useThousands" : true,
                "formatter" : null,
                "parser" : null,
                "canNull" : true,
                "bigNumber" : false,
                "maxLength" : 128,
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : false,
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
                "path" : "diagramFileUP.fileSize",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "diagramFileUP_FileCreateTime_614d99de_aheu",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "附件上传时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "diagramFileUP_FileCreateTime",
                  "field" : "614d99de-a1f5-4f6c-9c82-ddb10864c652",
                  "fullPath" : "DiagramFileUP.FileCreateTime"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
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
                "visible" : false,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "localization" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "hourStep" : 1,
                "minuteStep" : 1,
                "secondStep" : 1,
                "firstDayOfWeek" : "mo",
                "path" : "diagramFileUP.fileCreateTime",
                "localizationType" : "DateTime",
                "format" : "'yyyy-MM-dd'",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              }, {
                "id" : "header-image",
                "type" : "HtmlTemplate",
                "html" : "<div class=\"col-12\">\r\n    <div class=\"farris-group-wrap\">\r\n        <div class=\"form-group farris-form-group\">\r\n            <label class=\"col-form-label\">\r\n                <button class=\"btn btn-link ml-2\" type=\"button\" (click)=\"viewModel.basicformviewmodeluploadHeadImage1()\">上传简图</button>\r\n            </label>\r\n            <div class=\"farris-input-wrap\">\r\n                <div class=\"f-imgcontainer-in-form\">\r\n                    <img src=\"{{ viewModel.bindingData['diagramFileUP'] ? (viewModel.bindingData['diagramFileUP']['attachmentId'] | imageIdToUrl): '' }}\" >\r\n                </div>\r\n            </div>\r\n        </div>\r\n    </div>\r\n</div>"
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
            "host" : "e1aea7c0-7456-43a2-a4b3-79ae366a1865",
            "handler" : "Close"
          }, {
            "host" : "0f5b4cc0-095c-4880-9398-75489137ef25",
            "handler" : "SaveAndClose"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-front/metadata/components",
          "name" : "AttachmentController.webcmd",
          "refedHandlers" : [ {
            "host" : "a91751af-ac00-4c47-bd68-c265816295d1",
            "handler" : "UploadAndUpdateRow"
          } ],
          "code" : "AttachmentController",
          "nameSpace" : "Inspur.GS.Gsp.Web.AttachmentCmp"
        }, {
          "id" : "c69c3634-312b-4be2-a7c2-8b23987f4a02",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJJTWH/bo-dgmomglhqyhjjtwh-front/metadata/components",
          "name" : "SketchLibraryWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "132e17a7-5718-48c3-8e3a-ff251bc48536",
            "handler" : "uploadHeadImage"
          }, {
            "host" : "260d2cc3-ab15-4802-b371-d74edf553129",
            "handler" : "uploadHeadImage"
          } ],
          "code" : "SketchLibraryWH_frm_Controller",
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
            "code" : "saveClick",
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
        "expressions" : [ ],
        "metadataId" : "a62863b3-3bfc-46b5-97f1-9765c1909fb9",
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
            "id" : "toolBarItem-oyko",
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
                "id" : "a91751af-ac00-4c47-bd68-c265816295d1",
                "label" : "rootviewmodelUploadAndUpdateRow1",
                "name" : "上传并更新行1",
                "handlerName" : "UploadAndUpdateRow",
                "params" : [ {
                  "name" : "attachmentInfoFieldPath",
                  "shownName" : "附件信息字段路径",
                  "value" : "/diagramFileUP"
                }, {
                  "name" : "rootDirId",
                  "shownName" : "根目录id",
                  "value" : "default-root"
                }, {
                  "name" : "subDirName",
                  "shownName" : "子目录名称",
                  "value" : ""
                }, {
                  "name" : "fileType",
                  "shownName" : "附件类型（如.txt,.doc）",
                  "value" : ""
                }, {
                  "name" : "id",
                  "shownName" : "数据id",
                  "value" : ""
                } ],
                "cmpId" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "2eb7bbd1-fabd-4d0f-991d-7242f53225b1",
                "label" : "AttachmentController",
                "name" : "附件控制器"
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
                "id" : "0f5b4cc0-095c-4880-9398-75489137ef25",
                "label" : "rootviewmodelSaveAndClose1",
                "name" : "保存并关闭1",
                "handlerName" : "SaveAndClose",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel",
                  "defaultValue" : null
                } ],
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
                "id" : "e1aea7c0-7456-43a2-a4b3-79ae366a1865",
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
    "Id" : "a62863b3-3bfc-46b5-97f1-9765c1909fb9",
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