{
  "Header" : {
    "Code" : "DGMOMGLHQYHBJLKGZY",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
    "CertId" : null,
    "Name" : "烘焙记录卡郭老板用",
    "FileName" : "DGMOMGLHQYHBJLKGZY.frm",
    "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a",
    "Language" : null,
    "Extendable" : false,
    "ID" : "cca4c0dd-4139-49ab-859e-2004ca939e96",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "a60f3c22-a4aa-444a-acc6-dc9f495ab1ff",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
      "Code" : "DGMOMGLHQYHBJLKGZY.frm",
      "Name" : "DGMOMGLHQYHBJLKGZY.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "cca4c0dd-4139-49ab-859e-2004ca939e96",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYHBJLKGZY",
        "code" : "DGMOMGLHQYHBJLKGZY",
        "name" : "烘焙记录卡郭老板用",
        "caption" : "烘焙记录卡郭老板用",
        "type" : "Module",
        "creator" : "song",
        "creationDate" : "2024-05-10T07:03:18.773Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "ba6643b1-80a0-48e0-9302-e03b961173df",
          "eapiCode" : "DGMOMGLHQYHBJLKGZY_frm",
          "eapiName" : "烘焙记录卡郭老板用_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "name" : "烘焙记录卡郭老板用_frm",
          "id" : "e2b80a4c-0047-467b-8986-9019f26809ec",
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "烘焙记录卡",
            "id" : "9afbc35b-236f-4ed9-a2b9-3a8b5153c737",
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
                "id" : "dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1",
                "code" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id"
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
                "id" : "66949638-c605-4f6c-b3e4-5ac3d699b864",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "66949638-c605-4f6c-b3e4-5ac3d699b864",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "烘机管理id",
                "id" : "d9ce66ac-a677-4b2c-90a1-5ad5c5a2ca86",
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
                    "name" : "烘机管理id",
                    "id" : "1a02c1b9-0ab2-4ad8-8be3-50186469859f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHJGLId.MomHJGLId",
                    "label" : "momHJGLId",
                    "originalId" : "1a02c1b9-0ab2-4ad8-8be3-50186469859f",
                    "code" : "MomHJGLId",
                    "bindingPath" : "momHJGLId.momHJGLId",
                    "bindingField" : "momHJGLId"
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
                    "id" : "eb4788b8-b3bf-4175-b8ce-bad316e610a0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHJGLId.MomHJGLId_ID",
                    "label" : "momHJGLId_ID",
                    "originalId" : "eb4788b8-b3bf-4175-b8ce-bad316e610a0",
                    "code" : "ID",
                    "bindingPath" : "momHJGLId.momHJGLId_ID",
                    "bindingField" : "momHJGLId_MomHJGLId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "烘机编号",
                    "id" : "3ef0ba06-8600-4b8c-a711-7ddf2372aff9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHJGLId.MomHJGLId_MomDryingMachineNumber",
                    "label" : "momHJGLId_MomDryingMachineNumber",
                    "originalId" : "3ef0ba06-8600-4b8c-a711-7ddf2372aff9",
                    "code" : "MomDryingMachineNumber",
                    "bindingPath" : "momHJGLId.momHJGLId_MomDryingMachineNumber",
                    "bindingField" : "momHJGLId_MomHJGLId_MomDryingMachineNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "烘机名称",
                    "id" : "2541255c-2045-4d2b-a3ad-86002d58d233",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomHJGLId.MomHJGLId_MomDryingMachineName",
                    "label" : "momHJGLId_MomDryingMachineName",
                    "originalId" : "2541255c-2045-4d2b-a3ad-86002d58d233",
                    "code" : "MomDryingMachineName",
                    "bindingPath" : "momHJGLId.momHJGLId_MomDryingMachineName",
                    "bindingField" : "momHJGLId_MomHJGLId_MomDryingMachineName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "烘机类型",
                    "id" : "b81adc8b-bb4c-4d27-a46d-41231c80ad7f",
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
                    "label" : "momHJGLId_MomDryingMachineType",
                    "originalId" : "b81adc8b-bb4c-4d27-a46d-41231c80ad7f",
                    "code" : "MomDryingMachineType",
                    "bindingPath" : "momHJGLId.momHJGLId_MomDryingMachineType",
                    "bindingField" : "momHJGLId_MomHJGLId_MomDryingMachineType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "烘机状态（0：空闲中 1：烘焙中 2：保温中 3：维修中 4：暂停中 5:装炉中）",
                    "id" : "df2dc14c-7d15-4d24-88ef-17de991c86b8",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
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
                    "originalId" : "df2dc14c-7d15-4d24-88ef-17de991c86b8",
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
                "label" : "momHJGLId",
                "originalId" : "d9ce66ac-a677-4b2c-90a1-5ad5c5a2ca86",
                "code" : "MomHJGLId",
                "bindingPath" : "momHJGLId",
                "bindingField" : "momHJGLId"
              }, {
                "$type" : "ComplexField",
                "name" : "库存明细id",
                "id" : "74b2cfe6-90b5-415d-8a95-9068cdffd5a3",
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
                    "name" : "库存明细id",
                    "id" : "794967ec-b0df-4fab-bd7e-30c0987e1d06",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId",
                    "label" : "momInventoryId",
                    "originalId" : "794967ec-b0df-4fab-bd7e-30c0987e1d06",
                    "code" : "MomInventoryId",
                    "bindingPath" : "momInventoryId.momInventoryId",
                    "bindingField" : "momInventoryId"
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
                    "id" : "22f10d7e-7e3f-4e60-9720-59bd12fd7cdf",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_ID",
                    "label" : "momInventoryId_ID",
                    "originalId" : "22f10d7e-7e3f-4e60-9720-59bd12fd7cdf",
                    "code" : "ID",
                    "bindingPath" : "momInventoryId.momInventoryId_ID",
                    "bindingField" : "momInventoryId_MomInventoryId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "实物库存",
                    "id" : "98d18c53-03ad-4fc4-b4f4-489a77ad6caf",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomPhysicallnventory",
                    "label" : "momInventoryId_MomPhysicallnventory",
                    "originalId" : "98d18c53-03ad-4fc4-b4f4-489a77ad6caf",
                    "code" : "MomPhysicallnventory",
                    "bindingPath" : "momInventoryId.momInventoryId_MomPhysicallnventory",
                    "bindingField" : "momInventoryId_MomInventoryId_MomPhysicallnventory"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "物料信息id",
                    "id" : "44c39542-0d0b-4acb-a0c2-d4bf59d8a639",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId",
                    "label" : "momInventoryId_MomMaterialId",
                    "originalId" : "44c39542-0d0b-4acb-a0c2-d4bf59d8a639",
                    "code" : "MomMaterialId",
                    "bindingPath" : "momInventoryId.momInventoryId_MomMaterialId",
                    "bindingField" : "momInventoryId_MomInventoryId_MomMaterialId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "货位id",
                    "id" : "94bc3cf6-b6f9-45da-b207-1418965ba4f8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomGoodsAllocationId",
                    "label" : "momInventoryId_MomGoodsAllocationId",
                    "originalId" : "94bc3cf6-b6f9-45da-b207-1418965ba4f8",
                    "code" : "MomGoodsAllocationId",
                    "bindingPath" : "momInventoryId.momInventoryId_MomGoodsAllocationId",
                    "bindingField" : "momInventoryId_MomInventoryId_MomGoodsAllocationId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "检验编码",
                    "id" : "329bbddf-03cc-4128-94a5-e9dcca29857f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomInspectionCode",
                    "label" : "momInventoryId_MomInspectionCode",
                    "originalId" : "329bbddf-03cc-4128-94a5-e9dcca29857f",
                    "code" : "MomInspectionCode",
                    "bindingPath" : "momInventoryId.momInventoryId_MomInspectionCode",
                    "bindingField" : "momInventoryId_MomInventoryId_MomInspectionCode"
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
                    "name" : "有效期",
                    "id" : "b994176d-d077-436d-a0e6-6c3d614fe70a",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomPeriodValidity",
                    "label" : "momInventoryId_MomPeriodValidity",
                    "originalId" : "b994176d-d077-436d-a0e6-6c3d614fe70a",
                    "code" : "MomPeriodValidity",
                    "bindingPath" : "momInventoryId.momInventoryId_MomPeriodValidity",
                    "bindingField" : "momInventoryId_MomInventoryId_MomPeriodValidity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "物料编码",
                    "id" : "ccbf7673-55b5-424a-9c93-4f7d77f1d9ad",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "label" : "momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "originalId" : "ccbf7673-55b5-424a-9c93-4f7d77f1d9ad",
                    "code" : "MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)",
                    "bindingPath" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "bindingField" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "物料名称",
                    "id" : "148686ce-a71a-429a-a6f4-75c590cdc841",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "label" : "momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "originalId" : "148686ce-a71a-429a-a6f4-75c590cdc841",
                    "code" : "MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)",
                    "bindingPath" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "bindingField" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "牌号",
                    "id" : "fa2ae8b1-58e1-4e59-9eda-9b6414c04de9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "label" : "momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "originalId" : "fa2ae8b1-58e1-4e59-9eda-9b6414c04de9",
                    "code" : "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
                    "bindingPath" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "bindingField" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark"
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
                    "id" : "60ed8635-f1bf-4e93-9bc9-0597b88023f4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "label" : "momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "originalId" : "60ed8635-f1bf-4e93-9bc9-0597b88023f4",
                    "code" : "MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)",
                    "bindingPath" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "bindingField" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "单位",
                    "id" : "4a5f1b93-6772-4306-ac7e-383152643e1e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "label" : "momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "originalId" : "4a5f1b93-6772-4306-ac7e-383152643e1e",
                    "code" : "MomUnit(MomMaterialId)(MomlnOrOutBoundId)",
                    "bindingPath" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "bindingField" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "货位",
                    "id" : "a951d5ff-6079-4e57-9504-17ee2fd32fd7",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
                    "label" : "momInventoryId_MomGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "a951d5ff-6079-4e57-9504-17ee2fd32fd7",
                    "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                    "bindingPath" : "momInventoryId.momInventoryId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation"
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
                    "name" : "开始烘焙时间",
                    "id" : "18e44939-d69e-4449-a5d1-9e7d057e8893",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomStartBakingTime",
                    "label" : "momInventoryId_MomStartBakingTime",
                    "originalId" : "18e44939-d69e-4449-a5d1-9e7d057e8893",
                    "code" : "MomStartBakingTime",
                    "bindingPath" : "momInventoryId.momInventoryId_MomStartBakingTime",
                    "bindingField" : "momInventoryId_MomInventoryId_MomStartBakingTime"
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
                    "name" : "完成烘焙时间",
                    "id" : "3bb82c5f-e9aa-4af2-9a25-3e092064f8a9",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomEndBakingTime",
                    "label" : "momInventoryId_MomEndBakingTime",
                    "originalId" : "3bb82c5f-e9aa-4af2-9a25-3e092064f8a9",
                    "code" : "MomEndBakingTime",
                    "bindingPath" : "momInventoryId.momInventoryId_MomEndBakingTime",
                    "bindingField" : "momInventoryId_MomInventoryId_MomEndBakingTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "实际最低温度",
                    "id" : "02389d4e-4915-4460-89e2-92b2c44064fc",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomActualMinTemp",
                    "label" : "momInventoryId_MomActualMinTemp",
                    "originalId" : "02389d4e-4915-4460-89e2-92b2c44064fc",
                    "code" : "MomActualMinTemp",
                    "bindingPath" : "momInventoryId.momInventoryId_MomActualMinTemp",
                    "bindingField" : "momInventoryId_MomInventoryId_MomActualMinTemp"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "实际最高温度",
                    "id" : "0bd4ba71-9403-4225-8e63-38f4b8b3ba3d",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomActualMaxTemp",
                    "label" : "momInventoryId_MomActualMaxTemp",
                    "originalId" : "0bd4ba71-9403-4225-8e63-38f4b8b3ba3d",
                    "code" : "MomActualMaxTemp",
                    "bindingPath" : "momInventoryId.momInventoryId_MomActualMaxTemp",
                    "bindingField" : "momInventoryId_MomInventoryId_MomActualMaxTemp"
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
                    "name" : "达到温度时间",
                    "id" : "5be90a23-8796-461c-a0e6-95598f1d8229",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomReachTempTime",
                    "label" : "momInventoryId_MomReachTempTime",
                    "originalId" : "5be90a23-8796-461c-a0e6-95598f1d8229",
                    "code" : "MomReachTempTime",
                    "bindingPath" : "momInventoryId.momInventoryId_MomReachTempTime",
                    "bindingField" : "momInventoryId_MomInventoryId_MomReachTempTime"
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
                    "id" : "293dac20-bd18-4cea-b686-3d915c6f2195",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomMaterialCode",
                    "originalId" : "293dac20-bd18-4cea-b686-3d915c6f2195",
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
                    "id" : "56d5bea9-e310-4bcc-98d1-1c249b9ce9cb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomMaterialName",
                    "originalId" : "56d5bea9-e310-4bcc-98d1-1c249b9ce9cb",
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
                    "id" : "d1f252e3-5425-4805-8acb-92a1ef7aad90",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomSpecifications",
                    "originalId" : "d1f252e3-5425-4805-8acb-92a1ef7aad90",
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
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "牌号",
                    "id" : "cd2a3905-8b19-4ce4-9988-049a292ce06c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomMark",
                    "originalId" : "cd2a3905-8b19-4ce4-9988-049a292ce06c",
                    "bindingPath" : "momInventoryId.momInventoryId_MomMaterialId_MomMark",
                    "bindingField" : "momInventoryId_MomInventoryId_MomMaterialId_MomMark",
                    "code" : "MomMark(MomMaterialId)",
                    "label" : "momInventoryId_MomMaterialId_MomMark"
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
                    "id" : "00b585b1-4292-4ef4-b507-e815f657c2dd",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomPeriodValidity",
                    "originalId" : "00b585b1-4292-4ef4-b507-e815f657c2dd",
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
                    "id" : "d41258bf-cae0-40f5-99de-00a72fa85e06",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomMaterialId_MomUnit",
                    "originalId" : "d41258bf-cae0-40f5-99de-00a72fa85e06",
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
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "烘焙次数",
                    "id" : "bb205e53-6d4d-4cea-9290-40c6e76d06d0",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomInventoryId.MomInventoryId_MomBakingCount",
                    "originalId" : "bb205e53-6d4d-4cea-9290-40c6e76d06d0",
                    "bindingPath" : "momInventoryId.momInventoryId_MomBakingCount",
                    "bindingField" : "momInventoryId_MomInventoryId_MomBakingCount",
                    "code" : "MomBakingCount",
                    "label" : "momInventoryId_MomBakingCount"
                  } ],
                  "primary" : "momInventoryId",
                  "entities" : [ ],
                  "name" : "DGMOMGLLJJCKGLKCMX7949",
                  "displayName" : "库存明细"
                },
                "path" : "MomInventoryId",
                "label" : "momInventoryId",
                "originalId" : "74b2cfe6-90b5-415d-8a95-9068cdffd5a3",
                "code" : "MomInventoryId",
                "bindingPath" : "momInventoryId",
                "bindingField" : "momInventoryId"
              }, {
                "$type" : "ComplexField",
                "name" : "操作人",
                "id" : "dea3129a-ebc4-4cc1-ab0b-4b2e7d82a947",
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
                    "name" : "操作人",
                    "id" : "6f2af5fd-76a0-4c14-b4aa-9dffedec5b38",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId",
                    "label" : "momEmployeeId",
                    "originalId" : "6f2af5fd-76a0-4c14-b4aa-9dffedec5b38",
                    "code" : "MomEmployeeId",
                    "bindingPath" : "momEmployeeId.momEmployeeId",
                    "bindingField" : "momEmployeeId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "ID",
                    "id" : "1e847470-5d44-45f2-ae11-6b182a7ac77b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_ID",
                    "label" : "momEmployeeId_ID",
                    "originalId" : "1e847470-5d44-45f2-ae11-6b182a7ac77b",
                    "code" : "ID",
                    "bindingPath" : "momEmployeeId.momEmployeeId_ID",
                    "bindingField" : "momEmployeeId_MomEmployeeId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "编号",
                    "id" : "9ee3d91d-0a00-417b-8c5d-417e541d4df8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_Code",
                    "label" : "momEmployeeId_Code",
                    "originalId" : "9ee3d91d-0a00-417b-8c5d-417e541d4df8",
                    "code" : "Code",
                    "bindingPath" : "momEmployeeId.momEmployeeId_Code",
                    "bindingField" : "momEmployeeId_MomEmployeeId_Code"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "名称",
                    "id" : "5b829ce0-5a03-401c-af68-2d7e88e5ffae",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomEmployeeId.MomEmployeeId_Name",
                    "label" : "momEmployeeId_Name",
                    "originalId" : "5b829ce0-5a03-401c-af68-2d7e88e5ffae",
                    "code" : "Name",
                    "bindingPath" : "momEmployeeId.momEmployeeId_Name",
                    "bindingField" : "momEmployeeId_MomEmployeeId_Name"
                  } ],
                  "primary" : "momEmployeeId",
                  "entities" : [ ],
                  "name" : "GspUser6f2a",
                  "displayName" : "用户"
                },
                "path" : "MomEmployeeId",
                "label" : "momEmployeeId",
                "originalId" : "dea3129a-ebc4-4cc1-ab0b-4b2e7d82a947",
                "code" : "MomEmployeeId",
                "bindingPath" : "momEmployeeId",
                "bindingField" : "momEmployeeId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "数据新增和更新的人和时间",
                "id" : "9b7d73e4-9e82-4c96-928e-354ee82b518e",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "9b7d73e4-9e82-4c96-928e-354ee82b518e",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit"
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
                "id" : "05b9b511-267b-4b06-a1cf-5a95b151f521",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "05b9b511-267b-4b06-a1cf-5a95b151f521",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "移库任务主表Id",
                "id" : "c2128649-56da-4a11-a03e-23bb3740bd45",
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
                    "name" : "移库任务主表Id",
                    "id" : "6b44afb3-4f0d-4c95-aee6-bf2f913a8348",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId",
                    "label" : "momMigrationTaskId",
                    "originalId" : "6b44afb3-4f0d-4c95-aee6-bf2f913a8348",
                    "code" : "MomMigrationTaskId",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId",
                    "bindingField" : "momMigrationTaskId"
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
                    "id" : "acfe5874-6d43-4456-a4ba-0940fcff4f78",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_ID",
                    "label" : "momMigrationTaskId_ID",
                    "originalId" : "acfe5874-6d43-4456-a4ba-0940fcff4f78",
                    "code" : "ID",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_ID",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "执行状态 (0: 未开始 1：执行中 2：已完成）",
                    "id" : "16c90bce-0fb9-4a68-a82c-47765317e286",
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
                    "label" : "momMigrationTaskId_MomExecutionStatus",
                    "originalId" : "16c90bce-0fb9-4a68-a82c-47765317e286",
                    "code" : "MomExecutionStatus",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomExecutionStatus",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus"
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
                    "name" : "移库时间",
                    "id" : "e91e6d10-4d3f-402c-bbaa-fd619d2397dc",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomTansferTime",
                    "label" : "momMigrationTaskId_MomTansferTime",
                    "originalId" : "e91e6d10-4d3f-402c-bbaa-fd619d2397dc",
                    "code" : "MomTansferTime",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomTansferTime",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomTansferTime"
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
                    "name" : "任务时间",
                    "id" : "7a8b77d3-0204-44d1-9b11-95995559bbd3",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomTaskTime",
                    "label" : "momMigrationTaskId_MomTaskTime",
                    "originalId" : "7a8b77d3-0204-44d1-9b11-95995559bbd3",
                    "code" : "MomTaskTime",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomTaskTime",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomTaskTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "申请人",
                    "id" : "6515b128-2285-4fbc-9d58-6d8ad4663fff",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomEmployeeld",
                    "label" : "momMigrationTaskId_MomEmployeeld",
                    "originalId" : "6515b128-2285-4fbc-9d58-6d8ad4663fff",
                    "code" : "MomEmployeeld",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomEmployeeld",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomEmployeeld"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "生成方式 (0: 手动生成 1：自动生成）",
                    "id" : "72163443-67c6-45ed-b3d6-493b7ac1f238",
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
                    "label" : "momMigrationTaskId_MomGenerationMethod",
                    "originalId" : "72163443-67c6-45ed-b3d6-493b7ac1f238",
                    "code" : "MomGenerationMethod",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomGenerationMethod",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "任务编号",
                    "id" : "bcc0ecb1-3955-4b52-bd91-dcf962840307",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomTaskNumber",
                    "label" : "momMigrationTaskId_MomTaskNumber",
                    "originalId" : "bcc0ecb1-3955-4b52-bd91-dcf962840307",
                    "code" : "MomTaskNumber",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomTaskNumber",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomTaskNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "作业仓库",
                    "id" : "075d9be0-3608-4b77-9901-45cc65ba5db5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomWarehouseId",
                    "label" : "momMigrationTaskId_MomWarehouseId",
                    "originalId" : "075d9be0-3608-4b77-9901-45cc65ba5db5",
                    "code" : "MomWarehouseId",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomWarehouseId",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "烘焙时间",
                    "id" : "54a57387-fa0b-4d32-b68e-25190ef80122",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingTime",
                    "label" : "momMigrationTaskId_MomBakingTime",
                    "originalId" : "54a57387-fa0b-4d32-b68e-25190ef80122",
                    "code" : "MomBakingTime",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomBakingTime",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomBakingTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "烘焙温度",
                    "id" : "46dcfe96-8886-4b20-b7f1-cb80ae648bbc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingTemperature",
                    "label" : "momMigrationTaskId_MomBakingTemperature",
                    "originalId" : "46dcfe96-8886-4b20-b7f1-cb80ae648bbc",
                    "code" : "MomBakingTemperature",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomBakingTemperature",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "总烘焙量",
                    "id" : "cf9a3475-73ff-445f-81c1-e711a04507ba",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomSumBakingVolume",
                    "label" : "momMigrationTaskId_MomSumBakingVolume",
                    "originalId" : "cf9a3475-73ff-445f-81c1-e711a04507ba",
                    "code" : "MomSumBakingVolume",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomSumBakingVolume",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "待烘焙量",
                    "id" : "8051bc83-b343-4461-ab9d-f01f8af8c5b3",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomWaitBakingVolume",
                    "label" : "momMigrationTaskId_MomWaitBakingVolume",
                    "originalId" : "8051bc83-b343-4461-ab9d-f01f8af8c5b3",
                    "code" : "MomWaitBakingVolume",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomWaitBakingVolume",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "烘焙明细",
                    "id" : "8f8d5859-64ce-49c5-952e-db3e75cd4f27",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 500,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingDetails",
                    "label" : "momMigrationTaskId_MomBakingDetails",
                    "originalId" : "8f8d5859-64ce-49c5-952e-db3e75cd4f27",
                    "code" : "MomBakingDetails",
                    "bindingPath" : "momMigrationTaskId.momMigrationTaskId_MomBakingDetails",
                    "bindingField" : "momMigrationTaskId_MomMigrationTaskId_MomBakingDetails"
                  } ],
                  "primary" : "momMigrationTaskId",
                  "entities" : [ ],
                  "name" : "DGMOMGLYKRW6b44",
                  "displayName" : "移库任务"
                },
                "path" : "MomMigrationTaskId",
                "label" : "momMigrationTaskId",
                "originalId" : "c2128649-56da-4a11-a03e-23bb3740bd45",
                "code" : "MomMigrationTaskId",
                "bindingPath" : "momMigrationTaskId",
                "bindingField" : "momMigrationTaskId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "name" : "烘焙状态（郭老板，烘焙执行app用）",
                "id" : "a66717e1-e51e-49ee-8df7-17907d4b4a0d",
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
                "label" : "momBakingStatus",
                "originalId" : "a66717e1-e51e-49ee-8df7-17907d4b4a0d",
                "code" : "MomBakingStatus",
                "bindingPath" : "momBakingStatus",
                "bindingField" : "momBakingStatus"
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
                "name" : "烘焙开始时间（郭老板，烘焙执行app用）",
                "id" : "f665732b-f667-4b5f-b8c0-b61cfef1852d",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomBakingStartTime",
                "label" : "momBakingStartTime",
                "originalId" : "f665732b-f667-4b5f-b8c0-b61cfef1852d",
                "code" : "MomBakingStartTime",
                "bindingPath" : "momBakingStartTime",
                "bindingField" : "momBakingStartTime"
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
                "name" : "烘焙结束时间（郭老板，烘焙执行app用）",
                "id" : "a17aa565-471b-44ee-9459-f2ba11e9b176",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomBakingEndTime",
                "label" : "momBakingEndTime",
                "originalId" : "a17aa565-471b-44ee-9459-f2ba11e9b176",
                "code" : "MomBakingEndTime",
                "bindingPath" : "momBakingEndTime",
                "bindingField" : "momBakingEndTime"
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
                "name" : "保温开始时间（郭老板，烘焙执行app用）",
                "id" : "5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomBWStartTime",
                "label" : "momBWStartTime",
                "originalId" : "5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd",
                "code" : "MomBWStartTime",
                "bindingPath" : "momBWStartTime",
                "bindingField" : "momBWStartTime"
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
                "name" : "最大保温时间（郭老板，烘焙执行app用）",
                "id" : "7977ac46-df02-480d-92f1-2d7f0421b996",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomMaxBWTime",
                "label" : "momMaxBWTime",
                "originalId" : "7977ac46-df02-480d-92f1-2d7f0421b996",
                "code" : "MomMaxBWTime",
                "bindingPath" : "momMaxBWTime",
                "bindingField" : "momMaxBWTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "最大装炉量（郭老板，烘焙执行app用）",
                "id" : "09009124-fbca-4130-b904-fff55fe49476",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomMaxFurnacesNum",
                "label" : "momMaxFurnacesNum",
                "originalId" : "09009124-fbca-4130-b904-fff55fe49476",
                "code" : "MomMaxFurnacesNum",
                "bindingPath" : "momMaxFurnacesNum",
                "bindingField" : "momMaxFurnacesNum"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "实际装炉量（郭老板，烘焙执行app用）",
                "id" : "39c43cd9-d9fc-4f00-9282-4b6a28a9868e",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomActualFurnacesNum",
                "label" : "momActualFurnacesNum",
                "originalId" : "39c43cd9-d9fc-4f00-9282-4b6a28a9868e",
                "code" : "MomActualFurnacesNum",
                "bindingPath" : "momActualFurnacesNum",
                "bindingField" : "momActualFurnacesNum"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "数据区分（列表过滤用-----正常烘焙）",
                "id" : "ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomType",
                "label" : "momType",
                "originalId" : "ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7",
                "code" : "MomType",
                "bindingPath" : "momType",
                "bindingField" : "momType"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "烘焙数量",
                "id" : "7466d729-326c-43e5-86d9-bf9a2478164c",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomBakingNumber",
                "originalId" : "7466d729-326c-43e5-86d9-bf9a2478164c",
                "bindingPath" : "momBakingNumber",
                "bindingField" : "momBakingNumber",
                "code" : "MomBakingNumber",
                "label" : "momBakingNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "烘焙次数",
                "id" : "1443f8a9-c102-4e1b-84d0-bbb2281353da",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomBakingCount",
                "originalId" : "1443f8a9-c102-4e1b-84d0-bbb2281353da",
                "bindingPath" : "momBakingCount",
                "bindingField" : "momBakingCount",
                "code" : "MomBakingCount",
                "label" : "momBakingCount"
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
                "id" : "e7b75db7-b3c1-463c-b26e-cd34da94bd65",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "MomInspectionCode",
                "originalId" : "e7b75db7-b3c1-463c-b26e-cd34da94bd65",
                "bindingPath" : "momInspectionCode",
                "bindingField" : "momInspectionCode",
                "code" : "MomInspectionCode",
                "label" : "momInspectionCode"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "name" : "DGMOMGLHQYHBJLK",
              "displayName" : "烘焙记录卡"
            },
            "label" : "dgmomglhqyhbjlks",
            "code" : "DGMOMGLHQYHBJLK"
          } ],
          "code" : "DGMOMGLHQYHBJLKGZY_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYHBJLKGZY_frm",
          "variables" : [ ]
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLHQYHBJLKGZY_state_machine",
          "name" : "烘焙记录卡郭老板用_frm",
          "uri" : "6b4e5908-9add-44ad-935c-f9b31d875225",
          "code" : "DGMOMGLHQYHBJLKGZY_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "烘焙记录卡",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLHQYHBJLKGZY_state_machine",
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
            "id" : "dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1",
            "fieldName" : "id",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "66949638-c605-4f6c-b3e4-5ac3d699b864",
            "fieldName" : "version",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1a02c1b9-0ab2-4ad8-8be3-50186469859f",
            "fieldName" : "momHJGLId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "eb4788b8-b3bf-4175-b8ce-bad316e610a0",
            "fieldName" : "momHJGLId_MomHJGLId_ID",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3ef0ba06-8600-4b8c-a711-7ddf2372aff9",
            "fieldName" : "momHJGLId_MomHJGLId_MomDryingMachineNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "2541255c-2045-4d2b-a3ad-86002d58d233",
            "fieldName" : "momHJGLId_MomHJGLId_MomDryingMachineName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b81adc8b-bb4c-4d27-a46d-41231c80ad7f",
            "fieldName" : "momHJGLId_MomHJGLId_MomDryingMachineType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "794967ec-b0df-4fab-bd7e-30c0987e1d06",
            "fieldName" : "momInventoryId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "22f10d7e-7e3f-4e60-9720-59bd12fd7cdf",
            "fieldName" : "momInventoryId_MomInventoryId_ID",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "98d18c53-03ad-4fc4-b4f4-489a77ad6caf",
            "fieldName" : "momInventoryId_MomInventoryId_MomPhysicallnventory",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "44c39542-0d0b-4acb-a0c2-d4bf59d8a639",
            "fieldName" : "momInventoryId_MomInventoryId_MomMaterialId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "94bc3cf6-b6f9-45da-b207-1418965ba4f8",
            "fieldName" : "momInventoryId_MomInventoryId_MomGoodsAllocationId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "329bbddf-03cc-4128-94a5-e9dcca29857f",
            "fieldName" : "momInventoryId_MomInventoryId_MomInspectionCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b994176d-d077-436d-a0e6-6c3d614fe70a",
            "fieldName" : "momInventoryId_MomInventoryId_MomPeriodValidity",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ccbf7673-55b5-424a-9c93-4f7d77f1d9ad",
            "fieldName" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "148686ce-a71a-429a-a6f4-75c590cdc841",
            "fieldName" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "fa2ae8b1-58e1-4e59-9eda-9b6414c04de9",
            "fieldName" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "60ed8635-f1bf-4e93-9bc9-0597b88023f4",
            "fieldName" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4a5f1b93-6772-4306-ac7e-383152643e1e",
            "fieldName" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a951d5ff-6079-4e57-9504-17ee2fd32fd7",
            "fieldName" : "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "18e44939-d69e-4449-a5d1-9e7d057e8893",
            "fieldName" : "momInventoryId_MomInventoryId_MomStartBakingTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "3bb82c5f-e9aa-4af2-9a25-3e092064f8a9",
            "fieldName" : "momInventoryId_MomInventoryId_MomEndBakingTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "02389d4e-4915-4460-89e2-92b2c44064fc",
            "fieldName" : "momInventoryId_MomInventoryId_MomActualMinTemp",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "0bd4ba71-9403-4225-8e63-38f4b8b3ba3d",
            "fieldName" : "momInventoryId_MomInventoryId_MomActualMaxTemp",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5be90a23-8796-461c-a0e6-95598f1d8229",
            "fieldName" : "momInventoryId_MomInventoryId_MomReachTempTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "6f2af5fd-76a0-4c14-b4aa-9dffedec5b38",
            "fieldName" : "momEmployeeId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1e847470-5d44-45f2-ae11-6b182a7ac77b",
            "fieldName" : "momEmployeeId_MomEmployeeId_ID",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9ee3d91d-0a00-417b-8c5d-417e541d4df8",
            "fieldName" : "momEmployeeId_MomEmployeeId_Code",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5b829ce0-5a03-401c-af68-2d7e88e5ffae",
            "fieldName" : "momEmployeeId_MomEmployeeId_Name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9b7d73e4-9e82-4c96-928e-354ee82b518e",
            "fieldName" : "momCreateEdit",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "05b9b511-267b-4b06-a1cf-5a95b151f521",
            "fieldName" : "momDataState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "6b44afb3-4f0d-4c95-aee6-bf2f913a8348",
            "fieldName" : "momMigrationTaskId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "acfe5874-6d43-4456-a4ba-0940fcff4f78",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_ID",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "16c90bce-0fb9-4a68-a82c-47765317e286",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "e91e6d10-4d3f-402c-bbaa-fd619d2397dc",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomTansferTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7a8b77d3-0204-44d1-9b11-95995559bbd3",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomTaskTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "6515b128-2285-4fbc-9d58-6d8ad4663fff",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomEmployeeld",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "72163443-67c6-45ed-b3d6-493b7ac1f238",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "bcc0ecb1-3955-4b52-bd91-dcf962840307",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomTaskNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "075d9be0-3608-4b77-9901-45cc65ba5db5",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomWarehouseId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "54a57387-fa0b-4d32-b68e-25190ef80122",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomBakingTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "46dcfe96-8886-4b20-b7f1-cb80ae648bbc",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cf9a3475-73ff-445f-81c1-e711a04507ba",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8051bc83-b343-4461-ab9d-f01f8af8c5b3",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8f8d5859-64ce-49c5-952e-db3e75cd4f27",
            "fieldName" : "momMigrationTaskId_MomMigrationTaskId_MomBakingDetails",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a66717e1-e51e-49ee-8df7-17907d4b4a0d",
            "fieldName" : "momBakingStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "f665732b-f667-4b5f-b8c0-b61cfef1852d",
            "fieldName" : "momBakingStartTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "a17aa565-471b-44ee-9459-f2ba11e9b176",
            "fieldName" : "momBakingEndTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd",
            "fieldName" : "momBWStartTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7977ac46-df02-480d-92f1-2d7f0421b996",
            "fieldName" : "momMaxBWTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "09009124-fbca-4130-b904-fff55fe49476",
            "fieldName" : "momMaxFurnacesNum",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "39c43cd9-d9fc-4f00-9282-4b6a28a9868e",
            "fieldName" : "momActualFurnacesNum",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7",
            "fieldName" : "momType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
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
          "enableValidation" : false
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
                  "id" : "dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "66949638-c605-4f6c-b3e4-5ac3d699b864",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "66949638-c605-4f6c-b3e4-5ac3d699b864",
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
                  "id" : "eb4788b8-b3bf-4175-b8ce-bad316e610a0",
                  "labelCode" : "MomHJGLId.MomHJGLId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "eb4788b8-b3bf-4175-b8ce-bad316e610a0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3ef0ba06-8600-4b8c-a711-7ddf2372aff9",
                  "labelCode" : "MomHJGLId.MomHJGLId_MomDryingMachineNumber",
                  "code" : "MomDryingMachineNumber",
                  "name" : "烘机编号",
                  "control" : {
                    "id" : "3ef0ba06-8600-4b8c-a711-7ddf2372aff9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2541255c-2045-4d2b-a3ad-86002d58d233",
                  "labelCode" : "MomHJGLId.MomHJGLId_MomDryingMachineName",
                  "code" : "MomDryingMachineName",
                  "name" : "烘机名称",
                  "control" : {
                    "id" : "2541255c-2045-4d2b-a3ad-86002d58d233",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b81adc8b-bb4c-4d27-a46d-41231c80ad7f",
                  "labelCode" : "MomHJGLId.MomHJGLId_MomDryingMachineType",
                  "code" : "MomDryingMachineType",
                  "name" : "烘机类型",
                  "control" : {
                    "id" : "b81adc8b-bb4c-4d27-a46d-41231c80ad7f",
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
                  "id" : "22f10d7e-7e3f-4e60-9720-59bd12fd7cdf",
                  "labelCode" : "MomInventoryId.MomInventoryId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "22f10d7e-7e3f-4e60-9720-59bd12fd7cdf",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "98d18c53-03ad-4fc4-b4f4-489a77ad6caf",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomPhysicallnventory",
                  "code" : "MomPhysicallnventory",
                  "name" : "实物库存",
                  "control" : {
                    "id" : "98d18c53-03ad-4fc4-b4f4-489a77ad6caf",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "44c39542-0d0b-4acb-a0c2-d4bf59d8a639",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomMaterialId",
                  "code" : "MomMaterialId",
                  "name" : "物料信息id",
                  "control" : {
                    "id" : "44c39542-0d0b-4acb-a0c2-d4bf59d8a639",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "94bc3cf6-b6f9-45da-b207-1418965ba4f8",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomGoodsAllocationId",
                  "code" : "MomGoodsAllocationId",
                  "name" : "货位id",
                  "control" : {
                    "id" : "94bc3cf6-b6f9-45da-b207-1418965ba4f8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "329bbddf-03cc-4128-94a5-e9dcca29857f",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomInspectionCode",
                  "code" : "MomInspectionCode",
                  "name" : "检验编码",
                  "control" : {
                    "id" : "329bbddf-03cc-4128-94a5-e9dcca29857f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b994176d-d077-436d-a0e6-6c3d614fe70a",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomPeriodValidity",
                  "code" : "MomPeriodValidity",
                  "name" : "有效期",
                  "control" : {
                    "id" : "b994176d-d077-436d-a0e6-6c3d614fe70a",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomPeriodValidity",
                    "endFieldCode" : "MomPeriodValidity"
                  }
                }, {
                  "id" : "ccbf7673-55b5-424a-9c93-4f7d77f1d9ad",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                  "code" : "MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)",
                  "name" : "物料编码",
                  "control" : {
                    "id" : "ccbf7673-55b5-424a-9c93-4f7d77f1d9ad",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "148686ce-a71a-429a-a6f4-75c590cdc841",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                  "code" : "MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)",
                  "name" : "物料名称",
                  "control" : {
                    "id" : "148686ce-a71a-429a-a6f4-75c590cdc841",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "fa2ae8b1-58e1-4e59-9eda-9b6414c04de9",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                  "code" : "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
                  "name" : "牌号",
                  "control" : {
                    "id" : "fa2ae8b1-58e1-4e59-9eda-9b6414c04de9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "60ed8635-f1bf-4e93-9bc9-0597b88023f4",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)",
                  "name" : "规格",
                  "control" : {
                    "id" : "60ed8635-f1bf-4e93-9bc9-0597b88023f4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "4a5f1b93-6772-4306-ac7e-383152643e1e",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                  "code" : "MomUnit(MomMaterialId)(MomlnOrOutBoundId)",
                  "name" : "单位",
                  "control" : {
                    "id" : "4a5f1b93-6772-4306-ac7e-383152643e1e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a951d5ff-6079-4e57-9504-17ee2fd32fd7",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                  "name" : "货位",
                  "control" : {
                    "id" : "a951d5ff-6079-4e57-9504-17ee2fd32fd7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "18e44939-d69e-4449-a5d1-9e7d057e8893",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomStartBakingTime",
                  "code" : "MomStartBakingTime",
                  "name" : "开始烘焙时间",
                  "control" : {
                    "id" : "18e44939-d69e-4449-a5d1-9e7d057e8893",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomStartBakingTime",
                    "endFieldCode" : "MomStartBakingTime"
                  }
                }, {
                  "id" : "3bb82c5f-e9aa-4af2-9a25-3e092064f8a9",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomEndBakingTime",
                  "code" : "MomEndBakingTime",
                  "name" : "完成烘焙时间",
                  "control" : {
                    "id" : "3bb82c5f-e9aa-4af2-9a25-3e092064f8a9",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomEndBakingTime",
                    "endFieldCode" : "MomEndBakingTime"
                  }
                }, {
                  "id" : "02389d4e-4915-4460-89e2-92b2c44064fc",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomActualMinTemp",
                  "code" : "MomActualMinTemp",
                  "name" : "实际最低温度",
                  "control" : {
                    "id" : "02389d4e-4915-4460-89e2-92b2c44064fc",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "0bd4ba71-9403-4225-8e63-38f4b8b3ba3d",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomActualMaxTemp",
                  "code" : "MomActualMaxTemp",
                  "name" : "实际最高温度",
                  "control" : {
                    "id" : "0bd4ba71-9403-4225-8e63-38f4b8b3ba3d",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "5be90a23-8796-461c-a0e6-95598f1d8229",
                  "labelCode" : "MomInventoryId.MomInventoryId_MomReachTempTime",
                  "code" : "MomReachTempTime",
                  "name" : "达到温度时间",
                  "control" : {
                    "id" : "5be90a23-8796-461c-a0e6-95598f1d8229",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomReachTempTime",
                    "endFieldCode" : "MomReachTempTime"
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
                  "id" : "1e847470-5d44-45f2-ae11-6b182a7ac77b",
                  "labelCode" : "MomEmployeeId.MomEmployeeId_ID",
                  "code" : "ID",
                  "name" : "ID",
                  "control" : {
                    "id" : "1e847470-5d44-45f2-ae11-6b182a7ac77b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9ee3d91d-0a00-417b-8c5d-417e541d4df8",
                  "labelCode" : "MomEmployeeId.MomEmployeeId_Code",
                  "code" : "Code",
                  "name" : "编号",
                  "control" : {
                    "id" : "9ee3d91d-0a00-417b-8c5d-417e541d4df8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5b829ce0-5a03-401c-af68-2d7e88e5ffae",
                  "labelCode" : "MomEmployeeId.MomEmployeeId_Name",
                  "code" : "Name",
                  "name" : "名称",
                  "control" : {
                    "id" : "5b829ce0-5a03-401c-af68-2d7e88e5ffae",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9b7d73e4-9e82-4c96-928e-354ee82b518e",
                  "labelCode" : "MomCreateEdit",
                  "code" : "MomCreateEdit",
                  "name" : "数据新增和更新的人和时间",
                  "control" : {
                    "id" : "9b7d73e4-9e82-4c96-928e-354ee82b518e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "05b9b511-267b-4b06-a1cf-5a95b151f521",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "05b9b511-267b-4b06-a1cf-5a95b151f521",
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
                  "id" : "6b44afb3-4f0d-4c95-aee6-bf2f913a8348",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId",
                  "code" : "MomMigrationTaskId",
                  "name" : "移库任务主表Id",
                  "control" : {
                    "id" : "6b44afb3-4f0d-4c95-aee6-bf2f913a8348",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "acfe5874-6d43-4456-a4ba-0940fcff4f78",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "acfe5874-6d43-4456-a4ba-0940fcff4f78",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "16c90bce-0fb9-4a68-a82c-47765317e286",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomExecutionStatus",
                  "code" : "MomExecutionStatus",
                  "name" : "执行状态 (0: 未开始 1：执行中 2：已完成）",
                  "control" : {
                    "id" : "16c90bce-0fb9-4a68-a82c-47765317e286",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未开始",
                      "value" : "0"
                    }, {
                      "name" : "执行中",
                      "value" : "1"
                    }, {
                      "name" : "已完成",
                      "value" : "2"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "e91e6d10-4d3f-402c-bbaa-fd619d2397dc",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomTansferTime",
                  "code" : "MomTansferTime",
                  "name" : "移库时间",
                  "control" : {
                    "id" : "e91e6d10-4d3f-402c-bbaa-fd619d2397dc",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomTansferTime",
                    "endFieldCode" : "MomTansferTime"
                  }
                }, {
                  "id" : "7a8b77d3-0204-44d1-9b11-95995559bbd3",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomTaskTime",
                  "code" : "MomTaskTime",
                  "name" : "任务时间",
                  "control" : {
                    "id" : "7a8b77d3-0204-44d1-9b11-95995559bbd3",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomTaskTime",
                    "endFieldCode" : "MomTaskTime"
                  }
                }, {
                  "id" : "6515b128-2285-4fbc-9d58-6d8ad4663fff",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomEmployeeld",
                  "code" : "MomEmployeeld",
                  "name" : "申请人",
                  "control" : {
                    "id" : "6515b128-2285-4fbc-9d58-6d8ad4663fff",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "72163443-67c6-45ed-b3d6-493b7ac1f238",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomGenerationMethod",
                  "code" : "MomGenerationMethod",
                  "name" : "生成方式 (0: 手动生成 1：自动生成）",
                  "control" : {
                    "id" : "72163443-67c6-45ed-b3d6-493b7ac1f238",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "手动生成",
                      "value" : "0"
                    }, {
                      "name" : "自动生成",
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
                  "id" : "bcc0ecb1-3955-4b52-bd91-dcf962840307",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomTaskNumber",
                  "code" : "MomTaskNumber",
                  "name" : "任务编号",
                  "control" : {
                    "id" : "bcc0ecb1-3955-4b52-bd91-dcf962840307",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "075d9be0-3608-4b77-9901-45cc65ba5db5",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomWarehouseId",
                  "code" : "MomWarehouseId",
                  "name" : "作业仓库",
                  "control" : {
                    "id" : "075d9be0-3608-4b77-9901-45cc65ba5db5",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "54a57387-fa0b-4d32-b68e-25190ef80122",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingTime",
                  "code" : "MomBakingTime",
                  "name" : "烘焙时间",
                  "control" : {
                    "id" : "54a57387-fa0b-4d32-b68e-25190ef80122",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "46dcfe96-8886-4b20-b7f1-cb80ae648bbc",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingTemperature",
                  "code" : "MomBakingTemperature",
                  "name" : "烘焙温度",
                  "control" : {
                    "id" : "46dcfe96-8886-4b20-b7f1-cb80ae648bbc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "cf9a3475-73ff-445f-81c1-e711a04507ba",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomSumBakingVolume",
                  "code" : "MomSumBakingVolume",
                  "name" : "总烘焙量",
                  "control" : {
                    "id" : "cf9a3475-73ff-445f-81c1-e711a04507ba",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "8051bc83-b343-4461-ab9d-f01f8af8c5b3",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomWaitBakingVolume",
                  "code" : "MomWaitBakingVolume",
                  "name" : "待烘焙量",
                  "control" : {
                    "id" : "8051bc83-b343-4461-ab9d-f01f8af8c5b3",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "8f8d5859-64ce-49c5-952e-db3e75cd4f27",
                  "labelCode" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingDetails",
                  "code" : "MomBakingDetails",
                  "name" : "烘焙明细",
                  "control" : {
                    "id" : "8f8d5859-64ce-49c5-952e-db3e75cd4f27",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a66717e1-e51e-49ee-8df7-17907d4b4a0d",
                  "labelCode" : "MomBakingStatus",
                  "code" : "MomBakingStatus",
                  "name" : "烘焙状态（郭老板，烘焙执行app用）",
                  "control" : {
                    "id" : "a66717e1-e51e-49ee-8df7-17907d4b4a0d",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "f665732b-f667-4b5f-b8c0-b61cfef1852d",
                  "labelCode" : "MomBakingStartTime",
                  "code" : "MomBakingStartTime",
                  "name" : "烘焙开始时间（郭老板，烘焙执行app用）",
                  "control" : {
                    "id" : "f665732b-f667-4b5f-b8c0-b61cfef1852d",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomBakingStartTime",
                    "endFieldCode" : "MomBakingStartTime"
                  }
                }, {
                  "id" : "a17aa565-471b-44ee-9459-f2ba11e9b176",
                  "labelCode" : "MomBakingEndTime",
                  "code" : "MomBakingEndTime",
                  "name" : "烘焙结束时间（郭老板，烘焙执行app用）",
                  "control" : {
                    "id" : "a17aa565-471b-44ee-9459-f2ba11e9b176",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomBakingEndTime",
                    "endFieldCode" : "MomBakingEndTime"
                  }
                }, {
                  "id" : "5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd",
                  "labelCode" : "MomBWStartTime",
                  "code" : "MomBWStartTime",
                  "name" : "保温开始时间（郭老板，烘焙执行app用）",
                  "control" : {
                    "id" : "5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomBWStartTime",
                    "endFieldCode" : "MomBWStartTime"
                  }
                }, {
                  "id" : "7977ac46-df02-480d-92f1-2d7f0421b996",
                  "labelCode" : "MomMaxBWTime",
                  "code" : "MomMaxBWTime",
                  "name" : "最大保温时间（郭老板，烘焙执行app用）",
                  "control" : {
                    "id" : "7977ac46-df02-480d-92f1-2d7f0421b996",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomMaxBWTime",
                    "endFieldCode" : "MomMaxBWTime"
                  }
                }, {
                  "id" : "09009124-fbca-4130-b904-fff55fe49476",
                  "labelCode" : "MomMaxFurnacesNum",
                  "code" : "MomMaxFurnacesNum",
                  "name" : "最大装炉量（郭老板，烘焙执行app用）",
                  "control" : {
                    "id" : "09009124-fbca-4130-b904-fff55fe49476",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "39c43cd9-d9fc-4f00-9282-4b6a28a9868e",
                  "labelCode" : "MomActualFurnacesNum",
                  "code" : "MomActualFurnacesNum",
                  "name" : "实际装炉量（郭老板，烘焙执行app用）",
                  "control" : {
                    "id" : "39c43cd9-d9fc-4f00-9282-4b6a28a9868e",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7",
                  "labelCode" : "MomType",
                  "code" : "MomType",
                  "name" : "数据区分（列表过滤用-----正常烘焙）",
                  "control" : {
                    "id" : "ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "2541255c-2045-4d2b-a3ad-86002d58d233",
                  "labelCode" : "MomHJGLId.MomHJGLId_MomDryingMachineName",
                  "code" : "MomDryingMachineName",
                  "name" : "烘机名称",
                  "control" : {
                    "id" : "2541255c-2045-4d2b-a3ad-86002d58d233",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b81adc8b-bb4c-4d27-a46d-41231c80ad7f",
                  "labelCode" : "MomHJGLId.MomHJGLId_MomDryingMachineType",
                  "code" : "MomDryingMachineType",
                  "name" : "烘机类型",
                  "control" : {
                    "id" : "b81adc8b-bb4c-4d27-a46d-41231c80ad7f",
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
                  "id" : "3ef0ba06-8600-4b8c-a711-7ddf2372aff9",
                  "labelCode" : "MomHJGLId.MomHJGLId_MomDryingMachineNumber",
                  "code" : "MomDryingMachineNumber",
                  "name" : "烘机编号",
                  "control" : {
                    "id" : "3ef0ba06-8600-4b8c-a711-7ddf2372aff9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "DGMOMGLHQYHBJLKGZY",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'烘焙记录卡郭老板用'}}</h4>"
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
              "dataSource" : "dgmomglhqyhbjlks",
              "fields" : [ {
                "id" : "id_dc2ec69a_55sw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "主键",
                "captionTemplate" : null,
                "dataField" : "id",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "id",
                  "field" : "dc2ec69a-b6f7-4ecb-9215-0bf0bc8416d1",
                  "fullPath" : "ID"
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
                "id" : "version_66949638_iajm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "版本",
                "captionTemplate" : null,
                "dataField" : "version",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "version",
                  "field" : "66949638-c605-4f6c-b3e4-5ac3d699b864",
                  "fullPath" : "Version"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momHJGLId_1a02c1b9_zruz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘机管理id",
                "captionTemplate" : null,
                "dataField" : "momHJGLId.momHJGLId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHJGLId",
                  "field" : "1a02c1b9-0ab2-4ad8-8be3-50186469859f",
                  "fullPath" : "MomHJGLId.MomHJGLId"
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
                "id" : "momHJGLId_MomHJGLId_ID_eb4788b8_23ce",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "主键",
                "captionTemplate" : null,
                "dataField" : "momHJGLId.momHJGLId_ID",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHJGLId_MomHJGLId_ID",
                  "field" : "eb4788b8-b3bf-4175-b8ce-bad316e610a0",
                  "fullPath" : "MomHJGLId.MomHJGLId_ID"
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
                "id" : "momHJGLId_MomHJGLId_MomDryingMachineNumber_3ef0ba06_ox79",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘机编号",
                "captionTemplate" : null,
                "dataField" : "momHJGLId.momHJGLId_MomDryingMachineNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHJGLId_MomHJGLId_MomDryingMachineNumber",
                  "field" : "3ef0ba06-8600-4b8c-a711-7ddf2372aff9",
                  "fullPath" : "MomHJGLId.MomHJGLId_MomDryingMachineNumber"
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
                "id" : "momHJGLId_MomHJGLId_MomDryingMachineName_2541255c_lvcb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘机名称",
                "captionTemplate" : null,
                "dataField" : "momHJGLId.momHJGLId_MomDryingMachineName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHJGLId_MomHJGLId_MomDryingMachineName",
                  "field" : "2541255c-2045-4d2b-a3ad-86002d58d233",
                  "fullPath" : "MomHJGLId.MomHJGLId_MomDryingMachineName"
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
                "id" : "momHJGLId_MomHJGLId_MomDryingMachineType_b81adc8b_2p44",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘机类型",
                "captionTemplate" : null,
                "dataField" : "momHJGLId.momHJGLId_MomDryingMachineType",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHJGLId_MomHJGLId_MomDryingMachineType",
                  "field" : "b81adc8b-bb4c-4d27-a46d-41231c80ad7f",
                  "fullPath" : "MomHJGLId.MomHJGLId_MomDryingMachineType"
                },
                "enumData" : [ {
                  "name" : "常规",
                  "value" : "0"
                }, {
                  "name" : "核电",
                  "value" : "1"
                } ],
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
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryId_794967ec_wtlf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库存明细id",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId",
                  "field" : "794967ec-b0df-4fab-bd7e-30c0987e1d06",
                  "fullPath" : "MomInventoryId.MomInventoryId"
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
                "id" : "momInventoryId_MomInventoryId_ID_22f10d7e_spst",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "主键",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_ID",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_ID",
                  "field" : "22f10d7e-7e3f-4e60-9720-59bd12fd7cdf",
                  "fullPath" : "MomInventoryId.MomInventoryId_ID"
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
                "id" : "momInventoryId_MomInventoryId_MomPhysicallnventory_98d18c53_hsoz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomPhysicallnventory",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomPhysicallnventory",
                  "field" : "98d18c53-03ad-4fc4-b4f4-489a77ad6caf",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomPhysicallnventory"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryId_MomInventoryId_MomMaterialId_44c39542_c4vm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料信息id",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomMaterialId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomMaterialId",
                  "field" : "44c39542-0d0b-4acb-a0c2-d4bf59d8a639",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomMaterialId"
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
                "id" : "momInventoryId_MomInventoryId_MomGoodsAllocationId_94bc3cf6_wsa5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位id",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomGoodsAllocationId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomGoodsAllocationId",
                  "field" : "94bc3cf6-b6f9-45da-b207-1418965ba4f8",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomGoodsAllocationId"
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
                "id" : "momInventoryId_MomInventoryId_MomInspectionCode_329bbddf_9nna",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomInspectionCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomInspectionCode",
                  "field" : "329bbddf-03cc-4128-94a5-e9dcca29857f",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomInspectionCode"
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
                "id" : "momInventoryId_MomInventoryId_MomPeriodValidity_b994176d_b33k",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomPeriodValidity",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomPeriodValidity",
                  "field" : "b994176d-d077-436d-a0e6-6c3d614fe70a",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomPeriodValidity"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode_ccbf7673_0xcf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                  "field" : "ccbf7673-55b5-424a-9c93-4f7d77f1d9ad",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode"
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
                "id" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName_148686ce_5gnh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                  "field" : "148686ce-a71a-429a-a6f4-75c590cdc841",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName"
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
                "id" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark_fa2ae8b1_j1li",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                  "field" : "fa2ae8b1-58e1-4e59-9eda-9b6414c04de9",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark"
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
                "id" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications_60ed8635_ir7f",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                  "field" : "60ed8635-f1bf-4e93-9bc9-0597b88023f4",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications"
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
                "id" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit_4a5f1b93_683l",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                  "field" : "4a5f1b93-6772-4306-ac7e-383152643e1e",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit"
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
                "id" : "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_a951d5ff_uv1r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "a951d5ff-6079-4e57-9504-17ee2fd32fd7",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomGoodsAllocation_MomGoodsAllocation"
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
                "id" : "momInventoryId_MomInventoryId_MomStartBakingTime_18e44939_yv81",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "开始烘焙时间",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomStartBakingTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomStartBakingTime",
                  "field" : "18e44939-d69e-4449-a5d1-9e7d057e8893",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomStartBakingTime"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryId_MomInventoryId_MomEndBakingTime_3bb82c5f_tnjk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "完成烘焙时间",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomEndBakingTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomEndBakingTime",
                  "field" : "3bb82c5f-e9aa-4af2-9a25-3e092064f8a9",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomEndBakingTime"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryId_MomInventoryId_MomActualMinTemp_02389d4e_ak0h",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实际最低温度",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomActualMinTemp",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomActualMinTemp",
                  "field" : "02389d4e-4915-4460-89e2-92b2c44064fc",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomActualMinTemp"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryId_MomInventoryId_MomActualMaxTemp_0bd4ba71_h2ux",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实际最高温度",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomActualMaxTemp",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomActualMaxTemp",
                  "field" : "0bd4ba71-9403-4225-8e63-38f4b8b3ba3d",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomActualMaxTemp"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryId_MomInventoryId_MomReachTempTime_5be90a23_kpdm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "达到温度时间",
                "captionTemplate" : null,
                "dataField" : "momInventoryId.momInventoryId_MomReachTempTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryId_MomInventoryId_MomReachTempTime",
                  "field" : "5be90a23-8796-461c-a0e6-95598f1d8229",
                  "fullPath" : "MomInventoryId.MomInventoryId_MomReachTempTime"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momEmployeeId_6f2af5fd_jkld",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "操作人",
                "captionTemplate" : null,
                "dataField" : "momEmployeeId.momEmployeeId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeId",
                  "field" : "6f2af5fd-76a0-4c14-b4aa-9dffedec5b38",
                  "fullPath" : "MomEmployeeId.MomEmployeeId"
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
                "id" : "momEmployeeId_MomEmployeeId_ID_1e847470_bwac",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "ID",
                "captionTemplate" : null,
                "dataField" : "momEmployeeId.momEmployeeId_ID",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeId_MomEmployeeId_ID",
                  "field" : "1e847470-5d44-45f2-ae11-6b182a7ac77b",
                  "fullPath" : "MomEmployeeId.MomEmployeeId_ID"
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
                "id" : "momEmployeeId_MomEmployeeId_Code_9ee3d91d_fva3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "编号",
                "captionTemplate" : null,
                "dataField" : "momEmployeeId.momEmployeeId_Code",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeId_MomEmployeeId_Code",
                  "field" : "9ee3d91d-0a00-417b-8c5d-417e541d4df8",
                  "fullPath" : "MomEmployeeId.MomEmployeeId_Code"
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
                "id" : "momEmployeeId_MomEmployeeId_Name_5b829ce0_qfia",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "名称",
                "captionTemplate" : null,
                "dataField" : "momEmployeeId.momEmployeeId_Name",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeId_MomEmployeeId_Name",
                  "field" : "5b829ce0-5a03-401c-af68-2d7e88e5ffae",
                  "fullPath" : "MomEmployeeId.MomEmployeeId_Name"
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
                "id" : "momCreateEdit_9b7d73e4_2xcs",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "数据新增和更新的人和时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit",
                  "field" : "9b7d73e4-9e82-4c96-928e-354ee82b518e",
                  "fullPath" : "MomCreateEdit"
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
                "id" : "momDataState_05b9b511_s22g",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "数据状态(0:有效，1:无效)",
                "captionTemplate" : null,
                "dataField" : "momDataState",
                "dataType" : "boolean",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDataState",
                  "field" : "05b9b511-267b-4b06-a1cf-5a95b151f521",
                  "fullPath" : "MomDataState"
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
                  "type" : "boolean",
                  "trueText" : "是",
                  "falseText" : "否"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momMigrationTaskId_6b44afb3_h4zh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "移库任务主表Id",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId",
                  "field" : "6b44afb3-4f0d-4c95-aee6-bf2f913a8348",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId"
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
                "id" : "momMigrationTaskId_MomMigrationTaskId_ID_acfe5874_j5gb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "主键",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_ID",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_ID",
                  "field" : "acfe5874-6d43-4456-a4ba-0940fcff4f78",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_ID"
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
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "执行状态 (0: 未开始 1：执行中 2：已完成）",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomExecutionStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus",
                  "field" : "16c90bce-0fb9-4a68-a82c-47765317e286",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomExecutionStatus"
                },
                "enumData" : [ {
                  "name" : "未开始",
                  "value" : "0"
                }, {
                  "name" : "执行中",
                  "value" : "1"
                }, {
                  "name" : "已完成",
                  "value" : "2"
                } ],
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
                "captionTipStyler" : ""
              }, {
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomTansferTime_e91e6d10_ji5i",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "移库时间",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomTansferTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomTansferTime",
                  "field" : "e91e6d10-4d3f-402c-bbaa-fd619d2397dc",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomTansferTime"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomTaskTime_7a8b77d3_8ofy",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "任务时间",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomTaskTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomTaskTime",
                  "field" : "7a8b77d3-0204-44d1-9b11-95995559bbd3",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomTaskTime"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomEmployeeld_6515b128_6ox2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "申请人",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomEmployeeld",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomEmployeeld",
                  "field" : "6515b128-2285-4fbc-9d58-6d8ad4663fff",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomEmployeeld"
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
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod_72163443_4627",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "生成方式 (0: 手动生成 1：自动生成）",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomGenerationMethod",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod",
                  "field" : "72163443-67c6-45ed-b3d6-493b7ac1f238",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomGenerationMethod"
                },
                "enumData" : [ {
                  "name" : "手动生成",
                  "value" : "0"
                }, {
                  "name" : "自动生成",
                  "value" : "1"
                } ],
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
                "captionTipStyler" : ""
              }, {
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomTaskNumber_bcc0ecb1_la8t",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "任务编号",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomTaskNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomTaskNumber",
                  "field" : "bcc0ecb1-3955-4b52-bd91-dcf962840307",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomTaskNumber"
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
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomWarehouseId_075d9be0_naoq",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "作业仓库",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomWarehouseId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomWarehouseId",
                  "field" : "075d9be0-3608-4b77-9901-45cc65ba5db5",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomWarehouseId"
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
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomBakingTime_54a57387_hw4r",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙时间",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomBakingTime",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomBakingTime",
                  "field" : "54a57387-fa0b-4d32-b68e-25190ef80122",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingTime"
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
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature_46dcfe96_wuvg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙温度",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomBakingTemperature",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature",
                  "field" : "46dcfe96-8886-4b20-b7f1-cb80ae648bbc",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingTemperature"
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
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume_cf9a3475_rwkh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "总烘焙量",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomSumBakingVolume",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume",
                  "field" : "cf9a3475-73ff-445f-81c1-e711a04507ba",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomSumBakingVolume"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume_8051bc83_lnad",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "待烘焙量",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomWaitBakingVolume",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume",
                  "field" : "8051bc83-b343-4461-ab9d-f01f8af8c5b3",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomWaitBakingVolume"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momMigrationTaskId_MomMigrationTaskId_MomBakingDetails_8f8d5859_6olo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙明细",
                "captionTemplate" : null,
                "dataField" : "momMigrationTaskId.momMigrationTaskId_MomBakingDetails",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMigrationTaskId_MomMigrationTaskId_MomBakingDetails",
                  "field" : "8f8d5859-64ce-49c5-952e-db3e75cd4f27",
                  "fullPath" : "MomMigrationTaskId.MomMigrationTaskId_MomBakingDetails"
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
                "id" : "momBakingStatus_a66717e1_6khh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙状态（郭老板，烘焙执行app用）",
                "captionTemplate" : null,
                "dataField" : "momBakingStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingStatus",
                  "field" : "a66717e1-e51e-49ee-8df7-17907d4b4a0d",
                  "fullPath" : "MomBakingStatus"
                },
                "enumData" : [ {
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
                } ],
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
                "captionTipStyler" : ""
              }, {
                "id" : "momBakingStartTime_f665732b_7pvm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙开始时间（郭老板，烘焙执行app用）",
                "captionTemplate" : null,
                "dataField" : "momBakingStartTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingStartTime",
                  "field" : "f665732b-f667-4b5f-b8c0-b61cfef1852d",
                  "fullPath" : "MomBakingStartTime"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momBakingEndTime_a17aa565_bqtu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "烘焙结束时间（郭老板，烘焙执行app用）",
                "captionTemplate" : null,
                "dataField" : "momBakingEndTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingEndTime",
                  "field" : "a17aa565-471b-44ee-9459-f2ba11e9b176",
                  "fullPath" : "MomBakingEndTime"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momBWStartTime_5b2f7a2d_zve0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "保温开始时间（郭老板，烘焙执行app用）",
                "captionTemplate" : null,
                "dataField" : "momBWStartTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBWStartTime",
                  "field" : "5b2f7a2d-8ba3-4178-9c6f-e914b789fcdd",
                  "fullPath" : "MomBWStartTime"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momMaxBWTime_7977ac46_golj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最大保温时间（郭老板，烘焙执行app用）",
                "captionTemplate" : null,
                "dataField" : "momMaxBWTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaxBWTime",
                  "field" : "7977ac46-df02-480d-92f1-2d7f0421b996",
                  "fullPath" : "MomMaxBWTime"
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momMaxFurnacesNum_09009124_wq7m",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最大装炉量（郭老板，烘焙执行app用）",
                "captionTemplate" : null,
                "dataField" : "momMaxFurnacesNum",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaxFurnacesNum",
                  "field" : "09009124-fbca-4130-b904-fff55fe49476",
                  "fullPath" : "MomMaxFurnacesNum"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momActualFurnacesNum_39c43cd9_isu3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实际装炉量（郭老板，烘焙执行app用）",
                "captionTemplate" : null,
                "dataField" : "momActualFurnacesNum",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momActualFurnacesNum",
                  "field" : "39c43cd9-d9fc-4f00-9282-4b6a28a9868e",
                  "fullPath" : "MomActualFurnacesNum"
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
                "captionTipStyler" : ""
              }, {
                "id" : "momType_ad7d6a3e_i78x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "数据区分（列表过滤用-----正常烘焙）",
                "captionTemplate" : null,
                "dataField" : "momType",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momType",
                  "field" : "ad7d6a3e-0dcf-4b3d-9b23-7571a9899fb7",
                  "fullPath" : "MomType"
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
              "fitColumns" : false,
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
              "filterChanged" : null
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
        "metadataId" : "cca4c0dd-4139-49ab-859e-2004ca939e96",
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