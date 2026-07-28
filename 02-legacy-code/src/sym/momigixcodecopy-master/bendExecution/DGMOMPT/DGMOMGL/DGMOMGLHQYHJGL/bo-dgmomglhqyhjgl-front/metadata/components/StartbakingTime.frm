{
  "Header" : {
    "Code" : "StartbakingTime",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
    "CertId" : null,
    "Name" : "开始烘焙时间",
    "FileName" : "StartbakingTime.frm",
    "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a",
    "Language" : null,
    "Extendable" : false,
    "ID" : "a025063e-2a57-49ca-9e26-ff3715c7b8cf",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "a981df04-e7e5-487b-b414-7151b6b8ffe9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
      "Code" : "StartbakingTime.frm",
      "Name" : "StartbakingTime.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "d2e69a37-1128-6b10-905c-746c72bd103a"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "a025063e-2a57-49ca-9e26-ff3715c7b8cf",
    "Contents" : {
      "module" : {
        "id" : "StartbakingTime",
        "code" : "StartbakingTime",
        "name" : "开始烘焙时间",
        "caption" : "开始烘焙时间",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-11-29T07:27:17.070Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-fill-in-form-template",
        "templateId" : "card-fill-in-form-template",
        "schemas" : [ {
          "eapiId" : "2ca11175-72e0-4d92-a01a-f72dcb7bb1d5",
          "eapiCode" : "StartbakingTime_frm",
          "eapiName" : "开始烘焙时间_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front",
          "name" : "开始烘焙时间_frm",
          "id" : "f9fbc032-a086-43d5-90cd-55c25a980cab",
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "库存明细",
            "id" : "761b9ea3-dcc2-4a87-9e86-e1305ad8938a",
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
                "id" : "4a4b5743-037b-4009-979c-9c0866531c22",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "originalId" : "4a4b5743-037b-4009-979c-9c0866531c22",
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
                "id" : "b4aa4b3a-6711-4731-b998-b5aa9db2ad4b",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "originalId" : "b4aa4b3a-6711-4731-b998-b5aa9db2ad4b",
                "label" : "version",
                "code" : "Version",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "出入库明细id",
                "id" : "8e798857-908a-4322-9ba4-a8999a31a72d",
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
                    "name" : "出入库明细id",
                    "id" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundId",
                    "originalId" : "cf0d3123-0b5f-4efd-8014-0d668ca63227",
                    "label" : "momlnOrOutBoundId",
                    "code" : "MomlnOrOutBoundId",
                    "bindingField" : "momlnOrOutBoundId",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundId"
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
                    "id" : "3dfcc200-0ea0-49a4-b638-4bce3171adc0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "originalId" : "3dfcc200-0ea0-49a4-b638-4bce3171adc0",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialCode"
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
                    "id" : "03bbae9a-8680-437f-b6e5-cba1180ac030",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "originalId" : "03bbae9a-8680-437f-b6e5-cba1180ac030",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMaterialName"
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
                    "id" : "ddc3faae-2719-44f7-8ed3-52f5d07b4f31",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "originalId" : "ddc3faae-2719-44f7-8ed3-52f5d07b4f31",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomMark",
                    "code" : "MomMark(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomMark",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomMark"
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
                    "id" : "0a231088-8069-48b0-9410-8c1d745f1fbb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "originalId" : "0a231088-8069-48b0-9410-8c1d745f1fbb",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "是否专用",
                    "id" : "74bcb03a-5e8e-4950-9c5a-a55852693878",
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
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ]
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "originalId" : "74bcb03a-5e8e-4950-9c5a-a55852693878",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "code" : "MomIsSpecialUse(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse"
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
                    "id" : "bfca6b88-3b35-42fe-b917-ee7a47668c40",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "originalId" : "bfca6b88-3b35-42fe-b917-ee7a47668c40",
                    "label" : "momlnOrOutBoundld_MomMaterialId_MomUnit",
                    "code" : "MomUnit(MomMaterialId)",
                    "bindingField" : "momlnOrOutBoundId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                    "bindingPath" : "momlnOrOutBoundId.momlnOrOutBoundld_MomMaterialId_MomUnit"
                  } ],
                  "primary" : "momlnOrOutBoundId",
                  "entities" : [ ],
                  "name" : "DGMOMGLLJJCKGLSLCRKCf0d",
                  "displayName" : "申领出入库信息"
                },
                "path" : "MomlnOrOutBoundId",
                "originalId" : "8e798857-908a-4322-9ba4-a8999a31a72d",
                "label" : "momlnOrOutBoundId",
                "code" : "MomlnOrOutBoundId",
                "bindingField" : "momlnOrOutBoundId",
                "bindingPath" : "momlnOrOutBoundId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "可用库存",
                "id" : "6850fb8c-be56-4ae2-8f07-4bf9106177c5",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomAvailableStock",
                "originalId" : "6850fb8c-be56-4ae2-8f07-4bf9106177c5",
                "label" : "momAvailableStock",
                "code" : "MomAvailableStock",
                "bindingField" : "momAvailableStock",
                "bindingPath" : "momAvailableStock"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "待出库数量",
                "id" : "b81c2f1f-9da0-4f76-a5fa-8f54b565e12d",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomOutBoundQuantity",
                "originalId" : "b81c2f1f-9da0-4f76-a5fa-8f54b565e12d",
                "label" : "momOutBoundQuantity",
                "code" : "MomOutBoundQuantity",
                "bindingField" : "momOutBoundQuantity",
                "bindingPath" : "momOutBoundQuantity"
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
                "id" : "31c61e31-575e-420c-8489-dd64a152dffb",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomPhysicallnventory",
                "originalId" : "31c61e31-575e-420c-8489-dd64a152dffb",
                "label" : "momPhysicallnventory",
                "code" : "MomPhysicallnventory",
                "bindingField" : "momPhysicallnventory",
                "bindingPath" : "momPhysicallnventory"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "NumericBox"
                },
                "require" : false,
                "name" : "可领用库存",
                "id" : "d3dad248-db35-4bf4-a25b-5cfd83ed7766",
                "type" : {
                  "$type" : "NumericType",
                  "length" : 18,
                  "name" : "Number",
                  "displayName" : "数字",
                  "precision" : 2
                },
                "path" : "MomCollectibleQuantity",
                "originalId" : "d3dad248-db35-4bf4-a25b-5cfd83ed7766",
                "label" : "momCollectibleQuantity",
                "code" : "MomCollectibleQuantity",
                "bindingField" : "momCollectibleQuantity",
                "bindingPath" : "momCollectibleQuantity"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段1",
                "id" : "011b03eb-2667-479d-859b-2739fd7af8d5",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy1",
                "originalId" : "011b03eb-2667-479d-859b-2739fd7af8d5",
                "label" : "momBy1",
                "code" : "MomBy1",
                "bindingField" : "momBy1",
                "bindingPath" : "momBy1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段2",
                "id" : "02e0c454-4551-4a5e-a341-79bc99ff499a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy2",
                "originalId" : "02e0c454-4551-4a5e-a341-79bc99ff499a",
                "label" : "momBy2",
                "code" : "MomBy2",
                "bindingField" : "momBy2",
                "bindingPath" : "momBy2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段3",
                "id" : "e52cc595-1a61-4913-9e9e-ca414f45cf8d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy3",
                "originalId" : "e52cc595-1a61-4913-9e9e-ca414f45cf8d",
                "label" : "momBy3",
                "code" : "MomBy3",
                "bindingField" : "momBy3",
                "bindingPath" : "momBy3"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段4",
                "id" : "be954d6c-2528-41f7-a8e9-cf121e577c93",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy4",
                "originalId" : "be954d6c-2528-41f7-a8e9-cf121e577c93",
                "label" : "momBy4",
                "code" : "MomBy4",
                "bindingField" : "momBy4",
                "bindingPath" : "momBy4"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段5",
                "id" : "5ef1d271-1036-430c-b230-c36037b2c833",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy5",
                "originalId" : "5ef1d271-1036-430c-b230-c36037b2c833",
                "label" : "momBy5",
                "code" : "MomBy5",
                "bindingField" : "momBy5",
                "bindingPath" : "momBy5"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段6",
                "id" : "e5e7fe06-1a89-44aa-b308-09f0b6814bef",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy6",
                "originalId" : "e5e7fe06-1a89-44aa-b308-09f0b6814bef",
                "label" : "momBy6",
                "code" : "MomBy6",
                "bindingField" : "momBy6",
                "bindingPath" : "momBy6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段7",
                "id" : "d9da1066-7b49-4d40-9fd8-c2e743472b17",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy7",
                "originalId" : "d9da1066-7b49-4d40-9fd8-c2e743472b17",
                "label" : "momBy7",
                "code" : "MomBy7",
                "bindingField" : "momBy7",
                "bindingPath" : "momBy7"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段8",
                "id" : "0001dabb-b1ea-49cf-9430-18723ce03694",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy8",
                "originalId" : "0001dabb-b1ea-49cf-9430-18723ce03694",
                "label" : "momBy8",
                "code" : "MomBy8",
                "bindingField" : "momBy8",
                "bindingPath" : "momBy8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段9",
                "id" : "1407d266-5826-46ec-b2c1-129909205f24",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy9",
                "originalId" : "1407d266-5826-46ec-b2c1-129909205f24",
                "label" : "momBy9",
                "code" : "MomBy9",
                "bindingField" : "momBy9",
                "bindingPath" : "momBy9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备用字段10",
                "id" : "991800b3-e389-4a91-9c5e-dcad2330d18f",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomBy10",
                "originalId" : "991800b3-e389-4a91-9c5e-dcad2330d18f",
                "label" : "momBy10",
                "code" : "MomBy10",
                "bindingField" : "momBy10",
                "bindingPath" : "momBy10"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "b80c15c1-65c7-409f-9708-451dff70610d",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoB80c",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "创建人",
                    "id" : "b80c15c1-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "code" : "CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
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
                    "name" : "创建时间",
                    "id" : "b80c15c1-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "code" : "CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "b80c15c1-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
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
                    "name" : "最后修改时间",
                    "id" : "b80c15c1-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "originalId" : "b80c15c1-65c7-409f-9708-451dff70610d",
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
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "是否弃用(0:否，1: 是)",
                "id" : "900d8896-6710-4ba4-8a95-7204dc322ff8",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomlsAbandon",
                "originalId" : "900d8896-6710-4ba4-8a95-7204dc322ff8",
                "label" : "momlsAbandon",
                "code" : "MomlsAbandon",
                "bindingField" : "momlsAbandon",
                "bindingPath" : "momlsAbandon"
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
                "id" : "9f4c7488-d1e0-43e6-bb1f-04e02b24671a",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "originalId" : "9f4c7488-d1e0-43e6-bb1f-04e02b24671a",
                "label" : "momDataState",
                "code" : "MomDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "数据所属车间",
                "id" : "f7cf19e3-e5d1-4888-a7a8-720b0aef046b",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "Workshopld",
                "originalId" : "f7cf19e3-e5d1-4888-a7a8-720b0aef046b",
                "label" : "workshopld",
                "code" : "Workshopld",
                "bindingField" : "workshopld",
                "bindingPath" : "workshopld"
              }, {
                "$type" : "ComplexField",
                "name" : "仓库id",
                "id" : "4e495db5-92a3-49f3-8f9b-a9f20ec08b82",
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
                    "name" : "仓库id",
                    "id" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouseId",
                    "originalId" : "f990b703-8368-4675-a009-c1c9e052174e",
                    "label" : "momWarehouseId",
                    "code" : "MomWarehouseId",
                    "bindingField" : "momWarehouseId",
                    "bindingPath" : "momWarehouseId.momWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "仓库名称",
                    "id" : "92221672-520b-4455-b4da-3202291210e8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseName",
                    "originalId" : "92221672-520b-4455-b4da-3202291210e8",
                    "label" : "momWarehouse_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseName",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "仓库编码",
                    "id" : "8cd9aab9-9615-45ee-81a6-eb1da8db96e6",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseCode",
                    "originalId" : "8cd9aab9-9615-45ee-81a6-eb1da8db96e6",
                    "label" : "momWarehouse_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseCode",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "仓库负责人",
                    "id" : "5979c57e-56ac-4c25-a437-440441b2f51c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomWarehouseHead",
                    "originalId" : "5979c57e-56ac-4c25-a437-440441b2f51c",
                    "label" : "momWarehouse_MomWarehouseHead",
                    "code" : "MomWarehouseHead",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomWarehouseHead",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomWarehouseHead"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "所属工厂",
                    "id" : "b8c1f800-078e-4410-b3e7-d49e61759454",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWarehouseId.MomWarehouse_MomAffiliatedFactory",
                    "originalId" : "b8c1f800-078e-4410-b3e7-d49e61759454",
                    "label" : "momWarehouse_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "bindingField" : "momWarehouseId_MomWarehouse_MomAffiliatedFactory",
                    "bindingPath" : "momWarehouseId.momWarehouse_MomAffiliatedFactory"
                  } ],
                  "primary" : "momWarehouseId",
                  "entities" : [ ],
                  "name" : "DGMOMGLLJJCKGLCKXXF990",
                  "displayName" : "仓库信息"
                },
                "path" : "MomWarehouseId",
                "originalId" : "4e495db5-92a3-49f3-8f9b-a9f20ec08b82",
                "label" : "momWarehouseId",
                "code" : "MomWarehouseId",
                "bindingField" : "momWarehouseId",
                "bindingPath" : "momWarehouseId"
              }, {
                "$type" : "ComplexField",
                "name" : "库区id",
                "id" : "df3fb19c-c697-42bd-83c9-b22b8d287658",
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
                    "name" : "库区id",
                    "id" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirAreaId",
                    "originalId" : "927b8e43-bbf5-44c7-b26d-0db3d279f4c0",
                    "label" : "momReservoirAreaId",
                    "code" : "MomReservoirAreaId",
                    "bindingField" : "momReservoirAreaId",
                    "bindingPath" : "momReservoirAreaId.momReservoirAreaId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "库区编码",
                    "id" : "6f1c2d27-5639-4962-aae5-241a956fa631",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaCode",
                    "originalId" : "6f1c2d27-5639-4962-aae5-241a956fa631",
                    "label" : "momReservoirArea_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "bindingField" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaCode",
                    "bindingPath" : "momReservoirAreaId.momReservoirArea_MomReservoirAreaCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "库区名称",
                    "id" : "9682d707-8aa8-4267-9f06-464a6da88464",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaName",
                    "originalId" : "9682d707-8aa8-4267-9f06-464a6da88464",
                    "label" : "momReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "bindingField" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaName",
                    "bindingPath" : "momReservoirAreaId.momReservoirArea_MomReservoirAreaName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "库区类型",
                    "id" : "bdf6e215-5fcb-419f-8a66-6b5c5876dc70",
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
                        "name" : "普通存储",
                        "value" : "0"
                      }, {
                        "name" : "烘焙存储",
                        "value" : "1"
                      }, {
                        "name" : "在制品存储",
                        "value" : "2"
                      }, {
                        "name" : "超期检修存储",
                        "value" : "3"
                      }, {
                        "name" : "报废存储",
                        "value" : "4"
                      } ]
                    },
                    "path" : "MomReservoirAreaId.MomReservoirArea_MomReservoirAreaType",
                    "originalId" : "bdf6e215-5fcb-419f-8a66-6b5c5876dc70",
                    "label" : "momReservoirArea_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType",
                    "bindingField" : "momReservoirAreaId_MomReservoirArea_MomReservoirAreaType",
                    "bindingPath" : "momReservoirAreaId.momReservoirArea_MomReservoirAreaType"
                  } ],
                  "primary" : "momReservoirAreaId",
                  "entities" : [ ],
                  "name" : "DGMOMGLLJJCKGLKQXX927b",
                  "displayName" : "库区信息"
                },
                "path" : "MomReservoirAreaId",
                "originalId" : "df3fb19c-c697-42bd-83c9-b22b8d287658",
                "label" : "momReservoirAreaId",
                "code" : "MomReservoirAreaId",
                "bindingField" : "momReservoirAreaId",
                "bindingPath" : "momReservoirAreaId"
              }, {
                "$type" : "ComplexField",
                "name" : "物料信息id",
                "id" : "a6a1fda7-63f0-43fc-bd9e-51d01705626a",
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
                    "name" : "物料信息id",
                    "id" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId",
                    "originalId" : "cc90cf0f-3662-484b-b794-ff9677b15c8e",
                    "label" : "momMaterialId",
                    "code" : "MomMaterialId",
                    "bindingField" : "momMaterialId",
                    "bindingPath" : "momMaterialId.momMaterialId"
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
                    "id" : "5508bc4e-ceba-4c47-8d99-55663cf35df0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialCode",
                    "originalId" : "5508bc4e-ceba-4c47-8d99-55663cf35df0",
                    "label" : "momMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialCode"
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
                    "id" : "8632c39a-a9e0-4b56-8868-ac316fb6873b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMaterialName",
                    "originalId" : "8632c39a-a9e0-4b56-8868-ac316fb6873b",
                    "label" : "momMaterialId_MomMaterialName",
                    "code" : "MomMaterialName",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMaterialName"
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
                    "id" : "c9263093-cab9-433c-8376-db090bc375fa",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomSpecifications",
                    "originalId" : "c9263093-cab9-433c-8376-db090bc375fa",
                    "label" : "momMaterialId_MomSpecifications",
                    "code" : "MomSpecifications",
                    "bindingField" : "momMaterialId_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momMaterialId.momMaterialId_MomSpecifications"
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
                    "id" : "439e1605-b682-41f1-9f41-262106c0aa75",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomMark",
                    "originalId" : "439e1605-b682-41f1-9f41-262106c0aa75",
                    "label" : "momMaterialId_MomMark",
                    "code" : "MomMark",
                    "bindingField" : "momMaterialId_MomMaterialId_MomMark",
                    "bindingPath" : "momMaterialId.momMaterialId_MomMark"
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
                    "id" : "e9b65fc3-c600-464e-8aa2-b2a05f2bddc2",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomPeriodValidity",
                    "originalId" : "e9b65fc3-c600-464e-8aa2-b2a05f2bddc2",
                    "label" : "momMaterialId_MomPeriodValidity",
                    "code" : "MomPeriodValidity",
                    "bindingField" : "momMaterialId_MomMaterialId_MomPeriodValidity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomPeriodValidity"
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
                    "id" : "5e1a3c32-d1a2-4a72-b41b-14547cf5a905",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUnit",
                    "originalId" : "5e1a3c32-d1a2-4a72-b41b-14547cf5a905",
                    "label" : "momMaterialId_MomUnit",
                    "code" : "MomUnit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomUnit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUnit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "数量",
                    "id" : "262680df-5e33-4c09-b932-83bebd918d5f",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomQuantity",
                    "originalId" : "262680df-5e33-4c09-b932-83bebd918d5f",
                    "label" : "momMaterialId_MomQuantity",
                    "code" : "MomQuantity",
                    "bindingField" : "momMaterialId_MomMaterialId_MomQuantity",
                    "bindingPath" : "momMaterialId.momMaterialId_MomQuantity"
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
                    "name" : "超期时间",
                    "id" : "903053aa-06e3-4b31-b724-1b3bedff5585",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOverdueTime",
                    "originalId" : "903053aa-06e3-4b31-b724-1b3bedff5585",
                    "label" : "momMaterialId_MomOverdueTime",
                    "code" : "MomOverdueTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomOverdueTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOverdueTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工号",
                    "id" : "fe45d6da-237d-440e-a467-f3eefad059f3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomJobNumber",
                    "originalId" : "fe45d6da-237d-440e-a467-f3eefad059f3",
                    "label" : "momMaterialId_MomJobNumber",
                    "code" : "MomJobNumber",
                    "bindingField" : "momMaterialId_MomMaterialId_MomJobNumber",
                    "bindingPath" : "momMaterialId.momMaterialId_MomJobNumber"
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
                    "id" : "74b63b68-be13-4fa4-943a-28babe60a149",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInspectionCode",
                    "originalId" : "74b63b68-be13-4fa4-943a-28babe60a149",
                    "label" : "momMaterialId_MomInspectionCode",
                    "code" : "MomInspectionCode",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInspectionCode",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInspectionCode"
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
                    "name" : "发放时间",
                    "id" : "525b59ff-d67e-4101-8dc9-72d4d80e4362",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomDistributionTime",
                    "originalId" : "525b59ff-d67e-4101-8dc9-72d4d80e4362",
                    "label" : "momMaterialId_MomDistributionTime",
                    "code" : "MomDistributionTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomDistributionTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomDistributionTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "库存上限",
                    "id" : "ba4ae2cf-5d6b-4dbd-84c1-8b26905e4eca",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryUpperLimit",
                    "originalId" : "ba4ae2cf-5d6b-4dbd-84c1-8b26905e4eca",
                    "label" : "momMaterialId_MomInventoryUpperLimit",
                    "code" : "MomInventoryUpperLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryUpperLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "库存下限",
                    "id" : "40034f83-c9ac-4005-9ee9-0842236181a4",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomInventoryLowerLimit",
                    "originalId" : "40034f83-c9ac-4005-9ee9-0842236181a4",
                    "label" : "momMaterialId_MomInventoryLowerLimit",
                    "code" : "MomInventoryLowerLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomInventoryLowerLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "标准烘焙时间",
                    "id" : "7599ae76-8bfe-45a2-8984-814a36055690",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTime",
                    "originalId" : "7599ae76-8bfe-45a2-8984-814a36055690",
                    "label" : "momMaterialId_MomStandardBakingTime",
                    "code" : "MomStandardBakingTime",
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTime",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "烘焙时间上限",
                    "id" : "55e59f0a-cb54-4c38-af56-e83ea5d64b38",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeUpperLimit",
                    "originalId" : "55e59f0a-cb54-4c38-af56-e83ea5d64b38",
                    "label" : "momMaterialId_MomBakingTimeUpperLimit",
                    "code" : "MomBakingTimeUpperLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeUpperLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeUpperLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "烘焙时间下限",
                    "id" : "4febb4d6-1af0-456d-883b-1307b0abf7ef",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomBakingTimeLowerLimit",
                    "originalId" : "4febb4d6-1af0-456d-883b-1307b0abf7ef",
                    "label" : "momMaterialId_MomBakingTimeLowerLimit",
                    "code" : "MomBakingTimeLowerLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomBakingTimeLowerLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomBakingTimeLowerLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "标准烘焙温度",
                    "id" : "51870a55-f3af-4330-b0c7-d77ddc6ae4a9",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomStandardBakingTemp",
                    "originalId" : "51870a55-f3af-4330-b0c7-d77ddc6ae4a9",
                    "label" : "momMaterialId_MomStandardBakingTemp",
                    "code" : "MomStandardBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomStandardBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomStandardBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "烘焙温度上限",
                    "id" : "ef42f115-e805-479a-b95c-154d5119ded7",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomUpperLimitOfBakingTemp",
                    "originalId" : "ef42f115-e805-479a-b95c-154d5119ded7",
                    "label" : "momMaterialId_MomUpperLimitOfBakingTemp",
                    "code" : "MomUpperLimitOfBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomUpperLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomUpperLimitOfBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "烘焙温度下限",
                    "id" : "b208408a-b5f3-4c8b-9a15-5dd93adebd40",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomLowerLimitOfBakingTemp",
                    "originalId" : "b208408a-b5f3-4c8b-9a15-5dd93adebd40",
                    "label" : "momMaterialId_MomLowerLimitOfBakingTemp",
                    "code" : "MomLowerLimitOfBakingTemp",
                    "bindingField" : "momMaterialId_MomMaterialId_MomLowerLimitOfBakingTemp",
                    "bindingPath" : "momMaterialId.momMaterialId_MomLowerLimitOfBakingTemp"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "常规最大烘焙次数",
                    "id" : "8552676f-510e-4526-91b9-888ff9db589e",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomRegularMaximumBakingTimes",
                    "originalId" : "8552676f-510e-4526-91b9-888ff9db589e",
                    "label" : "momMaterialId_MomRegularMaximumBakingTimes",
                    "code" : "MomRegularMaximumBakingTimes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomRegularMaximumBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomRegularMaximumBakingTimes"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "是否核电",
                    "id" : "5be1dfc2-2459-4c83-85db-882a6ba177f1",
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
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ]
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomIsNuclearPower",
                    "originalId" : "5be1dfc2-2459-4c83-85db-882a6ba177f1",
                    "label" : "momMaterialId_MomIsNuclearPower",
                    "code" : "MomIsNuclearPower",
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsNuclearPower",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsNuclearPower"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "核电最大烘焙次数",
                    "id" : "811514d2-8558-41f8-8a3e-811b199aa6f3",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNuclearPowerMaxBakingTimes",
                    "originalId" : "811514d2-8558-41f8-8a3e-811b199aa6f3",
                    "label" : "momMaterialId_MomNuclearPowerMaxBakingTimes",
                    "code" : "MomNuclearPowerMaxBakingTimes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNuclearPowerMaxBakingTimes"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "出库时长限制",
                    "id" : "ef935009-bf60-4dd6-b2ae-2d6eb45de579",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomOutboundTimeLimit",
                    "originalId" : "ef935009-bf60-4dd6-b2ae-2d6eb45de579",
                    "label" : "momMaterialId_MomOutboundTimeLimit",
                    "code" : "MomOutboundTimeLimit",
                    "bindingField" : "momMaterialId_MomMaterialId_MomOutboundTimeLimit",
                    "bindingPath" : "momMaterialId.momMaterialId_MomOutboundTimeLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "是否专用",
                    "id" : "2867dbc0-1972-4dca-9693-2c667bd1fdd3",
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
                        "name" : "否",
                        "value" : "0"
                      }, {
                        "name" : "是",
                        "value" : "1"
                      } ]
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomIsSpecialUse",
                    "originalId" : "2867dbc0-1972-4dca-9693-2c667bd1fdd3",
                    "label" : "momMaterialId_MomIsSpecialUse",
                    "code" : "MomIsSpecialUse",
                    "bindingField" : "momMaterialId_MomMaterialId_MomIsSpecialUse",
                    "bindingPath" : "momMaterialId.momMaterialId_MomIsSpecialUse"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "require" : false,
                    "name" : "备注",
                    "id" : "8d5de893-49df-484f-b20a-79a8017e7169",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomMaterialId.MomMaterialId_MomNotes",
                    "originalId" : "8d5de893-49df-484f-b20a-79a8017e7169",
                    "label" : "momMaterialId_MomNotes",
                    "code" : "MomNotes",
                    "bindingField" : "momMaterialId_MomMaterialId_MomNotes",
                    "bindingPath" : "momMaterialId.momMaterialId_MomNotes"
                  } ],
                  "primary" : "momMaterialId",
                  "entities" : [ ],
                  "name" : "DGMOMGLLJJCKGLJCSJWHCC90",
                  "displayName" : "基础数据维护"
                },
                "path" : "MomMaterialId",
                "originalId" : "a6a1fda7-63f0-43fc-bd9e-51d01705626a",
                "label" : "momMaterialId",
                "code" : "MomMaterialId",
                "bindingField" : "momMaterialId",
                "bindingPath" : "momMaterialId"
              }, {
                "$type" : "ComplexField",
                "name" : "货位id",
                "id" : "0e77b12e-3721-4539-851f-5cad5b89cdd2",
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
                    "name" : "货位id",
                    "id" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocationId",
                    "originalId" : "8b5b88a3-097c-4876-86df-ff20ca71c498",
                    "label" : "momGoodsAllocationId",
                    "code" : "MomGoodsAllocationId",
                    "bindingField" : "momGoodsAllocationId",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocationId"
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
                    "id" : "2d30db0a-8f00-4032-8891-b804b5d184fc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "2d30db0a-8f00-4032-8891-b804b5d184fc",
                    "label" : "momGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "require" : false,
                    "name" : "备注",
                    "id" : "a0238a1b-8203-43ef-8f70-d0aa9d661553",
                    "type" : {
                      "$type" : "TextType",
                      "length" : 0,
                      "name" : "Text",
                      "displayName" : "文本"
                    },
                    "path" : "MomGoodsAllocationId.MomGoodsAllocation_MomNotes",
                    "originalId" : "a0238a1b-8203-43ef-8f70-d0aa9d661553",
                    "label" : "momGoodsAllocation_MomNotes",
                    "code" : "MomNotes",
                    "bindingField" : "momGoodsAllocationId_MomGoodsAllocation_MomNotes",
                    "bindingPath" : "momGoodsAllocationId.momGoodsAllocation_MomNotes"
                  } ],
                  "primary" : "momGoodsAllocationId",
                  "entities" : [ ],
                  "name" : "DGMOMGLLJJCKGLHWXX8b5b",
                  "displayName" : "货位信息"
                },
                "path" : "MomGoodsAllocationId",
                "originalId" : "0e77b12e-3721-4539-851f-5cad5b89cdd2",
                "label" : "momGoodsAllocationId",
                "code" : "MomGoodsAllocationId",
                "bindingField" : "momGoodsAllocationId",
                "bindingPath" : "momGoodsAllocationId"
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
                "name" : "开始烘焙时间",
                "id" : "2b3780b7-f103-451b-9f5d-c01968d62ed2",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomStartBakingTime",
                "originalId" : "2b3780b7-f103-451b-9f5d-c01968d62ed2",
                "label" : "momStartBakingTime",
                "code" : "MomStartBakingTime",
                "bindingField" : "momStartBakingTime",
                "bindingPath" : "momStartBakingTime"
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
                "name" : "完成烘焙时间",
                "id" : "9c1c5a0c-ee89-4ae9-9920-8a9b4ab81f6f",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomEndBakingTime",
                "originalId" : "9c1c5a0c-ee89-4ae9-9920-8a9b4ab81f6f",
                "label" : "momEndBakingTime",
                "code" : "MomEndBakingTime",
                "bindingField" : "momEndBakingTime",
                "bindingPath" : "momEndBakingTime"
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
                "id" : "e2ae233b-49ee-402a-84e2-281d7199c2ca",
                "type" : {
                  "$type" : "StringType",
                  "length" : 255,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomInspectionCode",
                "originalId" : "e2ae233b-49ee-402a-84e2-281d7199c2ca",
                "label" : "momInspectionCode",
                "code" : "MomInspectionCode",
                "bindingField" : "momInspectionCode",
                "bindingPath" : "momInspectionCode"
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
                "id" : "33a3c183-1a1a-4ca2-b51f-7f838c9dd470",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "MomPeriodValidity",
                "originalId" : "33a3c183-1a1a-4ca2-b51f-7f838c9dd470",
                "label" : "momPeriodValidity",
                "code" : "MomPeriodValidity",
                "bindingField" : "momPeriodValidity",
                "bindingPath" : "momPeriodValidity"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "name" : "DGMOMGLLJJCKGLKCMX",
              "displayName" : "库存明细"
            },
            "label" : "dgmomglljjckglkcmxs",
            "code" : "DGMOMGLLJJCKGLKCMX"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/StartbakingTime_frm",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "StartbakingTime_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "StartbakingTime_state_machine",
          "name" : "开始烘焙时间_frm",
          "uri" : "44930674-fb7f-4d34-a62f-bbd8317f2b88",
          "code" : "StartbakingTime_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "库存明细",
          "fields" : [ ],
          "stateMachine" : "StartbakingTime_state_machine",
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
            "id" : "9ebf382b-3f70-4c80-b817-90879569847b",
            "code" : "buttonClick",
            "name" : "保存点击事件",
            "params" : [ {
              "name" : "startTime",
              "shownName" : "startTime",
              "value" : "{DATA~/#{basic-form-component}/momStartBakingTime}",
              "defaultValue" : null
            } ],
            "handlerName" : "buttonClick",
            "cmpId" : "0c972dd2-a1b1-42d7-ae4a-1c7bbcf7e4e3",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "d4a1fc17-deb6-42c4-845f-8625b4d364f3",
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
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "库存明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "2b3780b7-f103-451b-9f5d-c01968d62ed2",
            "fieldName" : "momStartBakingTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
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
                "class" : "f-page-layout",
                "style" : ""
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
                        "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'开始烘焙时间'}}</h4>"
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
                    "click" : "buttonClick",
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
              "isLikeCardContainer" : false,
              "inlineStyle" : null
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
                "id" : "momStartBakingTime_2b3780b7_affr",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "开始烘焙时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momStartBakingTime",
                  "field" : "2b3780b7-f103-451b-9f5d-c01968d62ed2",
                  "fullPath" : "MomStartBakingTime"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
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
                "path" : "momStartBakingTime",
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
                "labelAutoOverflow" : false,
                "updateOn" : "blur"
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
            "host" : "d4a1fc17-deb6-42c4-845f-8625b4d364f3",
            "handler" : "Close"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "0c972dd2-a1b1-42d7-ae4a-1c7bbcf7e4e3",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHJGL/bo-dgmomglhqyhjgl-front/metadata/components",
          "name" : "StartbakingTime_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "9ebf382b-3f70-4c80-b817-90879569847b",
            "handler" : "buttonClick"
          } ],
          "code" : "StartbakingTime_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHJGL.DGMOMGLHQYHJGL.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyhjgl-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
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
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "a025063e-2a57-49ca-9e26-ff3715c7b8cf",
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
                "id" : "9ebf382b-3f70-4c80-b817-90879569847b",
                "label" : "buttonClick",
                "name" : "保存点击事件",
                "handlerName" : "buttonClick",
                "params" : [ {
                  "name" : "startTime",
                  "shownName" : "startTime",
                  "value" : "{DATA~/#{basic-form-component}/momStartBakingTime}",
                  "defaultValue" : null
                } ],
                "cmpId" : "0c972dd2-a1b1-42d7-ae4a-1c7bbcf7e4e3",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "0c972dd2-a1b1-42d7-ae4a-1c7bbcf7e4e3",
                "label" : "StartbakingTime_frm_Controller",
                "name" : "开始烘焙时间_frm_Controller"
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
                "id" : "d4a1fc17-deb6-42c4-845f-8625b4d364f3",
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
        "enableServerSideChangeDetection" : true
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