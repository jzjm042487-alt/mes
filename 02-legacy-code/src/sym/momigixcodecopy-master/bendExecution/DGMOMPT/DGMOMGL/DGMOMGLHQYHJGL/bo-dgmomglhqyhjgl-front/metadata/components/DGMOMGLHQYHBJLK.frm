{
  "Header" : {
    "Code" : "DGMOMGLHQYHBJLK",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
    "CertId" : null,
    "Name" : "烘焙记录卡",
    "FileName" : "DGMOMGLHQYHBJLK.frm",
    "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a",
    "Language" : null,
    "Extendable" : false,
    "ID" : "39dc3af9-1a6e-4757-a696-511a3a6d2239",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "9aeb3234-a531-40dc-9621-a73bf097c044",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
      "Code" : "DGMOMGLHQYHBJLK.frm",
      "Name" : "DGMOMGLHQYHBJLK.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "39dc3af9-1a6e-4757-a696-511a3a6d2239",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYHBJLK",
        "code" : "DGMOMGLHQYHBJLK",
        "name" : "烘焙记录卡",
        "caption" : "烘焙记录卡",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-11-29T06:20:34.382Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "45399317-b734-48dc-895e-605ca5595127",
          "eapiCode" : "DGMOMGLHQYHBJLK_frm",
          "eapiName" : "烘焙记录卡_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "name" : "烘焙记录卡_frm",
          "id" : "63435f68-f7ef-4853-87ac-91f356e21dc5",
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "烘焙记录卡",
            "id" : "4c7dbd3b-1ba4-4b01-b47e-1d71493335f0",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "name" : "主键",
                "id" : "6130d077-2fd6-4ef3-acfa-a7a7697acb12",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "6130d077-2fd6-4ef3-acfa-a7a7697acb12",
                "label" : "id",
                "code" : "ID",
                "bindingField" : "id",
                "bindingPath" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "name" : "版本",
                "id" : "d6572600-b640-4010-b2af-fd480c65a24c",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "d6572600-b640-4010-b2af-fd480c65a24c",
                "label" : "version",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "烘机管理id",
                "id" : "157f55bb-534d-4815-a3ed-7d745657a01c",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "烘机管理id",
                    "id" : "1a02c1b9-0ab2-4ad8-8be3-50186469859f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHJGLId.MomHJGLId",
                    "originalId" : "1a02c1b9-0ab2-4ad8-8be3-50186469859f",
                    "label" : "momHJGLId",
                    "code" : "MomHJGLId",
                    "bindingField" : "momHJGLId",
                    "bindingPath" : "momHJGLId.momHJGLId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "66a71163-c17c-44c6-863a-beea77ef2451",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHJGLId.MomHJGLId_ID",
                    "originalId" : "66a71163-c17c-44c6-863a-beea77ef2451",
                    "label" : "momHJGLId_ID",
                    "code" : "ID",
                    "bindingField" : "momHJGLId_MomHJGLId_ID",
                    "bindingPath" : "momHJGLId.momHJGLId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "烘机编号",
                    "id" : "ecd3fc11-21b1-4cb1-8758-003fc9188e22",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHJGLId.MomHJGLId_MomDryingMachineNumber",
                    "originalId" : "ecd3fc11-21b1-4cb1-8758-003fc9188e22",
                    "label" : "momHJGLId_MomDryingMachineNumber",
                    "code" : "MomDryingMachineNumber",
                    "bindingField" : "momHJGLId_MomHJGLId_MomDryingMachineNumber",
                    "bindingPath" : "momHJGLId.momHJGLId_MomDryingMachineNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "烘机名称",
                    "id" : "7b7e053a-4909-46c0-af40-f50b5fab13e8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHJGLId.MomHJGLId_MomDryingMachineName",
                    "originalId" : "7b7e053a-4909-46c0-af40-f50b5fab13e8",
                    "label" : "momHJGLId_MomDryingMachineName",
                    "code" : "MomDryingMachineName",
                    "bindingField" : "momHJGLId_MomHJGLId_MomDryingMachineName",
                    "bindingPath" : "momHJGLId.momHJGLId_MomDryingMachineName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "烘机类型",
                    "id" : "f1e948fd-fba6-4d70-90fc-5f2e82256c4a",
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
                        "name" : "常规",
                        "value" : "0"
                      }, {
                        "name" : "核电",
                        "value" : "1"
                      } ]
                    },
                    "path" : "MomHJGLId.MomHJGLId_MomDryingMachineType",
                    "originalId" : "f1e948fd-fba6-4d70-90fc-5f2e82256c4a",
                    "label" : "momHJGLId_MomDryingMachineType",
                    "code" : "MomDryingMachineType",
                    "bindingField" : "momHJGLId_MomHJGLId_MomDryingMachineType",
                    "bindingPath" : "momHJGLId.momHJGLId_MomDryingMachineType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "烘机状态（0：空闲中 1：烘焙中 2：保温中 3：维修中 4：暂停中 5:装炉中）",
                    "id" : "1df05377-6526-4533-85df-d330a73a2d50",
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
                        "name" : "空闲中",
                        "value" : "0"
                      }, {
                        "name" : "烘焙中",
                        "value" : "1"
                      }, {
                        "name" : "保温中",
                        "value" : "2"
                      }, {
                        "name" : "维修中",
                        "value" : "3"
                      }, {
                        "name" : "暂停中",
                        "value" : "4"
                      }, {
                        "name" : "装炉中",
                        "value" : "5"
                      } ]
                    },
                    "path" : "MomHJGLId.MomHJGLId_MomDryingMachineStatus",
                    "originalId" : "1df05377-6526-4533-85df-d330a73a2d50",
                    "bindingPath" : "momHJGLId.momHJGLId_MomDryingMachineStatus",
                    "bindingField" : "momHJGLId_MomHJGLId_MomDryingMachineStatus",
                    "code" : "MomDryingMachineStatus",
                    "label" : "momHJGLId_MomDryingMachineStatus"
                  } ],
                  "primary" : "momHJGLId",
                  "entities" : [ ],
                  "name" : "DGMOMGLSYMHJGL1a02",
                  "displayName" : "烘机管理"
                },
                "path" : "MomHJGLId",
                "originalId" : "157f55bb-534d-4815-a3ed-7d745657a01c",
                "label" : "momHJGLId",
                "code" : "MomHJGLId",
                "bindingField" : "momHJGLId",
                "bindingPath" : "momHJGLId"
              }, {
                "$type" : "ComplexField",
                "name" : "库存明细id",
                "id" : "e9c6f3ef-f3e3-4f4b-9ac3-3a788adfc010",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "库存明细id",
                    "id" : "794967ec-b0df-4fab-bd7e-30c0987e1d06",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId",
                    "originalId" : "794967ec-b0df-4fab-bd7e-30c0987e1d06",
                    "label" : "momInventoryId",
                    "code" : "MomInventoryId",
                    "bindingField" : "momInventoryId",
                    "bindingPath" : "momInventoryId.momInventoryId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "主键",
                    "id" : "3c4ca620-610a-43c1-8bb1-1af37ef9cf02",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_ID",
                    "originalId" : "3c4ca620-610a-43c1-8bb1-1af37ef9cf02",
                    "label" : "momInventoryId_ID",
                    "code" : "ID",
                    "bindingField" : "momInventoryId_MomInventoryId_ID",
                    "bindingPath" : "momInventoryId.momInventoryId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "物料信息id",
                    "id" : "17fcfbe8-b7c7-4137-91d6-6686551545be",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId",
                    "originalId" : "17fcfbe8-b7c7-4137-91d6-6686551545be",
                    "label" : "momInventoryId_MomMaterialId",
                    "code" : "MomMaterialId",
                    "bindingField" : "momInventoryId_MomInventoryId_MomMaterialId",
                    "bindingPath" : "momInventoryId.momInventoryId_MomMaterialId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "检验编码",
                    "id" : "de62522c-64b2-4cd4-8fa0-abb72dbdcbde",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomInspectionCode",
                    "originalId" : "de62522c-64b2-4cd4-8fa0-abb72dbdcbde",
                    "label" : "momInventoryId_MomInspectionCode",
                    "code" : "MomInspectionCode",
                    "bindingField" : "momInventoryId_MomInventoryId_MomInspectionCode",
                    "bindingPath" : "momInventoryId.momInventoryId_MomInspectionCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "实物库存",
                    "id" : "7468c0a1-1ad7-4d5b-964c-60ad61218b49",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomPhysicallnventory",
                    "originalId" : "7468c0a1-1ad7-4d5b-964c-60ad61218b49",
                    "label" : "momInventoryId_MomPhysicallnventory",
                    "code" : "MomPhysicallnventory",
                    "bindingField" : "momInventoryId_MomInventoryId_MomPhysicallnventory",
                    "bindingPath" : "momInventoryId.momInventoryId_MomPhysicallnventory"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "有效期",
                    "id" : "5fb6a2d4-18e7-4e48-b413-e263692561a1",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomPeriodValidity",
                    "originalId" : "5fb6a2d4-18e7-4e48-b413-e263692561a1",
                    "label" : "momInventoryId_MomPeriodValidity",
                    "code" : "MomPeriodValidity",
                    "bindingField" : "momInventoryId_MomInventoryId_MomPeriodValidity",
                    "bindingPath" : "momInventoryId.momInventoryId_MomPeriodValidity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "货位id",
                    "id" : "072328bf-f60a-4b64-854a-7334a84eea0f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomGoodsAllocationId",
                    "originalId" : "072328bf-f60a-4b64-854a-7334a84eea0f",
                    "label" : "momInventoryId_MomGoodsAllocationId",
                    "code" : "MomGoodsAllocationId",
                    "bindingField" : "momInventoryId_MomInventoryId_MomGoodsAllocationId",
                    "bindingPath" : "momInventoryId.momInventoryId_MomGoodsAllocationId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "牌号",
                    "id" : "35d9b771-ad36-403f-9ca4-b303861c6f11",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "originalId" : "35d9b771-ad36-403f-9ca4-b303861c6f11",
                    "label" : "momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "code" : "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
                    "bindingField" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "bindingPath" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "规格",
                    "id" : "092e8d97-f531-4453-8037-3fc8669a0753",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "originalId" : "092e8d97-f531-4453-8037-3fc8669a0753",
                    "label" : "momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)",
                    "bindingField" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "物料编码",
                    "id" : "75e6a53c-feb4-41c1-a00a-f03da3ac60a0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "originalId" : "75e6a53c-feb4-41c1-a00a-f03da3ac60a0",
                    "label" : "momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)",
                    "bindingField" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "物料名称",
                    "id" : "4cca22ea-fabb-49d3-9571-55173435627b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "originalId" : "4cca22ea-fabb-49d3-9571-55173435627b",
                    "label" : "momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)",
                    "bindingField" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "单位",
                    "id" : "e4a653c4-20d6-420a-ae24-e0c4531c564b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "originalId" : "e4a653c4-20d6-420a-ae24-e0c4531c564b",
                    "label" : "momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "code" : "MomUnit(MomMaterialId)(MomlnOrOutBoundId)",
                    "bindingField" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "bindingPath" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "货位",
                    "id" : "b733fefb-83df-4323-a86e-3c87ccc45fb9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "b733fefb-83df-4323-a86e-3c87ccc45fb9",
                    "label" : "momInventoryId_MomGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                    "bindingField" : "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momInventoryId.momInventoryId_MomGoodsAllocation_MomGoodsAllocation"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "开始烘焙时间",
                    "id" : "2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomStartBakingTime",
                    "code" : "MomStartBakingTime",
                    "label" : "momInventoryId_MomStartBakingTime",
                    "bindingField" : "momInventoryId_MomInventoryId_MomStartBakingTime",
                    "bindingPath" : "momInventoryId.momInventoryId_MomStartBakingTime",
                    "originalId" : "2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "完成烘焙时间",
                    "id" : "d9d3c7fe-746d-4d24-b8ca-657db4f0e21c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomEndBakingTime",
                    "code" : "MomEndBakingTime",
                    "label" : "momInventoryId_MomEndBakingTime",
                    "bindingField" : "momInventoryId_MomInventoryId_MomEndBakingTime",
                    "bindingPath" : "momInventoryId.momInventoryId_MomEndBakingTime",
                    "originalId" : "d9d3c7fe-746d-4d24-b8ca-657db4f0e21c"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "实际最低温度",
                    "id" : "110019be-2492-4af1-8d8f-95bebd0185bf",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomActualMinTemp",
                    "code" : "MomActualMinTemp",
                    "label" : "momInventoryId_MomActualMinTemp",
                    "bindingField" : "momInventoryId_MomInventoryId_MomActualMinTemp",
                    "bindingPath" : "momInventoryId.momInventoryId_MomActualMinTemp",
                    "originalId" : "110019be-2492-4af1-8d8f-95bebd0185bf"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "实际最高温度",
                    "id" : "4c4d2d18-b751-47d1-becc-1c877795b964",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomActualMaxTemp",
                    "code" : "MomActualMaxTemp",
                    "label" : "momInventoryId_MomActualMaxTemp",
                    "bindingField" : "momInventoryId_MomInventoryId_MomActualMaxTemp",
                    "bindingPath" : "momInventoryId.momInventoryId_MomActualMaxTemp",
                    "originalId" : "4c4d2d18-b751-47d1-becc-1c877795b964"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "name" : "达到温度时间",
                    "id" : "effaf34b-23c1-4f16-ab83-2f374b68e5a2",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomReachTempTime",
                    "code" : "MomReachTempTime",
                    "label" : "momInventoryId_MomReachTempTime",
                    "bindingField" : "momInventoryId_MomInventoryId_MomReachTempTime",
                    "bindingPath" : "momInventoryId.momInventoryId_MomReachTempTime",
                    "originalId" : "effaf34b-23c1-4f16-ab83-2f374b68e5a2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "物料编码",
                    "id" : "b44c3e8c-6ccc-4dc8-8320-4aa7cdc952ea",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomMaterialCode",
                    "originalId" : "b44c3e8c-6ccc-4dc8-8320-4aa7cdc952ea",
                    "bindingPath" : "momInventoryId.momInventoryId_MomMaterialId_MomMaterialCode",
                    "bindingField" : "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "label" : "momInventoryId_MomMaterialId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "物料名称",
                    "id" : "278fc16c-8864-45ba-b041-985db0192f0d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomMaterialName",
                    "originalId" : "278fc16c-8864-45ba-b041-985db0192f0d",
                    "bindingPath" : "momInventoryId.momInventoryId_MomMaterialId_MomMaterialName",
                    "bindingField" : "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "label" : "momInventoryId_MomMaterialId_MomMaterialName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "规格",
                    "id" : "e9042099-29cc-48a3-8f81-91405806d156",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomSpecifications",
                    "originalId" : "e9042099-29cc-48a3-8f81-91405806d156",
                    "bindingPath" : "momInventoryId.momInventoryId_MomMaterialId_MomSpecifications",
                    "bindingField" : "momInventoryId_MomInventoryId_MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "label" : "momInventoryId_MomMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "有效期",
                    "id" : "fc49a224-7662-4e3c-a43c-142a968a8819",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomPeriodValidity",
                    "originalId" : "fc49a224-7662-4e3c-a43c-142a968a8819",
                    "bindingPath" : "momInventoryId.momInventoryId_MomMaterialId_MomPeriodValidity",
                    "bindingField" : "momInventoryId_MomInventoryId_MomMaterialId_MomPeriodValidity",
                    "code" : "MomPeriodValidity(MomMaterialId)",
                    "label" : "momInventoryId_MomMaterialId_MomPeriodValidity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "单位",
                    "id" : "1bbd059e-c873-4b79-9861-a939a55752eb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomUnit",
                    "originalId" : "1bbd059e-c873-4b79-9861-a939a55752eb",
                    "bindingPath" : "momInventoryId.momInventoryId_MomMaterialId_MomUnit",
                    "bindingField" : "momInventoryId_MomInventoryId_MomMaterialId_MomUnit",
                    "code" : "MomUnit(MomMaterialId)",
                    "label" : "momInventoryId_MomMaterialId_MomUnit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "牌号",
                    "id" : "e6bdf0dc-8365-458e-80a9-4ba13bf426a9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomMark",
                    "originalId" : "e6bdf0dc-8365-458e-80a9-4ba13bf426a9",
                    "bindingPath" : "momInventoryId.momInventoryId_MomMaterialId_MomMark",
                    "bindingField" : "momInventoryId_MomInventoryId_MomMaterialId_MomMark",
                    "code" : "MomMark(MomMaterialId)",
                    "label" : "momInventoryId_MomMaterialId_MomMark"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "烘焙次数",
                    "id" : "62bd718c-02fd-40e9-992a-fbf1de2995e2",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomBakingCount",
                    "originalId" : "62bd718c-02fd-40e9-992a-fbf1de2995e2",
                    "bindingField" : "momInventoryId_MomInventoryId_MomBakingCount",
                    "bindingPath" : "momInventoryId.momInventoryId_MomBakingCount",
                    "label" : "momInventoryId_MomBakingCount",
                    "code" : "MomBakingCount"
                  } ],
                  "primary" : "momInventoryId",
                  "entities" : [ ],
                  "name" : "DGMOMGLLJJCKGLKCMX7949",
                  "displayName" : "库存明细"
                },
                "path" : "MomInventoryId",
                "originalId" : "e9c6f3ef-f3e3-4f4b-9ac3-3a788adfc010",
                "label" : "momInventoryId",
                "code" : "MomInventoryId",
                "bindingField" : "momInventoryId",
                "bindingPath" : "momInventoryId"
              }, {
                "$type" : "ComplexField",
                "name" : "操作人",
                "id" : "9a630413-2844-422d-8e70-e43aad327413",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "操作人",
                    "id" : "6f2af5fd-76a0-4c14-b4aa-9dffedec5b38",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId",
                    "originalId" : "6f2af5fd-76a0-4c14-b4aa-9dffedec5b38",
                    "label" : "momEmployeeId",
                    "code" : "MomEmployeeId",
                    "bindingField" : "momEmployeeId",
                    "bindingPath" : "momEmployeeId.momEmployeeId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "ID",
                    "id" : "99f053ad-05d4-43ba-b2f5-9214ef77cc10",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_ID",
                    "originalId" : "99f053ad-05d4-43ba-b2f5-9214ef77cc10",
                    "label" : "momEmployeeId_ID",
                    "code" : "ID",
                    "bindingField" : "momEmployeeId_MomEmployeeId_ID",
                    "bindingPath" : "momEmployeeId.momEmployeeId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "编号",
                    "id" : "c6284482-126f-4ebb-95bf-cb911114de92",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_Code",
                    "originalId" : "c6284482-126f-4ebb-95bf-cb911114de92",
                    "label" : "momEmployeeId_Code",
                    "code" : "Code",
                    "bindingField" : "momEmployeeId_MomEmployeeId_Code",
                    "bindingPath" : "momEmployeeId.momEmployeeId_Code"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "名称",
                    "id" : "74273ca4-e472-4bba-a936-00f1e44851e5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_Name",
                    "originalId" : "74273ca4-e472-4bba-a936-00f1e44851e5",
                    "label" : "momEmployeeId_Name",
                    "code" : "Name",
                    "bindingField" : "momEmployeeId_MomEmployeeId_Name",
                    "bindingPath" : "momEmployeeId.momEmployeeId_Name"
                  } ],
                  "primary" : "momEmployeeId",
                  "entities" : [ ],
                  "name" : "GspUser6f2a",
                  "displayName" : "用户"
                },
                "path" : "MomEmployeeId",
                "originalId" : "9a630413-2844-422d-8e70-e43aad327413",
                "label" : "momEmployeeId",
                "code" : "MomEmployeeId",
                "bindingField" : "momEmployeeId",
                "bindingPath" : "momEmployeeId"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "5dffa7b5-b09d-4fc9-b986-2ba83f67862c",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo5dff",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "name" : "创建人",
                    "id" : "5dffa7b5-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "code" : "CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "name" : "创建时间",
                    "id" : "5dffa7b5-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "code" : "CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "name" : "最后修改人",
                    "id" : "5dffa7b5-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "code" : "LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "name" : "最后修改时间",
                    "id" : "5dffa7b5-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "code" : "LastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "originalId" : "5dffa7b5-b09d-4fc9-b986-2ba83f67862c",
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "143899c1-4075-4260-852f-37a40f9ff558",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "originalId" : "143899c1-4075-4260-852f-37a40f9ff558",
                "label" : "momDataState",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "移库任务主表Id",
                "id" : "30966c75-1593-41ed-90aa-a0d9d4e6b831",
                "type" : {
                  "$type" : "EntityType",
                  "entities" : [ ],
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "移库任务主表Id",
                    "id" : "6b44afb3-4f0d-4c95-aee6-bf2f913a8348",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId",
                    "originalId" : "6b44afb3-4f0d-4c95-aee6-bf2f913a8348",
                    "label" : "momMigrationTaskId",
                    "code" : "MomMigrationTaskId",
                    "bindingField" : "momMigrationTaskId",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "c3786fcc-6357-47de-a8b1-d5491ea3981a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_ID",
                    "originalId" : "c3786fcc-6357-47de-a8b1-d5491ea3981a",
                    "label" : "momMigrationTaskId_ID",
                    "code" : "ID",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_ID",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "执行状态 (0: 未开始 1：执行中 2：已完成）",
                    "id" : "df8e2a33-5869-41e1-af8b-74dbb3da26d3",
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
                        "name" : "未开始",
                        "value" : "0"
                      }, {
                        "name" : "执行中",
                        "value" : "1"
                      }, {
                        "name" : "已完成",
                        "value" : "2"
                      } ]
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomExecutionStatus",
                    "originalId" : "df8e2a33-5869-41e1-af8b-74dbb3da26d3",
                    "label" : "momMigrationTaskId_MomExecutionStatus",
                    "code" : "MomExecutionStatus",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomExecutionStatus"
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
                    "name" : "移库时间",
                    "id" : "ca8c9ac6-e472-4c68-8401-5272350d2233",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomTansferTime",
                    "originalId" : "ca8c9ac6-e472-4c68-8401-5272350d2233",
                    "label" : "momMigrationTaskId_MomTansferTime",
                    "code" : "MomTansferTime",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomTansferTime",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomTansferTime"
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
                    "name" : "任务时间",
                    "id" : "948db71b-b960-44a0-8182-ea66f397b3bd",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomTaskTime",
                    "originalId" : "948db71b-b960-44a0-8182-ea66f397b3bd",
                    "label" : "momMigrationTaskId_MomTaskTime",
                    "code" : "MomTaskTime",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomTaskTime",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomTaskTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "申请人",
                    "id" : "0c12bc19-7654-4eb7-8a7b-107b19490a5a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomEmployeeld",
                    "originalId" : "0c12bc19-7654-4eb7-8a7b-107b19490a5a",
                    "label" : "momMigrationTaskId_MomEmployeeld",
                    "code" : "MomEmployeeld",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomEmployeeld",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomEmployeeld"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "生成方式 (0: 手动生成 1：自动生成）",
                    "id" : "089b014d-5350-419f-892c-2f2b9ee92c28",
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
                        "name" : "手动生成",
                        "value" : "0"
                      }, {
                        "name" : "自动生成",
                        "value" : "1"
                      } ]
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomGenerationMethod",
                    "originalId" : "089b014d-5350-419f-892c-2f2b9ee92c28",
                    "label" : "momMigrationTaskId_MomGenerationMethod",
                    "code" : "MomGenerationMethod",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomGenerationMethod"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "任务编号",
                    "id" : "a268ebfd-6bba-4a05-82bd-ea63aa803b98",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomTaskNumber",
                    "originalId" : "a268ebfd-6bba-4a05-82bd-ea63aa803b98",
                    "label" : "momMigrationTaskId_MomTaskNumber",
                    "code" : "MomTaskNumber",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomTaskNumber",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomTaskNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "作业仓库",
                    "id" : "3963fa5c-4f34-4b29-8fd6-4d5f29624842",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomWarehouseId",
                    "originalId" : "3963fa5c-4f34-4b29-8fd6-4d5f29624842",
                    "label" : "momMigrationTaskId_MomWarehouseId",
                    "code" : "MomWarehouseId",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomWarehouseId",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "烘焙时间",
                    "id" : "e4983e21-8ba6-47a1-9eba-030125f89b84",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingTime",
                    "originalId" : "e4983e21-8ba6-47a1-9eba-030125f89b84",
                    "label" : "momMigrationTaskId_MomBakingTime",
                    "code" : "MomBakingTime",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomBakingTime",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomBakingTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "烘焙温度",
                    "id" : "506294be-3862-461e-8088-343e613596c2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingTemperature",
                    "originalId" : "506294be-3862-461e-8088-343e613596c2",
                    "label" : "momMigrationTaskId_MomBakingTemperature",
                    "code" : "MomBakingTemperature",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomBakingTemperature"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "总烘焙量",
                    "id" : "0fe5a9a5-2a13-45df-9d04-7d1ba3cdbd80",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomSumBakingVolume",
                    "originalId" : "0fe5a9a5-2a13-45df-9d04-7d1ba3cdbd80",
                    "label" : "momMigrationTaskId_MomSumBakingVolume",
                    "code" : "MomSumBakingVolume",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomSumBakingVolume"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "待烘焙量",
                    "id" : "2d5a38e3-ca04-4c35-963e-736302c6b94d",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomWaitBakingVolume",
                    "originalId" : "2d5a38e3-ca04-4c35-963e-736302c6b94d",
                    "label" : "momMigrationTaskId_MomWaitBakingVolume",
                    "code" : "MomWaitBakingVolume",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomWaitBakingVolume"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "烘焙明细",
                    "id" : "cf9be38c-5ca6-425f-9dd1-91c29e730db4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 500,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingDetails",
                    "originalId" : "cf9be38c-5ca6-425f-9dd1-91c29e730db4",
                    "label" : "momMigrationTaskId_MomBakingDetails",
                    "code" : "MomBakingDetails",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomBakingDetails",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomBakingDetails"
                  } ],
                  "primary" : "momMigrationTaskId",
                  "name" : "DGMOMGLYKRW6b44",
                  "displayName" : "移库任务"
                },
                "path" : "MomMigrationTaskId",
                "originalId" : "30966c75-1593-41ed-90aa-a0d9d4e6b831",
                "label" : "momMigrationTaskId",
                "code" : "MomMigrationTaskId",
                "bindingField" : "momMigrationTaskId",
                "bindingPath" : "momMigrationTaskId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "烘焙状态",
                "id" : "8a7ffbde-4408-4c9a-9dc3-59e38787bcc9",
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
                    "name" : "待烘焙",
                    "value" : "0"
                  }, {
                    "name" : "烘焙中",
                    "value" : "1"
                  }, {
                    "name" : "停炉中",
                    "value" : "2"
                  }, {
                    "name" : "保温中",
                    "value" : "3"
                  }, {
                    "name" : "已结束",
                    "value" : "4"
                  } ]
                },
                "path" : "MomBakingStatus",
                "originalId" : "8a7ffbde-4408-4c9a-9dc3-59e38787bcc9",
                "label" : "momBakingStatus",
                "code" : "MomBakingStatus",
                "bindingField" : "momBakingStatus",
                "bindingPath" : "momBakingStatus"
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
                "name" : "烘焙开始时间",
                "id" : "bb51e2ab-5fac-44a7-b709-57a011db8ee8",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomBakingStartTime",
                "originalId" : "bb51e2ab-5fac-44a7-b709-57a011db8ee8",
                "label" : "momBakingStartTime",
                "code" : "MomBakingStartTime",
                "bindingField" : "momBakingStartTime",
                "bindingPath" : "momBakingStartTime"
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
                "name" : "烘焙结束时间",
                "id" : "707722fc-51e4-4a41-b5ec-b71bb30bb6e1",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomBakingEndTime",
                "originalId" : "707722fc-51e4-4a41-b5ec-b71bb30bb6e1",
                "label" : "momBakingEndTime",
                "code" : "MomBakingEndTime",
                "bindingField" : "momBakingEndTime",
                "bindingPath" : "momBakingEndTime"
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
                "name" : "保温开始时间",
                "id" : "a4c146f8-726a-47fc-8e2b-f2f0d263c738",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomBWStartTime",
                "originalId" : "a4c146f8-726a-47fc-8e2b-f2f0d263c738",
                "label" : "momBWStartTime",
                "code" : "MomBWStartTime",
                "bindingField" : "momBWStartTime",
                "bindingPath" : "momBWStartTime"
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
                "name" : "最大保温时间",
                "id" : "808ee03d-54c3-4aa4-a0bc-b7e45977ca0d",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomMaxBWTime",
                "originalId" : "808ee03d-54c3-4aa4-a0bc-b7e45977ca0d",
                "label" : "momMaxBWTime",
                "code" : "MomMaxBWTime",
                "bindingField" : "momMaxBWTime",
                "bindingPath" : "momMaxBWTime"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "bindingPath" : "momMaxFurnacesNum",
                "bindingField" : "momMaxFurnacesNum",
                "name" : "最大装炉量",
                "id" : "fcc2bde3-6d13-4c47-b38a-d47d2d5979f5",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomMaxFurnacesNum",
                "label" : "momMaxFurnacesNum",
                "code" : "MomMaxFurnacesNum",
                "originalId" : "fcc2bde3-6d13-4c47-b38a-d47d2d5979f5"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "defaultValue" : "",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "bindingPath" : "momActualFurnacesNum",
                "bindingField" : "momActualFurnacesNum",
                "name" : "实际装炉量",
                "id" : "a1af5f13-8aaf-4c03-9110-cfc217b530d8",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomActualFurnacesNum",
                "label" : "momActualFurnacesNum",
                "code" : "MomActualFurnacesNum",
                "originalId" : "a1af5f13-8aaf-4c03-9110-cfc217b530d8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "数据区分（列表过滤用-----正常烘焙）",
                "id" : "144bf65d-2457-477c-b3df-489498878d96",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomType",
                "label" : "momType",
                "originalId" : "144bf65d-2457-477c-b3df-489498878d96",
                "code" : "MomType",
                "bindingPath" : "momType",
                "bindingField" : "momType"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "烘焙数量",
                "id" : "6b211d32-16e5-4a61-8a83-b3edd275bc39",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomBakingNumber",
                "originalId" : "6b211d32-16e5-4a61-8a83-b3edd275bc39",
                "bindingField" : "momBakingNumber",
                "bindingPath" : "momBakingNumber",
                "label" : "momBakingNumber",
                "code" : "MomBakingNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "烘焙次数",
                "id" : "aa6de294-f7da-4e17-a4f6-6fbe7ddc8003",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomBakingCount",
                "originalId" : "aa6de294-f7da-4e17-a4f6-6fbe7ddc8003",
                "bindingField" : "momBakingCount",
                "bindingPath" : "momBakingCount",
                "label" : "momBakingCount",
                "code" : "MomBakingCount"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "检验编码",
                "id" : "a7975dd4-eaca-4d0a-adc5-07e69eaa3e43",
                "type" : {
                  "$type" : "StringType",
                  "length" : 100,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomInspectionCode",
                "originalId" : "a7975dd4-eaca-4d0a-adc5-07e69eaa3e43",
                "bindingField" : "momInspectionCode",
                "bindingPath" : "momInspectionCode",
                "label" : "momInspectionCode",
                "code" : "MomInspectionCode"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "name" : "DGMOMGLHQYHBJLK",
              "displayName" : "烘焙记录卡"
            },
            "label" : "dgmomglhqyhbjlks",
            "code" : "DGMOMGLHQYHBJLK"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYHBJLK_frm",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "DGMOMGLHQYHBJLK_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLHQYHBJLK_state_machine",
          "name" : "烘焙记录卡_frm",
          "uri" : "ec2b0063-c321-4ad5-996c-d22f2979b2be",
          "code" : "DGMOMGLHQYHBJLK_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "烘焙记录卡",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLHQYHBJLK_state_machine",
          "serviceRefs" : [ ],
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
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "code" : "Search1",
            "name" : "查询数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : ""
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            }, {
              "name" : "pageSize",
              "shownName" : "分页大小",
              "value" : ""
            }, {
              "name" : "pageIndex",
              "shownName" : "当前页码",
              "value" : ""
            } ],
            "handlerName" : "Search",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "code" : "RemoveRows1",
            "name" : "删除多行数据",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}"
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "77556491-41c0-4356-8ccf-25e39817060e",
            "code" : "Add1",
            "name" : "在新页签中新增数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndAdd1\"}"
            } ],
            "handlerName" : "Add",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "code" : "View1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            } ],
            "handlerName" : "View",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "code" : "Edit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            } ],
            "handlerName" : "Remove",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "code" : "Filter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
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
          "name" : "烘焙记录卡",
          "fields" : [ {
            "type" : "Form",
            "id" : "7b7e053a-4909-46c0-af40-f50b5fab13e8",
            "fieldName" : "momHJGLId_MomHJGLId_MomDryingMachineName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "74273ca4-e472-4bba-a936-00f1e44851e5",
            "fieldName" : "momEmployeeId_MomEmployeeId_Name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "操作人"
            }
          }, {
            "type" : "Form",
            "id" : "b733fefb-83df-4323-a86e-3c87ccc45fb9",
            "fieldName" : "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7",
            "fieldName" : "momInventoryId_MomInventoryId_MomStartBakingTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "d9d3c7fe-746d-4d24-b8ca-657db4f0e21c",
            "fieldName" : "momInventoryId_MomInventoryId_MomEndBakingTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "110019be-2492-4af1-8d8f-95bebd0185bf",
            "fieldName" : "momInventoryId_MomInventoryId_MomActualMinTemp",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "4c4d2d18-b751-47d1-becc-1c877795b964",
            "fieldName" : "momInventoryId_MomInventoryId_MomActualMaxTemp",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "effaf34b-23c1-4f16-ab83-2f374b68e5a2",
            "fieldName" : "momInventoryId_MomInventoryId_MomReachTempTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "b44c3e8c-6ccc-4dc8-8320-4aa7cdc952ea",
            "fieldName" : "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "278fc16c-8864-45ba-b041-985db0192f0d",
            "fieldName" : "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "e6bdf0dc-8365-458e-80a9-4ba13bf426a9",
            "fieldName" : "momInventoryId_MomInventoryId_MomMaterialId_MomMark",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "e9042099-29cc-48a3-8f81-91405806d156",
            "fieldName" : "momInventoryId_MomInventoryId_MomMaterialId_MomSpecifications",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "1bbd059e-c873-4b79-9861-a939a55752eb",
            "fieldName" : "momInventoryId_MomInventoryId_MomMaterialId_MomUnit",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "a7975dd4-eaca-4d0a-adc5-07e69eaa3e43",
            "fieldName" : "momInspectionCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "6b211d32-16e5-4a61-8a83-b3edd275bc39",
            "fieldName" : "momBakingNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "aa6de294-f7da-4e17-a4f6-6fbe7ddc8003",
            "fieldName" : "momBakingCount",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "5dffa7b5-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "记录操作时间"
            }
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
                  "id" : "6130d077-2fd6-4ef3-acfa-a7a7697acb12",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "6130d077-2fd6-4ef3-acfa-a7a7697acb12",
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
                  "id" : "d6572600-b640-4010-b2af-fd480c65a24c",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "d6572600-b640-4010-b2af-fd480c65a24c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "1a02c1b9-0ab2-4ad8-8be3-50186469859f",
                  "labelCode" : "MomHJGLId.MomHJGLId",
                  "code" : "MomHJGLId",
                  "name" : "烘机管理id",
                  "control" : {
                    "id" : "1a02c1b9-0ab2-4ad8-8be3-50186469859f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "66a71163-c17c-44c6-863a-beea77ef2451",
                  "labelCode" : "MomHJGLId.MomHJGLId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "66a71163-c17c-44c6-863a-beea77ef2451",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ecd3fc11-21b1-4cb1-8758-003fc9188e22",
                  "labelCode" : "MomHJGLId.MomHJGLId_MomDryingMachineNumber",
                  "code" : "MomDryingMachineNumber",
                  "name" : "烘机编号",
                  "control" : {
                    "id" : "ecd3fc11-21b1-4cb1-8758-003fc9188e22",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7b7e053a-4909-46c0-af40-f50b5fab13e8",
                  "labelCode" : "MomHJGLId.MomHJGLId_MomDryingMachineName",
                  "code" : "MomDryingMachineName",
                  "name" : "烘机名称",
                  "control" : {
                    "id" : "7b7e053a-4909-46c0-af40-f50b5fab13e8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f1e948fd-fba6-4d70-90fc-5f2e82256c4a",
                  "labelCode" : "MomHJGLId.MomHJGLId_MomDryingMachineType",
                  "code" : "MomDryingMachineType",
                  "name" : "烘机类型",
                  "control" : {
                    "id" : "f1e948fd-fba6-4d70-90fc-5f2e82256c4a",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "常规",
                      "value" : "0"
                    }, {
                      "name" : "核电",
                      "value" : "1"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "794967ec-b0df-4fab-bd7e-30c0987e1d06",
                  "labelCode" : "MomInventoryId.MomInventoryId",
                  "code" : "MomInventoryId",
                  "name" : "库存明细id",
                  "control" : {
                    "id" : "794967ec-b0df-4fab-bd7e-30c0987e1d06",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3c4ca620-610a-43c1-8bb1-1af37ef9cf02",
                  "labelCode" : "MomInventoryId.MomInventoryId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "3c4ca620-610a-43c1-8bb1-1af37ef9cf02",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "17fcfbe8-b7c7-4137-91d6-6686551545be",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomMaterialId",
                  "code" : "MomMaterialId",
                  "name" : "物料信息id",
                  "control" : {
                    "id" : "17fcfbe8-b7c7-4137-91d6-6686551545be",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "de62522c-64b2-4cd4-8fa0-abb72dbdcbde",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "control" : {
                    "id" : "de62522c-64b2-4cd4-8fa0-abb72dbdcbde",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "7468c0a1-1ad7-4d5b-964c-60ad61218b49",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomPhysicallnventory",
                  "code" : "MomPhysicallnventory",
                  "name" : "实物库存",
                  "control" : {
                    "id" : "7468c0a1-1ad7-4d5b-964c-60ad61218b49",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "5fb6a2d4-18e7-4e48-b413-e263692561a1",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomPeriodValidity",
                  "code" : "MomPeriodValidity",
                  "name" : "有效期",
                  "control" : {
                    "id" : "5fb6a2d4-18e7-4e48-b413-e263692561a1",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomPeriodValidity",
                    "endFieldCode" : "MomPeriodValidity"
                  }
                }, {
                  "id" : "072328bf-f60a-4b64-854a-7334a84eea0f",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomGoodsAllocationId",
                  "code" : "MomGoodsAllocationId",
                  "name" : "货位id",
                  "control" : {
                    "id" : "072328bf-f60a-4b64-854a-7334a84eea0f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "35d9b771-ad36-403f-9ca4-b303861c6f11",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                  "code" : "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
                  "name" : "牌号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "35d9b771-ad36-403f-9ca4-b303861c6f11",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "092e8d97-f531-4453-8037-3fc8669a0753",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)",
                  "name" : "规格",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "092e8d97-f531-4453-8037-3fc8669a0753",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "75e6a53c-feb4-41c1-a00a-f03da3ac60a0",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                  "code" : "MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)",
                  "name" : "物料编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "75e6a53c-feb4-41c1-a00a-f03da3ac60a0",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "4cca22ea-fabb-49d3-9571-55173435627b",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                  "code" : "MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)",
                  "name" : "物料名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "4cca22ea-fabb-49d3-9571-55173435627b",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "e4a653c4-20d6-420a-ae24-e0c4531c564b",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                  "code" : "MomUnit(MomMaterialId)(MomlnOrOutBoundId)",
                  "name" : "单位",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "e4a653c4-20d6-420a-ae24-e0c4531c564b",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "b733fefb-83df-4323-a86e-3c87ccc45fb9",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                  "name" : "货位",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "b733fefb-83df-4323-a86e-3c87ccc45fb9",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "6f2af5fd-76a0-4c14-b4aa-9dffedec5b38",
                  "labelCode" : "MomEmployeeId.MomEmployeeId",
                  "code" : "MomEmployeeId",
                  "name" : "操作人",
                  "control" : {
                    "id" : "6f2af5fd-76a0-4c14-b4aa-9dffedec5b38",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "99f053ad-05d4-43ba-b2f5-9214ef77cc10",
                  "labelCode" : "MomEmployeeId.MomEmployeeId_ID",
                  "code" : "ID",
                  "name" : "ID",
                  "control" : {
                    "id" : "99f053ad-05d4-43ba-b2f5-9214ef77cc10",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "c6284482-126f-4ebb-95bf-cb911114de92",
                  "labelCode" : "MomEmployeeId.MomEmployeeId_Code",
                  "code" : "Code",
                  "name" : "编号",
                  "control" : {
                    "id" : "c6284482-126f-4ebb-95bf-cb911114de92",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "74273ca4-e472-4bba-a936-00f1e44851e5",
                  "labelCode" : "MomEmployeeId.MomEmployeeId_Name",
                  "code" : "Name",
                  "name" : "名称",
                  "control" : {
                    "id" : "74273ca4-e472-4bba-a936-00f1e44851e5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "143899c1-4075-4260-852f-37a40f9ff558",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "143899c1-4075-4260-852f-37a40f9ff558",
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
                  "id" : "d9d3c7fe-746d-4d24-b8ca-657db4f0e21c",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomEndBakingTime",
                  "code" : "MomEndBakingTime",
                  "name" : "完成烘焙时间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d9d3c7fe-746d-4d24-b8ca-657db4f0e21c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomEndBakingTime",
                    "endFieldCode" : "MomEndBakingTime"
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomStartBakingTime",
                  "code" : "MomStartBakingTime",
                  "name" : "开始烘焙时间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomStartBakingTime",
                    "endFieldCode" : "MomStartBakingTime"
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "110019be-2492-4af1-8d8f-95bebd0185bf",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomActualMinTemp",
                  "code" : "MomActualMinTemp",
                  "name" : "实际最低温度",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "110019be-2492-4af1-8d8f-95bebd0185bf",
                    "controltype" : "number",
                    "require" : false,
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "4c4d2d18-b751-47d1-becc-1c877795b964",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomActualMaxTemp",
                  "code" : "MomActualMaxTemp",
                  "name" : "实际最高温度",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "4c4d2d18-b751-47d1-becc-1c877795b964",
                    "controltype" : "number",
                    "require" : false,
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "effaf34b-23c1-4f16-ab83-2f374b68e5a2",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomReachTempTime",
                  "code" : "MomReachTempTime",
                  "name" : "达到温度时间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "effaf34b-23c1-4f16-ab83-2f374b68e5a2",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomReachTempTime",
                    "endFieldCode" : "MomReachTempTime"
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "7b7e053a-4909-46c0-af40-f50b5fab13e8",
                  "labelCode" : "MomHJGLId.MomHJGLId_MomDryingMachineName",
                  "code" : "MomDryingMachineName",
                  "name" : "烘机名称",
                  "control" : {
                    "id" : "7b7e053a-4909-46c0-af40-f50b5fab13e8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "35d9b771-ad36-403f-9ca4-b303861c6f11",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                  "code" : "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
                  "name" : "牌号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "35d9b771-ad36-403f-9ca4-b303861c6f11",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "de62522c-64b2-4cd4-8fa0-abb72dbdcbde",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "control" : {
                    "id" : "de62522c-64b2-4cd4-8fa0-abb72dbdcbde",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "d9d3c7fe-746d-4d24-b8ca-657db4f0e21c",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomEndBakingTime",
                  "code" : "MomEndBakingTime",
                  "name" : "完成烘焙时间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d9d3c7fe-746d-4d24-b8ca-657db4f0e21c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomInventoryId.MomInventoryId_MomEndBakingTime",
                    "endFieldCode" : "MomInventoryId.MomInventoryId_MomEndBakingTime"
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                } ],
                "formId" : "DGMOMGLHQYHBJLK",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'烘焙记录卡'}}</h4>"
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
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canView']",
                    "text" : "查看",
                    "visible" : true,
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
                    "visible" : true,
                    "click" : "Remove1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  } ],
                  "visible" : false,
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
              "dataSource" : "dgmomglhqyhbjlks",
              "fields" : [ {
                "id" : "momHJGLId_MomHJGLId_MomDryingMachineName_7b7e053a_rs10",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘机名称",
                "captionTemplate" : null,
                "dataField" : "momHJGLId.momHJGLId_MomDryingMachineName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHJGLId_MomHJGLId_MomDryingMachineName",
                  "field" : "7b7e053a-4909-46c0-af40-f50b5fab13e8",
                  "fullPath" : "MomHJGLId.MomHJGLId_MomDryingMachineName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "id" : "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialCode_b44c3e8c_l75t",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialCode",
                  "field" : "b44c3e8c-6ccc-4dc8-8320-4aa7cdc952ea",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomMaterialId_MomMaterialCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryId.momInventoryId_MomMaterialId_MomMaterialCode",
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
                "id" : "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialName_278fc16c_tbtp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomMaterialId_MomMaterialName",
                  "field" : "278fc16c-8864-45ba-b041-985db0192f0d",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomMaterialId_MomMaterialName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryId.momInventoryId_MomMaterialId_MomMaterialName",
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
                "id" : "momInventoryId_MomInventoryId_MomMaterialId_MomMark_e6bdf0dc_zic1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomMaterialId_MomMark",
                  "field" : "e6bdf0dc-8365-458e-80a9-4ba13bf426a9",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomMaterialId_MomMark"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryId.momInventoryId_MomMaterialId_MomMark",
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
                "id" : "momInventoryId_MomInventoryId_MomMaterialId_MomSpecifications_e9042099_cwzt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomMaterialId_MomSpecifications",
                  "field" : "e9042099-29cc-48a3-8f81-91405806d156",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomMaterialId_MomSpecifications"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryId.momInventoryId_MomMaterialId_MomSpecifications",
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
                "id" : "momInspectionCode_a7975dd4_yxox",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInspectionCode",
                  "field" : "a7975dd4-eaca-4d0a-adc5-07e69eaa3e43",
                  "fullPath" : "MomInspectionCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInspectionCode",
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
                "id" : "momInventoryId_MomInventoryId_MomMaterialId_MomUnit_1bbd059e_u7n6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomMaterialId_MomUnit",
                  "field" : "1bbd059e-c873-4b79-9861-a939a55752eb",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomMaterialId_MomUnit"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryId.momInventoryId_MomMaterialId_MomUnit",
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
                "id" : "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_b733fefb_hpzm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "b733fefb-83df-4323-a86e-3c87ccc45fb9",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomGoodsAllocation_MomGoodsAllocation"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momInventoryId.momInventoryId_MomGoodsAllocation_MomGoodsAllocation",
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
                "id" : "momInventoryId_MomInventoryId_MomStartBakingTime_2c4e4aeb_94yj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "开始烘焙时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomStartBakingTime",
                  "field" : "2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomStartBakingTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 250
                },
                "readonly" : false,
                "dataField" : "momInventoryId.momInventoryId_MomStartBakingTime",
                "dataType" : "datetime",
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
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
                "localizationType" : "DateTime"
              }, {
                "id" : "momInventoryId_MomInventoryId_MomEndBakingTime_d9d3c7fe_gq17",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "完成烘焙时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomEndBakingTime",
                  "field" : "d9d3c7fe-746d-4d24-b8ca-657db4f0e21c",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomEndBakingTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 250
                },
                "readonly" : false,
                "dataField" : "momInventoryId.momInventoryId_MomEndBakingTime",
                "dataType" : "datetime",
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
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
                "localizationType" : "DateTime"
              }, {
                "id" : "momBakingNumber_6b211d32_ko3s",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingNumber",
                  "field" : "6b211d32-16e5-4a61-8a83-b3edd275bc39",
                  "fullPath" : "MomBakingNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBakingNumber",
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
                "id" : "momBakingCount_aa6de294_te3j",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙次数",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingCount",
                  "field" : "aa6de294-f7da-4e17-a4f6-6fbe7ddc8003",
                  "fullPath" : "MomBakingCount"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momBakingCount",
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
                "id" : "momInventoryId_MomInventoryId_MomActualMinTemp_110019be_4741",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实际最低温度",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomActualMinTemp",
                  "field" : "110019be-2492-4af1-8d8f-95bebd0185bf",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomActualMinTemp"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momInventoryId.momInventoryId_MomActualMinTemp",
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
                "id" : "momInventoryId_MomInventoryId_MomActualMaxTemp_4c4d2d18_c116",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实际最高温度",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomActualMaxTemp",
                  "field" : "4c4d2d18-b751-47d1-becc-1c877795b964",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomActualMaxTemp"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momInventoryId.momInventoryId_MomActualMaxTemp",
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
                "id" : "momInventoryId_MomInventoryId_MomReachTempTime_effaf34b_p3do",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "达到温度时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomReachTempTime",
                  "field" : "effaf34b-23c1-4f16-ab83-2f374b68e5a2",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomReachTempTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 250
                },
                "readonly" : false,
                "dataField" : "momInventoryId.momInventoryId_MomReachTempTime",
                "dataType" : "datetime",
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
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
                "localizationType" : "DateTime"
              }, {
                "id" : "momEmployeeId_MomEmployeeId_Name_74273ca4_bhxa",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "操作人",
                "captionTemplate" : null,
                "dataField" : "momEmployeeId.momEmployeeId_Name",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeId_MomEmployeeId_Name",
                  "field" : "74273ca4-e472-4bba-a936-00f1e44851e5",
                  "fullPath" : "MomEmployeeId.MomEmployeeId_Name"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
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
                "id" : "momCreateEdit_CreatedOn_5dffa7b5_2kma",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "记录操作时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "5dffa7b5-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "MomCreateEdit.CreatedOn"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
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
                "localizationType" : "DateTime"
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : false,
              "selectable" : null,
              "showCheckbox" : false,
              "showAllCheckbox" : false,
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
              "commandColumnWidth" : 150,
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
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyhjgl-front",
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
        "metadataId" : "39dc3af9-1a6e-4757-a696-511a3a6d2239",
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
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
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
                "id" : "77556491-41c0-4356-8ccf-25e39817060e",
                "label" : "Add1",
                "name" : "在新页签中新增数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "url",
                  "shownName" : "功能菜单标识",
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndAdd1\"}"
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
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
                }, {
                  "name" : "idToEdit",
                  "shownName" : "待编辑数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}",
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
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
                }, {
                  "name" : "idToView",
                  "shownName" : "待查看数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}"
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
                  "value" : "{DATA~/#{data-grid-component}/id}"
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
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}