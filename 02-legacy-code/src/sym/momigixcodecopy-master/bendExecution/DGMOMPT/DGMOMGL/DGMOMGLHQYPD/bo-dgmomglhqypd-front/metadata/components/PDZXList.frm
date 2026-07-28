{
  "Header" : {
    "Code" : "PDZXList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
    "CertId" : null,
    "Name" : "盘点执行列表",
    "FileName" : "PDZXList.frm",
    "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c",
    "Language" : null,
    "Extendable" : false,
    "ID" : "3775cbf6-0c02-4d8d-bf51-79d31649190b",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "e515acec-3aba-45a8-a75c-57d23a0b3f4c",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
      "Code" : "PDZXList.frm",
      "Name" : "PDZXList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "3775cbf6-0c02-4d8d-bf51-79d31649190b",
    "Contents" : {
      "module" : {
        "id" : "PDZXList",
        "code" : "PDZXList",
        "name" : "盘点执行列表",
        "caption" : "盘点执行列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-11-28T07:07:09.874Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "5615bf19-f6d9-45eb-b9b2-575bce99eab5",
          "eapiCode" : "PDZXList_frm",
          "eapiName" : "盘点执行列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "name" : "盘点执行列表_frm",
          "id" : "bb2b90d3-a084-4ede-877a-1809f910072c",
          "sourceType" : "vo",
          "variables" : [ ],
          "code" : "PDZXList_frm",
          "entities" : [ {
            "name" : "盘点任务",
            "id" : "be3311c7-59ef-43eb-8c75-d6a4e5170dfe",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "multiLanguage" : false,
                "name" : "主键",
                "id" : "6a7a8b67-6d7a-4c4b-aa77-b1c408f4d91a",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "originalId" : "6a7a8b67-6d7a-4c4b-aa77-b1c408f4d91a",
                "code" : "ID",
                "label" : "id",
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
                "require" : false,
                "multiLanguage" : false,
                "name" : "版本",
                "id" : "bca1a93a-4615-4424-88c8-8bc9bcf386ea",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "originalId" : "bca1a93a-4615-4424-88c8-8bc9bcf386ea",
                "code" : "Version",
                "label" : "version",
                "bindingField" : "version",
                "bindingPath" : "version"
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
                "id" : "50162d97-e836-44c0-935a-62560fb2beff",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomTaskCode",
                "originalId" : "50162d97-e836-44c0-935a-62560fb2beff",
                "code" : "MomTaskCode",
                "label" : "momTaskCode",
                "bindingField" : "momTaskCode",
                "bindingPath" : "momTaskCode"
              }, {
                "$type" : "ComplexField",
                "name" : "盘点仓库",
                "id" : "0aec5ecc-1838-470f-b06c-a06ab23fca84",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "盘点仓库",
                    "id" : "fd34ae99-6fa2-4891-8111-4e4511852644",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId",
                    "originalId" : "fd34ae99-6fa2-4891-8111-4e4511852644",
                    "code" : "MomWareHouseId",
                    "label" : "momWareHouseId",
                    "bindingField" : "momWareHouseId",
                    "bindingPath" : "momWareHouseId.momWareHouseId"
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
                    "id" : "6d3c8d4f-9c95-4719-b602-4d738e9bcfc0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_ID",
                    "originalId" : "6d3c8d4f-9c95-4719-b602-4d738e9bcfc0",
                    "code" : "ID",
                    "label" : "momWareHouseId_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "仓库名称",
                    "id" : "caba66a1-ec68-4b00-94aa-f2466550815a",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseName",
                    "originalId" : "caba66a1-ec68-4b00-94aa-f2466550815a",
                    "code" : "MomWarehouseName",
                    "label" : "momWareHouseId_MomWarehouseName",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "仓库编码",
                    "id" : "262dd618-4c9c-4962-b42b-02777e0f3f1a",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseCode",
                    "originalId" : "262dd618-4c9c-4962-b42b-02777e0f3f1a",
                    "code" : "MomWarehouseCode",
                    "label" : "momWareHouseId_MomWarehouseCode",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseCode",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "仓库负责人",
                    "id" : "6ba060b6-9ebd-4e01-9d26-442cb1edefc0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead",
                    "originalId" : "6ba060b6-9ebd-4e01-9d26-442cb1edefc0",
                    "code" : "MomWarehouseHead",
                    "label" : "momWareHouseId_MomWarehouseHead",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "所属工厂",
                    "id" : "3ec14076-302d-4b23-b587-6fc45dd3eed2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory",
                    "originalId" : "3ec14076-302d-4b23-b587-6fc45dd3eed2",
                    "code" : "MomAffiliatedFactory",
                    "label" : "momWareHouseId_MomAffiliatedFactory",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "ID",
                    "id" : "768175f7-a3f4-41a0-83c0-bf8086d85fd4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_ID",
                    "originalId" : "768175f7-a3f4-41a0-83c0-bf8086d85fd4",
                    "code" : "ID(MomWarehouseHead)",
                    "label" : "momWareHouseId_MomWarehouseHead_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "名称",
                    "id" : "79a1416a-766b-4685-852e-4aa604ca28c9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_Name",
                    "originalId" : "79a1416a-766b-4685-852e-4aa604ca28c9",
                    "code" : "Name(MomWarehouseHead)",
                    "label" : "momWareHouseId_MomWarehouseHead_Name",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead_Name",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead_Name"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "数据所属车间",
                    "id" : "f25e25e1-34b0-4686-8793-f3c0935d7e0f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_Workshopld",
                    "originalId" : "f25e25e1-34b0-4686-8793-f3c0935d7e0f",
                    "code" : "Workshopld",
                    "label" : "momWareHouseId_Workshopld",
                    "bindingField" : "momWareHouseId_MomWareHouseId_Workshopld",
                    "bindingPath" : "momWareHouseId.momWareHouseId_Workshopld"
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
                    "id" : "5a090338-0fd1-47bc-bad1-7c31feebe052",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_ID",
                    "originalId" : "5a090338-0fd1-47bc-bad1-7c31feebe052",
                    "code" : "ID(MomAffiliatedFactory)",
                    "label" : "momWareHouseId_MomAffiliatedFactory_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工厂名称",
                    "id" : "040ff8eb-34bb-4ad4-a9b2-5d85a7275f0e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "originalId" : "040ff8eb-34bb-4ad4-a9b2-5d85a7275f0e",
                    "code" : "MomFactoryName(MomAffiliatedFactory)",
                    "label" : "momWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory_MomFactoryName"
                  } ],
                  "primary" : "momWareHouseId",
                  "entities" : [ ],
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXXFd34"
                },
                "path" : "MomWareHouseId",
                "originalId" : "0aec5ecc-1838-470f-b06c-a06ab23fca84",
                "code" : "MomWareHouseId",
                "label" : "momWareHouseId",
                "bindingField" : "momWareHouseId",
                "bindingPath" : "momWareHouseId"
              }, {
                "$type" : "ComplexField",
                "name" : "盘点库区",
                "id" : "3bff4acd-9ea2-4d23-92a7-f8c763c78682",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "盘点库区",
                    "id" : "af847124-3b27-4515-a8b9-a5e1dd729269",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea",
                    "code" : "MomReservoirArea",
                    "label" : "momReservoirArea",
                    "originalId" : "af847124-3b27-4515-a8b9-a5e1dd729269",
                    "bindingField" : "momReservoirArea",
                    "bindingPath" : "momReservoirArea.momReservoirArea"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "78279618-9cec-4c41-86ec-607a616a4715",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_ID",
                    "code" : "ID",
                    "label" : "momReservoirArea_ID",
                    "originalId" : "78279618-9cec-4c41-86ec-607a616a4715",
                    "bindingField" : "momReservoirArea_MomReservoirArea_ID",
                    "bindingPath" : "momReservoirArea.momReservoirArea_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库区编码",
                    "id" : "f4465a5d-717e-4ca0-8f68-43d546409994",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "label" : "momReservoirArea_MomReservoirAreaCode",
                    "originalId" : "f4465a5d-717e-4ca0-8f68-43d546409994",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaCode",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库区名称",
                    "id" : "d9798571-9e99-43cc-9632-919986262bfb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "label" : "momReservoirArea_MomReservoirAreaName",
                    "originalId" : "d9798571-9e99-43cc-9632-919986262bfb",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库区类型",
                    "id" : "b320fccb-6078-4b91-af54-c07ba9543201",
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
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
                    "code" : "MomReservoirAreaType",
                    "label" : "momReservoirArea_MomReservoirAreaType",
                    "originalId" : "b320fccb-6078-4b91-af54-c07ba9543201",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomReservoirAreaType",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomReservoirAreaType"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "所属作业组",
                    "id" : "6e598822-8f78-4ca8-aae0-3c36245710ce",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup",
                    "code" : "MomAssignmentGroup",
                    "label" : "momReservoirArea_MomAssignmentGroup",
                    "originalId" : "6e598822-8f78-4ca8-aae0-3c36245710ce",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "69864d28-b796-4f61-8593-fd5f6e88c95c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_ID",
                    "code" : "ID(MomWarehouseName)",
                    "label" : "momReservoirArea_MomWarehouseName_ID",
                    "originalId" : "69864d28-b796-4f61-8593-fd5f6e88c95c",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_ID",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "仓库名称",
                    "id" : "1d674055-1d75-4bbe-9ee9-67c8b885e1b5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_MomWarehouseName",
                    "code" : "MomWarehouseName(MomWarehouseName)",
                    "label" : "momReservoirArea_MomWarehouseName_MomWarehouseName",
                    "originalId" : "1d674055-1d75-4bbe-9ee9-67c8b885e1b5",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomWarehouseName_MomWarehouseName",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomWarehouseName_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "4bfcacdb-caab-4e41-970d-0161a9b5dc91",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_ID",
                    "code" : "ID(MomAssignmentGroup)",
                    "label" : "momReservoirArea_MomAssignmentGroup_ID",
                    "originalId" : "4bfcacdb-caab-4e41-970d-0161a9b5dc91",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_ID",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "班组名称",
                    "id" : "73ad81f6-91fa-424e-8453-bde44ab66fa9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_MomTeamName",
                    "code" : "MomTeamName(MomAssignmentGroup)",
                    "label" : "momReservoirArea_MomAssignmentGroup_MomTeamName",
                    "originalId" : "73ad81f6-91fa-424e-8453-bde44ab66fa9",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_MomTeamName",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_MomTeamName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momReservoirArea",
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXXAf84"
                },
                "path" : "MomReservoirArea",
                "originalId" : "3bff4acd-9ea2-4d23-92a7-f8c763c78682",
                "code" : "MomReservoirArea",
                "label" : "momReservoirArea",
                "bindingField" : "momReservoirArea",
                "bindingPath" : "momReservoirArea"
              }, {
                "$type" : "ComplexField",
                "name" : "库存明细id（已弃用）",
                "id" : "fad9bc41-338a-409c-8fa2-d5034b0bfcf1",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库存明细id（已弃用）",
                    "id" : "119acb36-80be-4e57-a13c-45521a3cec4f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId",
                    "originalId" : "119acb36-80be-4e57-a13c-45521a3cec4f",
                    "code" : "MomInventoryDetailsId",
                    "label" : "momInventoryDetailsId",
                    "bindingField" : "momInventoryDetailsId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId"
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
                    "id" : "0bd37338-8493-4f55-a9f3-72edf7b3c82c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                    "originalId" : "0bd37338-8493-4f55-a9f3-72edf7b3c82c",
                    "code" : "ID",
                    "label" : "momInventoryDetailsId_ID",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_ID",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "出入库明细id",
                    "id" : "a88872ba-ba86-41a8-9001-63f483fdde83",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomlnOrOutBoundId",
                    "originalId" : "a88872ba-ba86-41a8-9001-63f483fdde83",
                    "code" : "MomlnOrOutBoundId",
                    "label" : "momInventoryDetailsId_MomlnOrOutBoundId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomlnOrOutBoundId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomlnOrOutBoundId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "可用库存",
                    "id" : "a88718a8-1f51-4888-b758-8328bed880d2",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                    "originalId" : "a88718a8-1f51-4888-b758-8328bed880d2",
                    "code" : "MomAvailableStock",
                    "label" : "momInventoryDetailsId_MomAvailableStock",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomAvailableStock",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomAvailableStock"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "待出库数量",
                    "id" : "bb909344-2a0c-413e-b837-c7bd407b06d6",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                    "originalId" : "bb909344-2a0c-413e-b837-c7bd407b06d6",
                    "code" : "MomOutBoundQuantity",
                    "label" : "momInventoryDetailsId_MomOutBoundQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomOutBoundQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomOutBoundQuantity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "实物库存",
                    "id" : "a4565fdf-6768-4a9a-a26f-10ef728dff51",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                    "originalId" : "a4565fdf-6768-4a9a-a26f-10ef728dff51",
                    "code" : "MomPhysicallnventory",
                    "label" : "momInventoryDetailsId_MomPhysicallnventory",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "可领用库存",
                    "id" : "37495035-428f-4c5d-8ad5-f47d114b8968",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                    "originalId" : "37495035-428f-4c5d-8ad5-f47d114b8968",
                    "code" : "MomCollectibleQuantity",
                    "label" : "momInventoryDetailsId_MomCollectibleQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomCollectibleQuantity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "仓库id",
                    "id" : "f913984f-e5d6-402f-9890-7354e188aa1b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
                    "originalId" : "f913984f-e5d6-402f-9890-7354e188aa1b",
                    "code" : "MomWarehouseId",
                    "label" : "momInventoryDetailsId_MomWarehouseId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouseId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouseId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库区id",
                    "id" : "2373d832-0eec-466a-a46a-bd95193a64be",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
                    "originalId" : "2373d832-0eec-466a-a46a-bd95193a64be",
                    "code" : "MomReservoirAreaId",
                    "label" : "momInventoryDetailsId_MomReservoirAreaId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "物料信息id",
                    "id" : "b3a6cf49-2fa9-4a45-b35c-243cb825525a",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
                    "originalId" : "b3a6cf49-2fa9-4a45-b35c-243cb825525a",
                    "code" : "MomMaterialId",
                    "label" : "momInventoryDetailsId_MomMaterialId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "货位id",
                    "id" : "a039625f-4d7e-4487-9efe-13ff5d506215",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
                    "originalId" : "a039625f-4d7e-4487-9efe-13ff5d506215",
                    "code" : "MomGoodsAllocationId",
                    "label" : "momInventoryDetailsId_MomGoodsAllocationId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocationId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocationId"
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
                    "name" : "开始烘焙时间",
                    "id" : "65303cdb-03c5-4240-aede-d5baf21ebdeb",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
                    "originalId" : "65303cdb-03c5-4240-aede-d5baf21ebdeb",
                    "code" : "MomStartBakingTime",
                    "label" : "momInventoryDetailsId_MomStartBakingTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomStartBakingTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomStartBakingTime"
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
                    "name" : "完成烘焙时间",
                    "id" : "1f92dcb1-4516-4038-90bb-964a921c5cf9",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
                    "originalId" : "1f92dcb1-4516-4038-90bb-964a921c5cf9",
                    "code" : "MomEndBakingTime",
                    "label" : "momInventoryDetailsId_MomEndBakingTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomEndBakingTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomEndBakingTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "仓库名称",
                    "id" : "0989a6c6-5b60-466f-b9ba-fff5520a1fad",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "originalId" : "0989a6c6-5b60-466f-b9ba-fff5520a1fad",
                    "code" : "MomWarehouseName(MomWarehouseId)",
                    "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "仓库编码",
                    "id" : "f339ff2b-0c87-4971-b1b9-e5796c4ab5bc",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "originalId" : "f339ff2b-0c87-4971-b1b9-e5796c4ab5bc",
                    "code" : "MomWarehouseCode(MomWarehouseId)",
                    "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "物料编码",
                    "id" : "89813ab7-b0dd-48eb-9369-0be233b7c715",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "originalId" : "89813ab7-b0dd-48eb-9369-0be233b7c715",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "物料名称",
                    "id" : "84ba5dc4-d1d1-4e1d-82ba-4abd4fb440c4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "originalId" : "84ba5dc4-d1d1-4e1d-82ba-4abd4fb440c4",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "规格",
                    "id" : "6af6d71b-3d7e-4f09-8d46-1113cd3b9850",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "originalId" : "6af6d71b-3d7e-4f09-8d46-1113cd3b9850",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "牌号",
                    "id" : "eb51654a-f2ac-4401-ab87-6ba17492fc68",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                    "originalId" : "eb51654a-f2ac-4401-ab87-6ba17492fc68",
                    "code" : "MomMark(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark"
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
                    "name" : "有效期",
                    "id" : "129bb8f1-78b2-4374-9a5f-e622efa0f6c0",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "originalId" : "129bb8f1-78b2-4374-9a5f-e622efa0f6c0",
                    "code" : "MomPeriodValidity(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomPeriodValidity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "单位",
                    "id" : "0508eb93-3303-41c5-86e7-3d7dea104dcd",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
                    "originalId" : "0508eb93-3303-41c5-86e7-3d7dea104dcd",
                    "code" : "MomUnit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomUnit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomUnit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomUnit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "数量",
                    "id" : "56f91684-7d8c-4682-a512-cc6fcc8d88f0",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
                    "originalId" : "56f91684-7d8c-4682-a512-cc6fcc8d88f0",
                    "code" : "MomQuantity(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomQuantity"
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
                    "name" : "超期时间",
                    "id" : "9c815714-0d86-4a5e-b300-d618edbabe72",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "originalId" : "9c815714-0d86-4a5e-b300-d618edbabe72",
                    "code" : "MomOverdueTime(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomOverdueTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工号",
                    "id" : "6ae2726f-0a07-4f59-b3cd-cd366b0f368a",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "originalId" : "6ae2726f-0a07-4f59-b3cd-cd366b0f368a",
                    "code" : "MomJobNumber(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomJobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "检验编码",
                    "id" : "717e7e2a-35a4-4107-a099-0708b3a5684b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "originalId" : "717e7e2a-35a4-4107-a099-0708b3a5684b",
                    "code" : "MomInspectionCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInspectionCode"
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
                    "name" : "发放时间",
                    "id" : "42e008a2-ebd4-4b17-8367-84dae8b47263",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "originalId" : "42e008a2-ebd4-4b17-8367-84dae8b47263",
                    "code" : "MomDistributionTime(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomDistributionTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库存上限",
                    "id" : "5cdb6840-2548-4f90-bff1-90d5e02bfdc5",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "originalId" : "5cdb6840-2548-4f90-bff1-90d5e02bfdc5",
                    "code" : "MomInventoryUpperLimit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "库存下限",
                    "id" : "957617dc-4e85-4021-adc5-1ea72736378f",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "originalId" : "957617dc-4e85-4021-adc5-1ea72736378f",
                    "code" : "MomInventoryLowerLimit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "货位",
                    "id" : "aeca1cdd-f08c-476d-8b69-fa437c0a9d53",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "aeca1cdd-f08c-476d-8b69-fa437c0a9d53",
                    "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                    "label" : "momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation"
                  } ],
                  "primary" : "momInventoryDetailsId",
                  "entities" : [ ],
                  "displayName" : "库存明细",
                  "name" : "DGMOMGLLJJCKGLKCMX119a"
                },
                "path" : "MomInventoryDetailsId",
                "originalId" : "fad9bc41-338a-409c-8fa2-d5034b0bfcf1",
                "code" : "MomInventoryDetailsId",
                "label" : "momInventoryDetailsId",
                "bindingField" : "momInventoryDetailsId",
                "bindingPath" : "momInventoryDetailsId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "指定人员id",
                "id" : "85c4d340-b545-416c-bb7f-38f7c40e14ef",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 4000,
                  "name" : "String"
                },
                "path" : "MomDesignatedPeopleId",
                "originalId" : "85c4d340-b545-416c-bb7f-38f7c40e14ef",
                "code" : "MomDesignatedPeopleId",
                "label" : "momDesignatedPeopleId",
                "bindingField" : "momDesignatedPeopleId",
                "bindingPath" : "momDesignatedPeopleId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "盘点状态",
                "id" : "1dcc5060-d422-4943-b470-4191be47f71f",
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
                    "name" : "未盘点",
                    "value" : "0"
                  }, {
                    "name" : "盘点中",
                    "value" : "1"
                  }, {
                    "name" : "已完成",
                    "value" : "2"
                  }, {
                    "name" : "提交待审核",
                    "value" : "3"
                  } ]
                },
                "path" : "MomInventoryState",
                "originalId" : "1dcc5060-d422-4943-b470-4191be47f71f",
                "code" : "MomInventoryState",
                "label" : "momInventoryState",
                "bindingField" : "momInventoryState",
                "bindingPath" : "momInventoryState"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "17d9043e-278f-469e-ba55-dfb44c97a4f7",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo17d9",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "创建人",
                    "id" : "17d9043e-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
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
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "创建时间",
                    "id" : "17d9043e-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "最后修改人",
                    "id" : "17d9043e-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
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
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "最后修改时间",
                    "id" : "17d9043e-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "originalId" : "17d9043e-278f-469e-ba55-dfb44c97a4f7",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "数据状态（0：有效 1：无效）",
                "id" : "83d7f5d7-a336-4ca0-89af-9fd9bb85d6fe",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "originalId" : "83d7f5d7-a336-4ca0-89af-9fd9bb85d6fe",
                "code" : "MomDataState",
                "label" : "momDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "指定人员名称",
                "id" : "45e5a717-a811-42e4-ba6b-d06c47a951a8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 4000,
                  "name" : "String"
                },
                "path" : "MomDesignatedPeopleName",
                "originalId" : "45e5a717-a811-42e4-ba6b-d06c47a951a8",
                "code" : "MomDesignatedPeopleName",
                "label" : "momDesignatedPeopleName",
                "bindingField" : "momDesignatedPeopleName",
                "bindingPath" : "momDesignatedPeopleName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "multiLanguage" : false,
                "name" : "盘点进度",
                "id" : "8c3f8004-5115-4cd2-a082-448788c513cd",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomWareProcess",
                "originalId" : "8c3f8004-5115-4cd2-a082-448788c513cd",
                "code" : "MomWareProcess",
                "label" : "momWareProcess",
                "bindingField" : "momWareProcess",
                "bindingPath" : "momWareProcess"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "盘点任务明细",
                "id" : "963519ab-18a4-48cf-82da-845f5b43119a",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "name" : "主键",
                    "id" : "1574c763-4b2d-4a04-bcf1-f2d347559a5e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ID",
                    "originalId" : "1574c763-4b2d-4a04-bcf1-f2d347559a5e",
                    "code" : "ID",
                    "label" : "id",
                    "bindingField" : "id",
                    "bindingPath" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "multiLanguage" : false,
                    "name" : "上级对象主键",
                    "id" : "adf5ae9b-363d-4e5c-a193-c8d3d6658cbe",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ParentID",
                    "originalId" : "adf5ae9b-363d-4e5c-a193-c8d3d6658cbe",
                    "code" : "ParentID",
                    "label" : "parentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "库存明细id",
                    "id" : "7b32806d-a3e9-4f13-904c-27c5f87ea358",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "库存明细id",
                        "id" : "bd64429c-b208-459c-a702-d5b2bd1edb86",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId",
                        "originalId" : "bd64429c-b208-459c-a702-d5b2bd1edb86",
                        "code" : "MomInventoryDetailsId",
                        "label" : "momInventoryDetailsId",
                        "bindingField" : "momInventoryDetailsId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId"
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
                        "id" : "d7624e7b-e00c-4aa4-8a3f-cd3581bd8753",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                        "originalId" : "d7624e7b-e00c-4aa4-8a3f-cd3581bd8753",
                        "code" : "ID",
                        "label" : "momInventoryDetailsId_ID",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_ID",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "可用库存",
                        "id" : "eb02d856-4032-4a7e-8a79-ede10f49c3df",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "length" : 18,
                          "name" : "Number",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                        "originalId" : "eb02d856-4032-4a7e-8a79-ede10f49c3df",
                        "code" : "MomAvailableStock",
                        "label" : "momInventoryDetailsId_MomAvailableStock",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomAvailableStock",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomAvailableStock"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "待出库数量",
                        "id" : "e5997b53-da1f-4a74-beaf-f61b47fe32f5",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "length" : 18,
                          "name" : "Number",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                        "originalId" : "e5997b53-da1f-4a74-beaf-f61b47fe32f5",
                        "code" : "MomOutBoundQuantity",
                        "label" : "momInventoryDetailsId_MomOutBoundQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomOutBoundQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomOutBoundQuantity"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "实物库存",
                        "id" : "f69ec5f6-0086-4954-b75c-021ff44bd760",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "length" : 18,
                          "name" : "Number",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                        "originalId" : "f69ec5f6-0086-4954-b75c-021ff44bd760",
                        "code" : "MomPhysicallnventory",
                        "label" : "momInventoryDetailsId_MomPhysicallnventory",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "可领用库存",
                        "id" : "4c1455ff-4add-481f-a759-99e83696fd78",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "length" : 18,
                          "name" : "Number",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                        "originalId" : "4c1455ff-4add-481f-a759-99e83696fd78",
                        "code" : "MomCollectibleQuantity",
                        "label" : "momInventoryDetailsId_MomCollectibleQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomCollectibleQuantity"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "仓库id",
                        "id" : "5f5b7dbd-2477-4299-9e1a-adb8d9bd3776",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
                        "originalId" : "5f5b7dbd-2477-4299-9e1a-adb8d9bd3776",
                        "code" : "MomWarehouseId",
                        "label" : "momInventoryDetailsId_MomWarehouseId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouseId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouseId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "库区id",
                        "id" : "3f2947ce-7857-42b8-bd8c-c6a14c509c1c",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
                        "originalId" : "3f2947ce-7857-42b8-bd8c-c6a14c509c1c",
                        "code" : "MomReservoirAreaId",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "物料信息id",
                        "id" : "c016dfa1-3e70-4810-a072-a7d44b8ae45c",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
                        "originalId" : "c016dfa1-3e70-4810-a072-a7d44b8ae45c",
                        "code" : "MomMaterialId",
                        "label" : "momInventoryDetailsId_MomMaterialId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "货位id",
                        "id" : "15dc9ea9-cac2-49ac-ac60-978c197fe625",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
                        "originalId" : "15dc9ea9-cac2-49ac-ac60-978c197fe625",
                        "code" : "MomGoodsAllocationId",
                        "label" : "momInventoryDetailsId_MomGoodsAllocationId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocationId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocationId"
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
                        "name" : "开始烘焙时间",
                        "id" : "b73bbdea-94e3-461c-b450-66c5859d6699",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
                        "originalId" : "b73bbdea-94e3-461c-b450-66c5859d6699",
                        "code" : "MomStartBakingTime",
                        "label" : "momInventoryDetailsId_MomStartBakingTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomStartBakingTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomStartBakingTime"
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
                        "name" : "完成烘焙时间",
                        "id" : "4505fc47-eb07-4cae-b18d-4946439fe0aa",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
                        "originalId" : "4505fc47-eb07-4cae-b18d-4946439fe0aa",
                        "code" : "MomEndBakingTime",
                        "label" : "momInventoryDetailsId_MomEndBakingTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomEndBakingTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomEndBakingTime"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "检验编码",
                        "id" : "fd88ac9d-ba4f-482c-a6d4-86faf2bfe1f1",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode",
                        "originalId" : "fd88ac9d-ba4f-482c-a6d4-86faf2bfe1f1",
                        "code" : "MomInspectionCode",
                        "label" : "momInventoryDetailsId_MomInspectionCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode"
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
                        "name" : "有效期",
                        "id" : "f2494118-0bb9-458f-9c3c-a96afb96fe9d",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity",
                        "originalId" : "f2494118-0bb9-458f-9c3c-a96afb96fe9d",
                        "code" : "MomPeriodValidity",
                        "label" : "momInventoryDetailsId_MomPeriodValidity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "仓库名称",
                        "id" : "2564a2a4-879d-410c-a9d6-cef7fb04f9a2",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 100,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "originalId" : "2564a2a4-879d-410c-a9d6-cef7fb04f9a2",
                        "code" : "MomWarehouseName(MomWarehouseId)",
                        "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "仓库编码",
                        "id" : "95c00d00-0a9b-494a-9616-3a6f8be199b5",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 30,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "originalId" : "95c00d00-0a9b-494a-9616-3a6f8be199b5",
                        "code" : "MomWarehouseCode(MomWarehouseId)",
                        "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseCode"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "物料编码",
                        "id" : "c953281e-089d-4b6d-b014-36157eeebf19",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "originalId" : "c953281e-089d-4b6d-b014-36157eeebf19",
                        "code" : "MomMaterialCode(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "物料名称",
                        "id" : "ab1b42a9-feed-4edd-8a17-590297e2b638",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "originalId" : "ab1b42a9-feed-4edd-8a17-590297e2b638",
                        "code" : "MomMaterialName(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "规格",
                        "id" : "b3339d3b-1c35-4cf9-9e76-669cb886ff72",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "originalId" : "b3339d3b-1c35-4cf9-9e76-669cb886ff72",
                        "code" : "MomSpecifications(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "牌号",
                        "id" : "70c97c0c-2063-48e2-bfa7-7a5bba8e3c0e",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                        "originalId" : "70c97c0c-2063-48e2-bfa7-7a5bba8e3c0e",
                        "code" : "MomMark(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMark",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark"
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
                        "name" : "有效期",
                        "id" : "ac673782-df27-47d4-a67e-5273282f9a21",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "originalId" : "ac673782-df27-47d4-a67e-5273282f9a21",
                        "code" : "MomPeriodValidity(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomPeriodValidity"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "单位",
                        "id" : "bc278c93-6c57-41c9-8330-770ec08e02c6",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
                        "originalId" : "bc278c93-6c57-41c9-8330-770ec08e02c6",
                        "code" : "MomUnit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomUnit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomUnit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomUnit"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "数量",
                        "id" : "3d48b2a1-62e1-4eb8-80aa-ad9e5bc5a41d",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "length" : 0,
                          "name" : "Number",
                          "precision" : 0
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
                        "originalId" : "3d48b2a1-62e1-4eb8-80aa-ad9e5bc5a41d",
                        "code" : "MomQuantity(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomQuantity"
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
                        "name" : "超期时间",
                        "id" : "df8016b8-02d6-4541-adff-cfb1d157a139",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "originalId" : "df8016b8-02d6-4541-adff-cfb1d157a139",
                        "code" : "MomOverdueTime(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomOverdueTime"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "工号",
                        "id" : "469cfb32-83b2-4ee3-b1ab-f2899a0d04bc",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "originalId" : "469cfb32-83b2-4ee3-b1ab-f2899a0d04bc",
                        "code" : "MomJobNumber(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomJobNumber"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "检验编码",
                        "id" : "a82f3a8c-0af8-45b6-8620-73d2d51d2fe1",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "originalId" : "a82f3a8c-0af8-45b6-8620-73d2d51d2fe1",
                        "code" : "MomInspectionCode(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInspectionCode"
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
                        "name" : "发放时间",
                        "id" : "4c7bb803-94ac-41e0-bfaf-3f7022a2e913",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "originalId" : "4c7bb803-94ac-41e0-bfaf-3f7022a2e913",
                        "code" : "MomDistributionTime(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomDistributionTime"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "库存上限",
                        "id" : "4bc11205-7d30-4683-9787-b5f888f5211b",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "length" : 0,
                          "name" : "Number",
                          "precision" : 0
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "originalId" : "4bc11205-7d30-4683-9787-b5f888f5211b",
                        "code" : "MomInventoryUpperLimit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "库存下限",
                        "id" : "6bebeeef-68ac-4562-979d-62149b8cd450",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "length" : 0,
                          "name" : "Number",
                          "precision" : 0
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "originalId" : "6bebeeef-68ac-4562-979d-62149b8cd450",
                        "code" : "MomInventoryLowerLimit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "货位",
                        "id" : "cb443c03-0a00-43e5-99cd-eae87abcdff0",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "originalId" : "cb443c03-0a00-43e5-99cd-eae87abcdff0",
                        "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                        "label" : "momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "库区名称",
                        "id" : "30b71211-bd13-4202-a6e7-a51742d69959",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName(MomReservoirAreaId)",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                        "originalId" : "30b71211-bd13-4202-a6e7-a51742d69959",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "库区类型",
                        "id" : "95f8fc65-a789-45cd-ba32-a2df0d8a627e",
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
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType(MomReservoirAreaId)",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType",
                        "originalId" : "95f8fc65-a789-45cd-ba32-a2df0d8a627e",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "库区编码",
                        "id" : "5f9542d1-d8a6-49ad-8203-13ac5e1672b6",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 30,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode(MomReservoirAreaId)",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "originalId" : "5f9542d1-d8a6-49ad-8203-13ac5e1672b6",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode"
                      } ],
                      "primary" : "momInventoryDetailsId",
                      "entities" : [ ],
                      "displayName" : "库存明细",
                      "name" : "DGMOMGLLJJCKGLKCMXBd64"
                    },
                    "path" : "MomInventoryDetailsId",
                    "originalId" : "7b32806d-a3e9-4f13-904c-27c5f87ea358",
                    "code" : "MomInventoryDetailsId",
                    "label" : "momInventoryDetailsId",
                    "bindingField" : "momInventoryDetailsId",
                    "bindingPath" : "momInventoryDetailsId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "盘点数量",
                    "id" : "bdfa864e-d4f9-4547-97be-176df66756ba",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomInventoryNumber",
                    "originalId" : "bdfa864e-d4f9-4547-97be-176df66756ba",
                    "code" : "MomInventoryNumber",
                    "label" : "momInventoryNumber",
                    "bindingField" : "momInventoryNumber",
                    "bindingPath" : "momInventoryNumber"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "操作人员",
                    "id" : "add6cbf5-9ef9-49c3-a69c-34213591a2cb",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "操作人员",
                        "id" : "2ad34c58-c381-4670-a19a-f9a7f5625cd2",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId",
                        "originalId" : "2ad34c58-c381-4670-a19a-f9a7f5625cd2",
                        "code" : "MomEmployeeId",
                        "label" : "momEmployeeId",
                        "bindingField" : "momEmployeeId",
                        "bindingPath" : "momEmployeeId.momEmployeeId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "ID",
                        "id" : "8115627c-cb01-4649-8e08-5916725086e5",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_ID",
                        "originalId" : "8115627c-cb01-4649-8e08-5916725086e5",
                        "code" : "ID",
                        "label" : "momEmployeeId_ID",
                        "bindingField" : "momEmployeeId_MomEmployeeId_ID",
                        "bindingPath" : "momEmployeeId.momEmployeeId_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "编号",
                        "id" : "7e305144-1ffa-4921-ac96-765ba636c5e9",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_Code",
                        "originalId" : "7e305144-1ffa-4921-ac96-765ba636c5e9",
                        "code" : "Code",
                        "label" : "momEmployeeId_Code",
                        "bindingField" : "momEmployeeId_MomEmployeeId_Code",
                        "bindingPath" : "momEmployeeId.momEmployeeId_Code"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "名称",
                        "id" : "61ea0b6d-2b39-4146-8846-4f1faeb6fe98",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_Name",
                        "originalId" : "61ea0b6d-2b39-4146-8846-4f1faeb6fe98",
                        "code" : "Name",
                        "label" : "momEmployeeId_Name",
                        "bindingField" : "momEmployeeId_MomEmployeeId_Name",
                        "bindingPath" : "momEmployeeId.momEmployeeId_Name"
                      } ],
                      "primary" : "momEmployeeId",
                      "entities" : [ ],
                      "displayName" : "用户",
                      "name" : "GspUser2ad3"
                    },
                    "path" : "MomEmployeeId",
                    "originalId" : "add6cbf5-9ef9-49c3-a69c-34213591a2cb",
                    "code" : "MomEmployeeId",
                    "label" : "momEmployeeId",
                    "bindingField" : "momEmployeeId",
                    "bindingPath" : "momEmployeeId"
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
                    "name" : "盘点时间",
                    "id" : "406a274d-e119-45af-99c8-567d6e064b33",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryTime",
                    "originalId" : "406a274d-e119-45af-99c8-567d6e064b33",
                    "code" : "MomInventoryTime",
                    "label" : "momInventoryTime",
                    "bindingField" : "momInventoryTime",
                    "bindingPath" : "momInventoryTime"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "1d292d89-d3bd-4100-9366-f353878bf073",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo1d29",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "创建人",
                        "id" : "1d292d89-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "code" : "CreatedBy",
                        "label" : "createdBy",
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
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "创建时间",
                        "id" : "1d292d89-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "code" : "CreatedOn",
                        "label" : "createdOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "最后修改人",
                        "id" : "1d292d89-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "code" : "LastChangedBy",
                        "label" : "lastChangedBy",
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
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "最后修改时间",
                        "id" : "1d292d89-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "code" : "LastChangedOn",
                        "label" : "lastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "originalId" : "1d292d89-d3bd-4100-9366-f353878bf073",
                    "code" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "数据状态（0：有效 1：无效）",
                    "id" : "6b2d5b16-ee91-438d-a9d1-dc203e77cbe1",
                    "type" : {
                      "$type" : "BooleanType",
                      "displayName" : "布尔",
                      "name" : "Boolean"
                    },
                    "path" : "MomDataState",
                    "originalId" : "6b2d5b16-ee91-438d-a9d1-dc203e77cbe1",
                    "code" : "MomDataState",
                    "label" : "momDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "申领出入库信息",
                    "id" : "370725c8-c2e9-4c00-91e0-db99191d8c05",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "申领出入库信息",
                        "id" : "e9f863cc-e8c7-4a6c-9785-380282d5b44e",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX",
                        "originalId" : "e9f863cc-e8c7-4a6c-9785-380282d5b44e",
                        "code" : "MomSLCRKMX",
                        "label" : "momSLCRKMX",
                        "bindingField" : "momSLCRKMX",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX"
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
                        "id" : "75b85460-502c-4567-98a0-80167bd947c5",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_ID",
                        "originalId" : "75b85460-502c-4567-98a0-80167bd947c5",
                        "code" : "ID",
                        "label" : "momSLCRKMX_ID",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_ID",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "上级对象主键",
                        "id" : "eb772281-402b-498d-b4bf-adc02076b29e",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_ParentID",
                        "originalId" : "eb772281-402b-498d-b4bf-adc02076b29e",
                        "code" : "ParentID",
                        "label" : "momSLCRKMX_ParentID",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_ParentID",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_ParentID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "物料id",
                        "id" : "fafe862c-9b4e-4608-b8bd-60aff893f790",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomMaterialId",
                        "originalId" : "fafe862c-9b4e-4608-b8bd-60aff893f790",
                        "code" : "MomMaterialId",
                        "label" : "momSLCRKMX_MomMaterialId",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomMaterialId",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomMaterialId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "出入库数量",
                        "id" : "78e60baf-dbdb-4508-ad8a-10162b5c3e66",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "length" : 0,
                          "name" : "Number",
                          "precision" : 0
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomQuantity",
                        "originalId" : "78e60baf-dbdb-4508-ad8a-10162b5c3e66",
                        "code" : "MomQuantity",
                        "label" : "momSLCRKMX_MomQuantity",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomQuantity",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomQuantity"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "出入库货位",
                        "id" : "a85569dd-b506-42b9-8378-f65439338658",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomGoodsAllocation",
                        "originalId" : "a85569dd-b506-42b9-8378-f65439338658",
                        "code" : "MomGoodsAllocation",
                        "label" : "momSLCRKMX_MomGoodsAllocation",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomGoodsAllocation",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomGoodsAllocation"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "备注",
                        "id" : "95066f71-3433-464e-aba1-c5eb06d30ef1",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 4000,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomWorkOrderRemarks",
                        "originalId" : "95066f71-3433-464e-aba1-c5eb06d30ef1",
                        "code" : "MomWorkOrderRemarks",
                        "label" : "momSLCRKMX_MomWorkOrderRemarks",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomWorkOrderRemarks",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomWorkOrderRemarks"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "可用库存",
                        "id" : "a7a4258e-948e-40eb-a2c7-bd4790c9f4b8",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "length" : 0,
                          "name" : "Number",
                          "precision" : 0
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomAvailableStock",
                        "originalId" : "a7a4258e-948e-40eb-a2c7-bd4790c9f4b8",
                        "code" : "MomAvailableStock",
                        "label" : "momSLCRKMX_MomAvailableStock",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomAvailableStock",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomAvailableStock"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "multiLanguage" : false,
                        "name" : "出入库货区",
                        "id" : "e66a9acd-a7f5-4e9b-9d76-e6babf49e84c",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomReservoirArea",
                        "originalId" : "e66a9acd-a7f5-4e9b-9d76-e6babf49e84c",
                        "code" : "MomReservoirArea",
                        "label" : "momSLCRKMX_MomReservoirArea",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomReservoirArea",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomReservoirArea"
                      } ],
                      "primary" : "momSLCRKMX",
                      "entities" : [ ],
                      "displayName" : "申领出入库信息",
                      "name" : "DGMOMGLLJJCKGLSLCRKE9f8"
                    },
                    "path" : "MomSLCRKMX",
                    "originalId" : "370725c8-c2e9-4c00-91e0-db99191d8c05",
                    "code" : "MomSLCRKMX",
                    "label" : "momSLCRKMX",
                    "bindingField" : "momSLCRKMX",
                    "bindingPath" : "momSLCRKMX"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "盈亏数",
                    "id" : "2fc43c6f-e0f1-4733-a380-648b8137e985",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "ProfitLossFigures",
                    "originalId" : "2fc43c6f-e0f1-4733-a380-648b8137e985",
                    "code" : "ProfitLossFigures",
                    "label" : "profitLossFigures",
                    "bindingField" : "profitLossFigures",
                    "bindingPath" : "profitLossFigures"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "实物库存",
                    "id" : "f3ea747d-b1f8-48a2-8960-4f32296601a7",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomPhysicalInventory",
                    "originalId" : "f3ea747d-b1f8-48a2-8960-4f32296601a7",
                    "code" : "MomPhysicalInventory",
                    "label" : "momPhysicalInventory",
                    "bindingField" : "momPhysicalInventory",
                    "bindingPath" : "momPhysicalInventory"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "displayName" : "盘点任务明细",
                  "name" : "DGMOMGLSYMPDMX"
                },
                "code" : "DGMOMGLSYMPDMX",
                "label" : "dgmomglsympdmxs"
              } ],
              "displayName" : "盘点任务",
              "name" : "DGMOMGLSYMPD"
            },
            "code" : "DGMOMGLSYMPD",
            "label" : "dgmomglsympds"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/PDZXList_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "PDZXList_state_machine",
          "name" : "盘点执行列表_frm",
          "uri" : "e1634efd-898a-4b4f-bcad-26bdaba20aae",
          "code" : "PDZXList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "盘点任务",
          "fields" : [ ],
          "stateMachine" : "PDZXList_state_machine",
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
            "id" : "7064220c-e5df-41bd-a0db-1f9718308998",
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
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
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
          "name" : "盘点任务",
          "fields" : [ {
            "type" : "Form",
            "id" : "caba66a1-ec68-4b00-94aa-f2466550815a",
            "fieldName" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "8c3f8004-5115-4cd2-a082-448788c513cd",
            "fieldName" : "momWareProcess",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "50162d97-e836-44c0-935a-62560fb2beff",
            "fieldName" : "momTaskCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "1dcc5060-d422-4943-b470-4191be47f71f",
            "fieldName" : "momInventoryState",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "bca1a93a-4615-4424-88c8-8bc9bcf386ea",
            "fieldName" : "version",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "时间"
            }
          }, {
            "type" : "Form",
            "id" : "45e5a717-a811-42e4-ba6b-d06c47a951a8",
            "fieldName" : "momDesignatedPeopleName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "d9798571-9e99-43cc-9632-919986262bfb",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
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
              "value" : "Filter1",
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
            "isInvalid" : false
          }, {
            "id" : "75ce23fc-948c-49c8-bffe-080de96cad3c",
            "code" : "datagridOpenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_9279",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{data-grid-component}/id}\",\"action\":\"LoadAndEdit1\",\"mainId\":\"{DATA~/#{data-grid-component}/id}\",\"pandianstate\":\"{DATA~/#{data-grid-component}/momInventoryState}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true
          }, {
            "id" : "e13bd63b-6c3c-4551-b7a3-ca444a5fa8ff",
            "code" : "datagridTableopen1",
            "name" : "表格自定义弹窗1",
            "params" : [ {
              "name" : "val",
              "shownName" : "val",
              "value" : "{DATA~/#{data-grid-component}/momWareProcess}",
              "defaultValue" : null
            } ],
            "handlerName" : "tableopen",
            "cmpId" : "146baf6e-7c6b-4ccb-be83-308619355ef7",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true
          }, {
            "id" : "10840691-a20d-4963-b0a6-01634c21d8bc",
            "code" : "datagridEndinventory1",
            "name" : "提交审核1",
            "params" : [ {
              "name" : "mainId",
              "shownName" : "mainId",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "momInventoryState",
              "shownName" : "momInventoryState",
              "value" : "{DATA~/#{data-grid-component}/momInventoryState}",
              "defaultValue" : null
            } ],
            "handlerName" : "endinventory",
            "cmpId" : "146baf6e-7c6b-4ccb-be83-308619355ef7",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true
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
                  "id" : "6a7a8b67-6d7a-4c4b-aa77-b1c408f4d91a",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "6a7a8b67-6d7a-4c4b-aa77-b1c408f4d91a",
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
                  "id" : "bca1a93a-4615-4424-88c8-8bc9bcf386ea",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "bca1a93a-4615-4424-88c8-8bc9bcf386ea",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "50162d97-e836-44c0-935a-62560fb2beff",
                  "labelCode" : "MomTaskCode",
                  "code" : "MomTaskCode",
                  "name" : "任务编号",
                  "control" : {
                    "id" : "50162d97-e836-44c0-935a-62560fb2beff",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "fd34ae99-6fa2-4891-8111-4e4511852644",
                  "labelCode" : "MomWareHouseId.MomWareHouseId",
                  "code" : "MomWareHouseId",
                  "name" : "盘点仓库",
                  "control" : {
                    "id" : "fd34ae99-6fa2-4891-8111-4e4511852644",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6d3c8d4f-9c95-4719-b602-4d738e9bcfc0",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "6d3c8d4f-9c95-4719-b602-4d738e9bcfc0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "caba66a1-ec68-4b00-94aa-f2466550815a",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomWarehouseName",
                  "code" : "MomWarehouseName",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "caba66a1-ec68-4b00-94aa-f2466550815a",
                    "controltype" : "help",
                    "require" : false,
                    "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33",
                    "uri" : "DGMOMGLSYMPD.momWareHouseId_MomWareHouseId_MomWarehouseName",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momWarehouseName",
                    "displayType" : "List",
                    "enableExtendLoadMethod" : true,
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "cascadeStatus" : "enable",
                    "expandLevel" : -1,
                    "className" : "",
                    "nosearch" : true,
                    "displayFields" : "",
                    "clearFields" : "",
                    "editable" : false,
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "dialogTitle" : "",
                    "panelHeight" : null,
                    "panelWidth" : null,
                    "quickSelect" : {
                      "enable" : false,
                      "showItemsCount" : 10,
                      "formatter" : null,
                      "showMore" : true
                    },
                    "conditions" : [ ]
                  }
                }, {
                  "id" : "262dd618-4c9c-4962-b42b-02777e0f3f1a",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomWarehouseCode",
                  "code" : "MomWarehouseCode",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "262dd618-4c9c-4962-b42b-02777e0f3f1a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6ba060b6-9ebd-4e01-9d26-442cb1edefc0",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead",
                  "code" : "MomWarehouseHead",
                  "name" : "仓库负责人",
                  "control" : {
                    "id" : "6ba060b6-9ebd-4e01-9d26-442cb1edefc0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "3ec14076-302d-4b23-b587-6fc45dd3eed2",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory",
                  "code" : "MomAffiliatedFactory",
                  "name" : "所属工厂",
                  "control" : {
                    "id" : "3ec14076-302d-4b23-b587-6fc45dd3eed2",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "768175f7-a3f4-41a0-83c0-bf8086d85fd4",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_ID",
                  "code" : "ID(MomWarehouseHead)",
                  "name" : "ID",
                  "control" : {
                    "id" : "768175f7-a3f4-41a0-83c0-bf8086d85fd4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "79a1416a-766b-4685-852e-4aa604ca28c9",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_Name",
                  "code" : "Name(MomWarehouseHead)",
                  "name" : "名称",
                  "control" : {
                    "id" : "79a1416a-766b-4685-852e-4aa604ca28c9",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f25e25e1-34b0-4686-8793-f3c0935d7e0f",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_Workshopld",
                  "code" : "Workshopld",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "f25e25e1-34b0-4686-8793-f3c0935d7e0f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5a090338-0fd1-47bc-bad1-7c31feebe052",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_ID",
                  "code" : "ID(MomAffiliatedFactory)",
                  "name" : "主键",
                  "control" : {
                    "id" : "5a090338-0fd1-47bc-bad1-7c31feebe052",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "040ff8eb-34bb-4ad4-a9b2-5d85a7275f0e",
                  "labelCode" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
                  "code" : "MomFactoryName(MomAffiliatedFactory)",
                  "name" : "工厂名称",
                  "control" : {
                    "id" : "040ff8eb-34bb-4ad4-a9b2-5d85a7275f0e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "119acb36-80be-4e57-a13c-45521a3cec4f",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId",
                  "code" : "MomInventoryDetailsId",
                  "name" : "库存明细id（已弃用）",
                  "control" : {
                    "id" : "119acb36-80be-4e57-a13c-45521a3cec4f",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "0bd37338-8493-4f55-a9f3-72edf7b3c82c",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "0bd37338-8493-4f55-a9f3-72edf7b3c82c",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a88872ba-ba86-41a8-9001-63f483fdde83",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomlnOrOutBoundId",
                  "code" : "MomlnOrOutBoundId",
                  "name" : "出入库明细id",
                  "control" : {
                    "id" : "a88872ba-ba86-41a8-9001-63f483fdde83",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a88718a8-1f51-4888-b758-8328bed880d2",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                  "code" : "MomAvailableStock",
                  "name" : "可用库存",
                  "control" : {
                    "id" : "a88718a8-1f51-4888-b758-8328bed880d2",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "bb909344-2a0c-413e-b837-c7bd407b06d6",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                  "code" : "MomOutBoundQuantity",
                  "name" : "待出库数量",
                  "control" : {
                    "id" : "bb909344-2a0c-413e-b837-c7bd407b06d6",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "a4565fdf-6768-4a9a-a26f-10ef728dff51",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                  "code" : "MomPhysicallnventory",
                  "name" : "实物库存",
                  "control" : {
                    "id" : "a4565fdf-6768-4a9a-a26f-10ef728dff51",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "37495035-428f-4c5d-8ad5-f47d114b8968",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                  "code" : "MomCollectibleQuantity",
                  "name" : "可领用库存",
                  "control" : {
                    "id" : "37495035-428f-4c5d-8ad5-f47d114b8968",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 2,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "f913984f-e5d6-402f-9890-7354e188aa1b",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
                  "code" : "MomWarehouseId",
                  "name" : "仓库id",
                  "control" : {
                    "id" : "f913984f-e5d6-402f-9890-7354e188aa1b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "2373d832-0eec-466a-a46a-bd95193a64be",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
                  "code" : "MomReservoirAreaId",
                  "name" : "库区id",
                  "control" : {
                    "id" : "2373d832-0eec-466a-a46a-bd95193a64be",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b3a6cf49-2fa9-4a45-b35c-243cb825525a",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
                  "code" : "MomMaterialId",
                  "name" : "物料信息id",
                  "control" : {
                    "id" : "b3a6cf49-2fa9-4a45-b35c-243cb825525a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "a039625f-4d7e-4487-9efe-13ff5d506215",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
                  "code" : "MomGoodsAllocationId",
                  "name" : "货位id",
                  "control" : {
                    "id" : "a039625f-4d7e-4487-9efe-13ff5d506215",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "65303cdb-03c5-4240-aede-d5baf21ebdeb",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
                  "code" : "MomStartBakingTime",
                  "name" : "开始烘焙时间",
                  "control" : {
                    "id" : "65303cdb-03c5-4240-aede-d5baf21ebdeb",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomStartBakingTime",
                    "endFieldCode" : "MomStartBakingTime"
                  }
                }, {
                  "id" : "1f92dcb1-4516-4038-90bb-964a921c5cf9",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
                  "code" : "MomEndBakingTime",
                  "name" : "完成烘焙时间",
                  "control" : {
                    "id" : "1f92dcb1-4516-4038-90bb-964a921c5cf9",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomEndBakingTime",
                    "endFieldCode" : "MomEndBakingTime"
                  }
                }, {
                  "id" : "0989a6c6-5b60-466f-b9ba-fff5520a1fad",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                  "code" : "MomWarehouseName(MomWarehouseId)",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "0989a6c6-5b60-466f-b9ba-fff5520a1fad",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f339ff2b-0c87-4971-b1b9-e5796c4ab5bc",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                  "code" : "MomWarehouseCode(MomWarehouseId)",
                  "name" : "仓库编码",
                  "control" : {
                    "id" : "f339ff2b-0c87-4971-b1b9-e5796c4ab5bc",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "89813ab7-b0dd-48eb-9369-0be233b7c715",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                  "code" : "MomMaterialCode(MomMaterialId)",
                  "name" : "物料编码",
                  "control" : {
                    "id" : "89813ab7-b0dd-48eb-9369-0be233b7c715",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "84ba5dc4-d1d1-4e1d-82ba-4abd4fb440c4",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                  "code" : "MomMaterialName(MomMaterialId)",
                  "name" : "物料名称",
                  "control" : {
                    "id" : "84ba5dc4-d1d1-4e1d-82ba-4abd4fb440c4",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "6af6d71b-3d7e-4f09-8d46-1113cd3b9850",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                  "code" : "MomSpecifications(MomMaterialId)",
                  "name" : "规格",
                  "control" : {
                    "id" : "6af6d71b-3d7e-4f09-8d46-1113cd3b9850",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "eb51654a-f2ac-4401-ab87-6ba17492fc68",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                  "code" : "MomMark(MomMaterialId)",
                  "name" : "牌号",
                  "control" : {
                    "id" : "eb51654a-f2ac-4401-ab87-6ba17492fc68",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "129bb8f1-78b2-4374-9a5f-e622efa0f6c0",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                  "code" : "MomPeriodValidity(MomMaterialId)",
                  "name" : "有效期",
                  "control" : {
                    "id" : "129bb8f1-78b2-4374-9a5f-e622efa0f6c0",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomPeriodValidity(MomMaterialId)",
                    "endFieldCode" : "MomPeriodValidity(MomMaterialId)"
                  }
                }, {
                  "id" : "0508eb93-3303-41c5-86e7-3d7dea104dcd",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
                  "code" : "MomUnit(MomMaterialId)",
                  "name" : "单位",
                  "control" : {
                    "id" : "0508eb93-3303-41c5-86e7-3d7dea104dcd",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "56f91684-7d8c-4682-a512-cc6fcc8d88f0",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
                  "code" : "MomQuantity(MomMaterialId)",
                  "name" : "数量",
                  "control" : {
                    "id" : "56f91684-7d8c-4682-a512-cc6fcc8d88f0",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "9c815714-0d86-4a5e-b300-d618edbabe72",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                  "code" : "MomOverdueTime(MomMaterialId)",
                  "name" : "超期时间",
                  "control" : {
                    "id" : "9c815714-0d86-4a5e-b300-d618edbabe72",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomOverdueTime(MomMaterialId)",
                    "endFieldCode" : "MomOverdueTime(MomMaterialId)"
                  }
                }, {
                  "id" : "6ae2726f-0a07-4f59-b3cd-cd366b0f368a",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                  "code" : "MomJobNumber(MomMaterialId)",
                  "name" : "工号",
                  "control" : {
                    "id" : "6ae2726f-0a07-4f59-b3cd-cd366b0f368a",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "717e7e2a-35a4-4107-a099-0708b3a5684b",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                  "code" : "MomInspectionCode(MomMaterialId)",
                  "name" : "检验编码",
                  "control" : {
                    "id" : "717e7e2a-35a4-4107-a099-0708b3a5684b",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "42e008a2-ebd4-4b17-8367-84dae8b47263",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                  "code" : "MomDistributionTime(MomMaterialId)",
                  "name" : "发放时间",
                  "control" : {
                    "id" : "42e008a2-ebd4-4b17-8367-84dae8b47263",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomDistributionTime(MomMaterialId)",
                    "endFieldCode" : "MomDistributionTime(MomMaterialId)"
                  }
                }, {
                  "id" : "5cdb6840-2548-4f90-bff1-90d5e02bfdc5",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                  "code" : "MomInventoryUpperLimit(MomMaterialId)",
                  "name" : "库存上限",
                  "control" : {
                    "id" : "5cdb6840-2548-4f90-bff1-90d5e02bfdc5",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "957617dc-4e85-4021-adc5-1ea72736378f",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                  "code" : "MomInventoryLowerLimit(MomMaterialId)",
                  "name" : "库存下限",
                  "control" : {
                    "id" : "957617dc-4e85-4021-adc5-1ea72736378f",
                    "controltype" : "number",
                    "require" : false,
                    "className" : "",
                    "textAlign" : "left",
                    "precision" : 0,
                    "isBigNumber" : false
                  }
                }, {
                  "id" : "aeca1cdd-f08c-476d-8b69-fa437c0a9d53",
                  "labelCode" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                  "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                  "name" : "货位",
                  "control" : {
                    "id" : "aeca1cdd-f08c-476d-8b69-fa437c0a9d53",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "85c4d340-b545-416c-bb7f-38f7c40e14ef",
                  "labelCode" : "MomDesignatedPeopleId",
                  "code" : "MomDesignatedPeopleId",
                  "name" : "指定人员id",
                  "control" : {
                    "id" : "85c4d340-b545-416c-bb7f-38f7c40e14ef",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1dcc5060-d422-4943-b470-4191be47f71f",
                  "labelCode" : "MomInventoryState",
                  "code" : "MomInventoryState",
                  "name" : "盘点状态",
                  "control" : {
                    "id" : "1dcc5060-d422-4943-b470-4191be47f71f",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未盘点",
                      "value" : "0"
                    }, {
                      "name" : "盘点中",
                      "value" : "1"
                    }, {
                      "name" : "已完成",
                      "value" : "2"
                    }, {
                      "name" : "提交待审核",
                      "value" : "3"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "17d9043e-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "17d9043e-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "17d9043e-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "17d9043e-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn"
                  }
                }, {
                  "id" : "17d9043e-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "17d9043e-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "17d9043e-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "17d9043e-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn"
                  }
                }, {
                  "id" : "83d7f5d7-a336-4ca0-89af-9fd9bb85d6fe",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态（0：有效 1：无效）",
                  "control" : {
                    "id" : "83d7f5d7-a336-4ca0-89af-9fd9bb85d6fe",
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
                  "id" : "45e5a717-a811-42e4-ba6b-d06c47a951a8",
                  "labelCode" : "MomDesignatedPeopleName",
                  "code" : "MomDesignatedPeopleName",
                  "name" : "指定人员名称",
                  "control" : {
                    "id" : "45e5a717-a811-42e4-ba6b-d06c47a951a8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "50162d97-e836-44c0-935a-62560fb2beff",
                  "labelCode" : "MomTaskCode",
                  "code" : "MomTaskCode",
                  "name" : "任务编号",
                  "control" : {
                    "id" : "50162d97-e836-44c0-935a-62560fb2beff",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1dcc5060-d422-4943-b470-4191be47f71f",
                  "labelCode" : "MomInventoryState",
                  "code" : "MomInventoryState",
                  "name" : "盘点状态",
                  "control" : {
                    "id" : "1dcc5060-d422-4943-b470-4191be47f71f",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未盘点",
                      "value" : "0"
                    }, {
                      "name" : "盘点中",
                      "value" : "1"
                    }, {
                      "name" : "已完成",
                      "value" : "2"
                    }, {
                      "name" : "提交待审核",
                      "value" : "3"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                } ],
                "formId" : "PDZXList",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'盘点执行列表'}}</h4>"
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
                "id" : "modalcontainer_9279",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "PDZXMXWH-xae4-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "PDZXMXWH-xae4-component-PDZXMXWH-root-component"
              }, {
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
              "dataSource" : "dgmomglsympds",
              "fields" : [ {
                "id" : "momTaskCode_50162d97_8211",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "任务编号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTaskCode",
                  "field" : "50162d97-e836-44c0-935a-62560fb2beff",
                  "fullPath" : "MomTaskCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momTaskCode",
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
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_d9798571_8wbt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "d9798571-9e99-43cc-9632-919986262bfb",
                  "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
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
                "id" : "momWareHouseId_MomWareHouseId_MomWarehouseName_caba66a1_wy6e",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWareHouseId.momWareHouseId_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
                  "field" : "caba66a1-ec68-4b00-94aa-f2466550815a",
                  "fullPath" : "MomWareHouseId.MomWareHouseId_MomWarehouseName"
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
                "id" : "momInventoryState_1dcc5060_a3a9",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点状态",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryState",
                  "field" : "1dcc5060-d422-4943-b470-4191be47f71f",
                  "fullPath" : "MomInventoryState"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryState",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : null,
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "未盘点",
                  "value" : "0"
                }, {
                  "name" : "盘点中",
                  "value" : "1"
                }, {
                  "name" : "已完成",
                  "value" : "2"
                }, {
                  "name" : "提交待审核",
                  "value" : "3"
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
                "id" : "momWareProcess_8c3f8004_q5u6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点进度",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWareProcess",
                  "field" : "8c3f8004-5115-4cd2-a082-448788c513cd",
                  "fullPath" : "MomWareProcess"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momWareProcess",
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
                "id" : "version_bca1a93a_rju6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "version",
                  "field" : "bca1a93a-4615-4424-88c8-8bc9bcf386ea",
                  "fullPath" : "Version"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "version",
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
                "id" : "momDesignatedPeopleName_45e5a717_x9th",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "指定人员名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDesignatedPeopleName",
                  "field" : "45e5a717-a811-42e4-ba6b-d06c47a951a8",
                  "fullPath" : "MomDesignatedPeopleName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momDesignatedPeopleName",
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
              "enableCommandColumn" : "custom",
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
              "pageSize" : 20,
              "customCommandColumnTempl" : "<div class=\"f-btn-group \">\r\n\r\n\t<div class=\"btn-group-sm btn-group f-btn-group-links\">\r\n\t\t<button (click)=\"this.viewModel.datagridEndinventory1()\" class=\"btn-link btn ng-star-inserted\">提交审核</button>\r\n\t\t<button (click)=\"this.viewModel.datagridTableopen1()\" class=\"btn-link btn ng-star-inserted\">编辑明细</button>\r\n\t</div>\r\n</div>"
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
            "host" : "7064220c-e5df-41bd-a0db-1f9718308998",
            "handler" : "RemoveRows"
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
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "75ce23fc-948c-49c8-bffe-080de96cad3c",
            "handler" : "openDialog"
          } ]
        }, {
          "id" : "146baf6e-7c6b-4ccb-be83-308619355ef7",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "name" : "PDZXList_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "e13bd63b-6c3c-4551-b7a3-ca444a5fa8ff",
            "handler" : "tableopen"
          }, {
            "host" : "10840691-a20d-4963-b0a6-01634c21d8bc",
            "handler" : "endinventory"
          } ],
          "code" : "PDZXList_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqypd-front",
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
        "metadataId" : "3775cbf6-0c02-4d8d-bf51-79d31649190b",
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
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}",
                  "defaultValue" : null
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : "",
                  "defaultValue" : null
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
                "id" : "7064220c-e5df-41bd-a0db-1f9718308998",
                "label" : "rootviewmodelRemoveRows1",
                "name" : "删除多行数据1",
                "handlerName" : "RemoveRows",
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
                "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
                "label" : "Filter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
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
                  "value" : "Filter1",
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
                  "value" : "Filter1",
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
                  "value" : "Filter1",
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
        "externalComponents" : [ {
          "id" : "PDZXMXWH-xae4-component",
          "uri" : "978c5fed-cd57-4ea1-8a46-18861e0e2617",
          "name" : "盘点执行维护",
          "code" : "PDZXMXWH",
          "fileName" : "PDZXMXWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_9279",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqypd-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        } ],
        "isComposedFrm" : true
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}