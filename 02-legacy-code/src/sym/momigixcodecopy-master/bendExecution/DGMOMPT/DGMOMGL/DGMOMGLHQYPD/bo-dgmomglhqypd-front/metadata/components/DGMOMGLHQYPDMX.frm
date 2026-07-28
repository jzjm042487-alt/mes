{
  "Header" : {
    "Code" : "DGMOMGLHQYPDMX",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
    "CertId" : null,
    "Name" : "盘点明细",
    "FileName" : "DGMOMGLHQYPDMX.frm",
    "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c",
    "Language" : null,
    "Extendable" : false,
    "ID" : "c50b4cbe-fd73-46b5-864f-185b28326539",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "1818cd59-2005-46e8-903c-0561a1b42446",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
      "Code" : "DGMOMGLHQYPDMX.frm",
      "Name" : "DGMOMGLHQYPDMX.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "c50b4cbe-fd73-46b5-864f-185b28326539",
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLHQYPDMX",
        "code" : "DGMOMGLHQYPDMX",
        "name" : "盘点明细",
        "caption" : "盘点明细",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-10-08T03:20:59.809Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "55770a6f-61ad-4d54-9ca9-e1416fd23add",
          "eapiCode" : "DGMOMGLHQYPDMX_frm",
          "eapiName" : "盘点明细_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "id" : "f981be10-d44d-40f8-915f-f8232e8aa99f",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "id" : "710fd1e9-622e-4504-8fb2-eb1d83762638",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "require" : true,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "id" : "e7bef078-9138-4e3c-9f8b-2c85518b14c6",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "code" : "ID",
                "label" : "id",
                "bindingPath" : "id",
                "bindingField" : "id",
                "originalId" : "e7bef078-9138-4e3c-9f8b-2c85518b14c6",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "defaultValue" : "",
                "id" : "e06d08f1-bd0f-43c4-9aaa-b21eda49dd40",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "code" : "Version",
                "label" : "version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "originalId" : "e06d08f1-bd0f-43c4-9aaa-b21eda49dd40",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "id" : "1e77938f-f1ca-4639-b7d5-1be866892a7f",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomTaskCode",
                "code" : "MomTaskCode",
                "label" : "momTaskCode",
                "bindingPath" : "momTaskCode",
                "bindingField" : "momTaskCode",
                "originalId" : "1e77938f-f1ca-4639-b7d5-1be866892a7f",
                "name" : "任务编号"
              }, {
                "$type" : "ComplexField",
                "id" : "11e93def-f641-4ae2-a697-7a2ee910a9a3",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "fd34ae99-6fa2-4891-8111-4e4511852644",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId",
                    "code" : "MomWareHouseId",
                    "label" : "momWareHouseId",
                    "bindingPath" : "momWareHouseId.momWareHouseId",
                    "bindingField" : "momWareHouseId",
                    "originalId" : "fd34ae99-6fa2-4891-8111-4e4511852644",
                    "name" : "盘点仓库"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "9db849f0-bdff-4e8b-9aaf-6b7d2320240c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_ID",
                    "code" : "ID",
                    "label" : "momWareHouseId_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_ID",
                    "originalId" : "9db849f0-bdff-4e8b-9aaf-6b7d2320240c",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "7f215f22-e5cf-496e-aef6-5136cc47148b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "label" : "momWareHouseId_MomWarehouseName",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseName",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
                    "originalId" : "7f215f22-e5cf-496e-aef6-5136cc47148b",
                    "name" : "仓库名称"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "4d678ae6-1877-4a4f-841c-915eb3ed2c46",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "label" : "momWareHouseId_MomWarehouseCode",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseCode",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseCode",
                    "originalId" : "4d678ae6-1877-4a4f-841c-915eb3ed2c46",
                    "name" : "仓库编码"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "923c85b0-f14a-4948-aa2b-11ff15e05ba1",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead",
                    "code" : "MomWarehouseHead",
                    "label" : "momWareHouseId_MomWarehouseHead",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead",
                    "originalId" : "923c85b0-f14a-4948-aa2b-11ff15e05ba1",
                    "name" : "仓库负责人"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "3d39238c-9b9f-439b-8ddc-fd953c7a7cc8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "label" : "momWareHouseId_MomAffiliatedFactory",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory",
                    "originalId" : "3d39238c-9b9f-439b-8ddc-fd953c7a7cc8",
                    "name" : "所属工厂"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "9a0ef9df-999c-4b94-8b73-143bca59f646",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_ID",
                    "code" : "ID(MomWarehouseHead)",
                    "label" : "momWareHouseId_MomWarehouseHead_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead_ID",
                    "originalId" : "9a0ef9df-999c-4b94-8b73-143bca59f646",
                    "name" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "d54b2546-a11c-4a2e-87ca-fdf23018a433",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_Name",
                    "code" : "Name(MomWarehouseHead)",
                    "label" : "momWareHouseId_MomWarehouseHead_Name",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead_Name",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead_Name",
                    "originalId" : "d54b2546-a11c-4a2e-87ca-fdf23018a433",
                    "name" : "名称"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "502e3a1f-fbaa-4631-99ed-3ef4b568532b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_Workshopld",
                    "code" : "Workshopld",
                    "label" : "momWareHouseId_Workshopld",
                    "bindingPath" : "momWareHouseId.momWareHouseId_Workshopld",
                    "bindingField" : "momWareHouseId_MomWareHouseId_Workshopld",
                    "originalId" : "502e3a1f-fbaa-4631-99ed-3ef4b568532b",
                    "name" : "数据所属车间"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "9013313b-40e0-4644-bd65-fc5a82f5634f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_ID",
                    "code" : "ID(MomAffiliatedFactory)",
                    "label" : "momWareHouseId_MomAffiliatedFactory_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory_ID",
                    "originalId" : "9013313b-40e0-4644-bd65-fc5a82f5634f",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "e67d3ad0-834b-4f7d-aeba-a333b8a27746",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "code" : "MomFactoryName(MomAffiliatedFactory)",
                    "label" : "momWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "originalId" : "e67d3ad0-834b-4f7d-aeba-a333b8a27746",
                    "name" : "工厂名称"
                  } ],
                  "entities" : [ ],
                  "primary" : "momWareHouseId",
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXXFd34"
                },
                "path" : "MomWareHouseId",
                "code" : "MomWareHouseId",
                "label" : "momWareHouseId",
                "bindingPath" : "momWareHouseId",
                "bindingField" : "momWareHouseId",
                "originalId" : "11e93def-f641-4ae2-a697-7a2ee910a9a3",
                "name" : "盘点仓库"
              }, {
                "$type" : "ComplexField",
                "id" : "631ea644-6637-4dbe-b778-efc5f56d66e3",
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
                    "id" : "15203e6c-130b-4c93-9994-e5a151a7a9de",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_ID",
                    "code" : "ID",
                    "label" : "momReservoirArea_ID",
                    "originalId" : "15203e6c-130b-4c93-9994-e5a151a7a9de",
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
                    "id" : "cb5d9b37-306b-4a45-b987-402037c681eb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "label" : "momReservoirArea_MomReservoirAreaCode",
                    "originalId" : "cb5d9b37-306b-4a45-b987-402037c681eb",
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
                    "id" : "972c3084-3b02-46a1-a656-e6685a3460e9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "label" : "momReservoirArea_MomReservoirAreaName",
                    "originalId" : "972c3084-3b02-46a1-a656-e6685a3460e9",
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
                    "id" : "c2ac6963-75be-4def-866f-fd507a0a338b",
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
                    "originalId" : "c2ac6963-75be-4def-866f-fd507a0a338b",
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
                    "id" : "9373c4a4-dd66-4630-84a5-faa771bd116a",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup",
                    "code" : "MomAssignmentGroup",
                    "label" : "momReservoirArea_MomAssignmentGroup",
                    "originalId" : "9373c4a4-dd66-4630-84a5-faa771bd116a",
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
                    "id" : "d645a712-04b0-465e-81f0-fd49742b79fc",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_ID",
                    "code" : "ID(MomWarehouseName)",
                    "label" : "momReservoirArea_MomWarehouseName_ID",
                    "originalId" : "d645a712-04b0-465e-81f0-fd49742b79fc",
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
                    "id" : "c2b8c340-0f0f-4af2-85b6-217cd74cb7be",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_MomWarehouseName",
                    "code" : "MomWarehouseName(MomWarehouseName)",
                    "label" : "momReservoirArea_MomWarehouseName_MomWarehouseName",
                    "originalId" : "c2b8c340-0f0f-4af2-85b6-217cd74cb7be",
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
                    "id" : "22538df3-c14c-4a68-9595-7f65cae6be23",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_ID",
                    "code" : "ID(MomAssignmentGroup)",
                    "label" : "momReservoirArea_MomAssignmentGroup_ID",
                    "originalId" : "22538df3-c14c-4a68-9595-7f65cae6be23",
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
                    "id" : "de6f733c-6108-41b5-a00c-4f06def106aa",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_MomTeamName",
                    "code" : "MomTeamName(MomAssignmentGroup)",
                    "label" : "momReservoirArea_MomAssignmentGroup_MomTeamName",
                    "originalId" : "de6f733c-6108-41b5-a00c-4f06def106aa",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_MomTeamName",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_MomTeamName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momReservoirArea",
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXXAf84"
                },
                "path" : "MomReservoirArea",
                "code" : "MomReservoirArea",
                "label" : "momReservoirArea",
                "bindingPath" : "momReservoirArea",
                "bindingField" : "momReservoirArea",
                "originalId" : "631ea644-6637-4dbe-b778-efc5f56d66e3",
                "name" : "盘点库区"
              }, {
                "$type" : "ComplexField",
                "id" : "3f571007-b5e3-46e5-b0d4-e77d48ba45f7",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "119acb36-80be-4e57-a13c-45521a3cec4f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId",
                    "code" : "MomInventoryDetailsId",
                    "label" : "momInventoryDetailsId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId",
                    "bindingField" : "momInventoryDetailsId",
                    "originalId" : "119acb36-80be-4e57-a13c-45521a3cec4f",
                    "name" : "库存明细id"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "b317e59c-ca71-4bd3-85a7-71a20920feca",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                    "code" : "ID",
                    "label" : "momInventoryDetailsId_ID",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_ID",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_ID",
                    "originalId" : "b317e59c-ca71-4bd3-85a7-71a20920feca",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "d010782b-0067-4200-bc96-7c7ca8a5b92b",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                    "code" : "MomAvailableStock",
                    "label" : "momInventoryDetailsId_MomAvailableStock",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomAvailableStock",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomAvailableStock",
                    "originalId" : "d010782b-0067-4200-bc96-7c7ca8a5b92b",
                    "name" : "可用库存"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "6261f2eb-6a6c-40b4-acb7-47010f12f16b",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                    "code" : "MomOutBoundQuantity",
                    "label" : "momInventoryDetailsId_MomOutBoundQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomOutBoundQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomOutBoundQuantity",
                    "originalId" : "6261f2eb-6a6c-40b4-acb7-47010f12f16b",
                    "name" : "待出库数量"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "636f83cc-5087-491c-acca-f5c7620ee1b9",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                    "code" : "MomPhysicallnventory",
                    "label" : "momInventoryDetailsId_MomPhysicallnventory",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                    "originalId" : "636f83cc-5087-491c-acca-f5c7620ee1b9",
                    "name" : "实物库存"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "b7509717-607d-467d-a883-18d44051429f",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                    "code" : "MomCollectibleQuantity",
                    "label" : "momInventoryDetailsId_MomCollectibleQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomCollectibleQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity",
                    "originalId" : "b7509717-607d-467d-a883-18d44051429f",
                    "name" : "可领用库存"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "fe0c4992-abe1-4c32-b647-a0d8c7d57d49",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomlnOrOutBoundId",
                    "code" : "MomlnOrOutBoundId",
                    "label" : "momInventoryDetailsId_MomlnOrOutBoundId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomlnOrOutBoundId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomlnOrOutBoundId",
                    "originalId" : "fe0c4992-abe1-4c32-b647-a0d8c7d57d49",
                    "name" : "出入库明细id"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "b8239bf3-8604-4b49-b261-fb312ee004e2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
                    "code" : "MomWarehouseId",
                    "label" : "momInventoryDetailsId_MomWarehouseId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouseId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouseId",
                    "originalId" : "b8239bf3-8604-4b49-b261-fb312ee004e2",
                    "name" : "仓库id"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "13093ca8-bb27-4942-8cb9-a818dfae989c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
                    "code" : "MomReservoirAreaId",
                    "label" : "momInventoryDetailsId_MomReservoirAreaId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId",
                    "originalId" : "13093ca8-bb27-4942-8cb9-a818dfae989c",
                    "name" : "库区id"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "fcc3b104-3d81-411c-a1f9-840a2a00cff9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
                    "code" : "MomMaterialId",
                    "label" : "momInventoryDetailsId_MomMaterialId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId",
                    "originalId" : "fcc3b104-3d81-411c-a1f9-840a2a00cff9",
                    "name" : "物料信息id"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "041b4b95-34c6-4411-a33d-6cf6586939c4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
                    "code" : "MomGoodsAllocationId",
                    "label" : "momInventoryDetailsId_MomGoodsAllocationId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocationId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocationId",
                    "originalId" : "041b4b95-34c6-4411-a33d-6cf6586939c4",
                    "name" : "货位id"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "a3b5e678-725f-4b3b-947a-0540c98f06ed",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
                    "code" : "MomStartBakingTime",
                    "label" : "momInventoryDetailsId_MomStartBakingTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomStartBakingTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomStartBakingTime",
                    "originalId" : "a3b5e678-725f-4b3b-947a-0540c98f06ed",
                    "name" : "开始烘焙时间"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "1d4b6403-ffa8-4223-8d06-e2b01922b375",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
                    "code" : "MomEndBakingTime",
                    "label" : "momInventoryDetailsId_MomEndBakingTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomEndBakingTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomEndBakingTime",
                    "originalId" : "1d4b6403-ffa8-4223-8d06-e2b01922b375",
                    "name" : "完成烘焙时间"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "07c68b6a-da5d-4ab8-98fd-f2c0ca26db43",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "originalId" : "07c68b6a-da5d-4ab8-98fd-f2c0ca26db43",
                    "name" : "物料编码"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "74550db4-ca02-4096-a7bd-500262674159",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "originalId" : "74550db4-ca02-4096-a7bd-500262674159",
                    "name" : "物料名称"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "4890c10b-c348-47c2-a4b5-113a141cd2b0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "originalId" : "4890c10b-c348-47c2-a4b5-113a141cd2b0",
                    "name" : "规格"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "c479ecb1-a633-4f03-8923-09e4c9ce5b77",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                    "code" : "MomMark(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                    "originalId" : "c479ecb1-a633-4f03-8923-09e4c9ce5b77",
                    "name" : "牌号"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "1b61ca5b-e13f-451a-8ebd-c72b95b7b20d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
                    "code" : "MomUnit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomUnit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomUnit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomUnit",
                    "originalId" : "1b61ca5b-e13f-451a-8ebd-c72b95b7b20d",
                    "name" : "单位"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "365ed7a3-810b-430a-b995-73c9c52ce628",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "code" : "MomPeriodValidity(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "originalId" : "365ed7a3-810b-430a-b995-73c9c52ce628",
                    "name" : "有效期"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "6f3c40dd-fb9e-413d-a4d4-91f9bf09ff76",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "code" : "MomWarehouseName(MomWarehouseId)",
                    "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "originalId" : "6f3c40dd-fb9e-413d-a4d4-91f9bf09ff76",
                    "name" : "仓库名称"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "a8e54180-8da6-4dd0-af7d-a1bebddc7ff4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "code" : "MomWarehouseCode(MomWarehouseId)",
                    "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "originalId" : "a8e54180-8da6-4dd0-af7d-a1bebddc7ff4",
                    "name" : "仓库编码"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "f580f2ef-0cc1-4466-b43a-f7e46131c060",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
                    "code" : "MomQuantity(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomQuantity",
                    "originalId" : "f580f2ef-0cc1-4466-b43a-f7e46131c060",
                    "name" : "数量"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "3ba53ebf-9426-4303-bb8f-f8b5e4d8c5dc",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "code" : "MomOverdueTime(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "originalId" : "3ba53ebf-9426-4303-bb8f-f8b5e4d8c5dc",
                    "name" : "超期时间"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "2d6d72a2-45b1-4180-a8ae-a23f80b5c566",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "code" : "MomJobNumber(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "originalId" : "2d6d72a2-45b1-4180-a8ae-a23f80b5c566",
                    "name" : "工号"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "8ce88a20-adee-438c-902c-d6e87bb021c7",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "code" : "MomInspectionCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "originalId" : "8ce88a20-adee-438c-902c-d6e87bb021c7",
                    "name" : "检验编码"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "ac9c5418-72db-41d9-89a0-b799104d5f7d",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "code" : "MomDistributionTime(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "originalId" : "ac9c5418-72db-41d9-89a0-b799104d5f7d",
                    "name" : "发放时间"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "38c016c8-b08b-4129-bdf0-3b40897cbfa3",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "code" : "MomInventoryUpperLimit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "originalId" : "38c016c8-b08b-4129-bdf0-3b40897cbfa3",
                    "name" : "库存上限"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "ea19720c-9e26-4885-b54a-070b52908adf",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 0,
                      "length" : 0,
                      "name" : "Number"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "code" : "MomInventoryLowerLimit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "originalId" : "ea19720c-9e26-4885-b54a-070b52908adf",
                    "name" : "库存下限"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "f44850d4-230b-4988-bb7c-8cfbfdb5b34f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                    "label" : "momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "f44850d4-230b-4988-bb7c-8cfbfdb5b34f",
                    "name" : "货位"
                  } ],
                  "entities" : [ ],
                  "primary" : "momInventoryDetailsId",
                  "displayName" : "库存明细",
                  "name" : "DGMOMGLLJJCKGLKCMX119a"
                },
                "path" : "MomInventoryDetailsId",
                "code" : "MomInventoryDetailsId",
                "label" : "momInventoryDetailsId",
                "bindingPath" : "momInventoryDetailsId",
                "bindingField" : "momInventoryDetailsId",
                "originalId" : "3f571007-b5e3-46e5-b0d4-e77d48ba45f7",
                "name" : "库存明细id"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "id" : "703ca526-c7bb-4e92-95e6-97d2df756164",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 4000,
                  "name" : "String"
                },
                "path" : "MomDesignatedPeopleId",
                "code" : "MomDesignatedPeopleId",
                "label" : "momDesignatedPeopleId",
                "bindingPath" : "momDesignatedPeopleId",
                "bindingField" : "momDesignatedPeopleId",
                "originalId" : "703ca526-c7bb-4e92-95e6-97d2df756164",
                "name" : "指定人员id"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "defaultValue" : "",
                "id" : "bb7e4733-22c5-478e-8a20-e5b66335ce90",
                "type" : {
                  "$type" : "EnumType",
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
                  "displayName" : "枚举",
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "name" : "Enum"
                },
                "path" : "MomInventoryState",
                "code" : "MomInventoryState",
                "label" : "momInventoryState",
                "bindingPath" : "momInventoryState",
                "bindingField" : "momInventoryState",
                "originalId" : "bb7e4733-22c5-478e-8a20-e5b66335ce90",
                "name" : "盘点状态"
              }, {
                "$type" : "ComplexField",
                "id" : "a95a5e10-ba8f-4fc1-a7ee-3e80a1d81b79",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "a95a5e10-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "a95a5e10-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "a95a5e10-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "a95a5e10-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfoA95A",
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "originalId" : "a95a5e10-ba8f-4fc1-a7ee-3e80a1d81b79",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "id" : "2e10b413-8c9a-4efa-8819-51d356486314",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "originalId" : "2e10b413-8c9a-4efa-8819-51d356486314",
                "name" : "数据状态（0：有效 1：无效）"
              }, {
                "$type" : "SimpleField",
                "require" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "defaultValue" : "",
                "id" : "da6b362c-e5d9-4c95-9b4e-9656d63539d6",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 4000,
                  "name" : "String"
                },
                "path" : "MomDesignatedPeopleName",
                "code" : "MomDesignatedPeopleName",
                "label" : "momDesignatedPeopleName",
                "bindingPath" : "momDesignatedPeopleName",
                "bindingField" : "momDesignatedPeopleName",
                "originalId" : "da6b362c-e5d9-4c95-9b4e-9656d63539d6",
                "name" : "指定人员名称"
              } ],
              "entities" : [ {
                "id" : "ef20310b-c24a-42ff-aae3-cc76033dd743",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "require" : true,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "77ff1e97-6f46-42cc-bb31-cce998324a1e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ID",
                    "code" : "ID",
                    "label" : "id",
                    "bindingPath" : "id",
                    "bindingField" : "id",
                    "originalId" : "77ff1e97-6f46-42cc-bb31-cce998324a1e",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "require" : true,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "afda5018-9718-4ff4-890b-420eb67f338c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ParentID",
                    "code" : "ParentID",
                    "label" : "parentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID",
                    "originalId" : "afda5018-9718-4ff4-890b-420eb67f338c",
                    "name" : "上级对象主键"
                  }, {
                    "$type" : "ComplexField",
                    "id" : "2e166d8a-30e9-4dcb-a1ea-28fa7dedb0c2",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "bd64429c-b208-459c-a702-d5b2bd1edb86",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId",
                        "code" : "MomInventoryDetailsId",
                        "label" : "momInventoryDetailsId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId",
                        "bindingField" : "momInventoryDetailsId",
                        "originalId" : "bd64429c-b208-459c-a702-d5b2bd1edb86",
                        "name" : "库存明细id"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "71583005-1536-4400-b506-9dbd5337a60c",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                        "code" : "ID",
                        "label" : "momInventoryDetailsId_ID",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_ID",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_ID",
                        "originalId" : "71583005-1536-4400-b506-9dbd5337a60c",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "5aee8367-1508-4376-9e66-f5c3bb714cc2",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 2,
                          "length" : 18,
                          "name" : "Number"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                        "code" : "MomAvailableStock",
                        "label" : "momInventoryDetailsId_MomAvailableStock",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomAvailableStock",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomAvailableStock",
                        "originalId" : "5aee8367-1508-4376-9e66-f5c3bb714cc2",
                        "name" : "可用库存"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "9592ae66-6302-4a27-b9c1-0a91159553b6",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 2,
                          "length" : 18,
                          "name" : "Number"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                        "code" : "MomOutBoundQuantity",
                        "label" : "momInventoryDetailsId_MomOutBoundQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomOutBoundQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomOutBoundQuantity",
                        "originalId" : "9592ae66-6302-4a27-b9c1-0a91159553b6",
                        "name" : "待出库数量"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "7433d708-ecff-4d2a-9d5d-d46276c5e6f0",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 2,
                          "length" : 18,
                          "name" : "Number"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                        "code" : "MomPhysicallnventory",
                        "label" : "momInventoryDetailsId_MomPhysicallnventory",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                        "originalId" : "7433d708-ecff-4d2a-9d5d-d46276c5e6f0",
                        "name" : "实物库存"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "886f5cd0-ea4f-4579-81b3-a98ae24c565d",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 2,
                          "length" : 18,
                          "name" : "Number"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                        "code" : "MomCollectibleQuantity",
                        "label" : "momInventoryDetailsId_MomCollectibleQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomCollectibleQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity",
                        "originalId" : "886f5cd0-ea4f-4579-81b3-a98ae24c565d",
                        "name" : "可领用库存"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "4605e252-8cb2-46eb-9b3c-28e5e684c860",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
                        "code" : "MomWarehouseId",
                        "label" : "momInventoryDetailsId_MomWarehouseId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouseId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouseId",
                        "originalId" : "4605e252-8cb2-46eb-9b3c-28e5e684c860",
                        "name" : "仓库id"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "6772b37e-dc38-4e53-8601-bdd49ffedf6f",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
                        "code" : "MomReservoirAreaId",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId",
                        "originalId" : "6772b37e-dc38-4e53-8601-bdd49ffedf6f",
                        "name" : "库区id"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "32fb93f9-bcd9-402c-bc88-9656106f67da",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
                        "code" : "MomMaterialId",
                        "label" : "momInventoryDetailsId_MomMaterialId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId",
                        "originalId" : "32fb93f9-bcd9-402c-bc88-9656106f67da",
                        "name" : "物料信息id"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "0ff2e7ba-5bbd-454e-884d-96e801ddbd20",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
                        "code" : "MomGoodsAllocationId",
                        "label" : "momInventoryDetailsId_MomGoodsAllocationId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocationId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocationId",
                        "originalId" : "0ff2e7ba-5bbd-454e-884d-96e801ddbd20",
                        "name" : "货位id"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "a0ffe79c-dd8d-447a-a89a-f989dff861a7",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
                        "code" : "MomStartBakingTime",
                        "label" : "momInventoryDetailsId_MomStartBakingTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomStartBakingTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomStartBakingTime",
                        "originalId" : "a0ffe79c-dd8d-447a-a89a-f989dff861a7",
                        "name" : "开始烘焙时间"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "40e85b17-1d8a-49fe-a24d-6c42c9b5d69a",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
                        "code" : "MomEndBakingTime",
                        "label" : "momInventoryDetailsId_MomEndBakingTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomEndBakingTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomEndBakingTime",
                        "originalId" : "40e85b17-1d8a-49fe-a24d-6c42c9b5d69a",
                        "name" : "完成烘焙时间"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "1f426e8d-9a2b-4967-84eb-f2d7384bfedb",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 100,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseId)",
                        "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "originalId" : "1f426e8d-9a2b-4967-84eb-f2d7384bfedb",
                        "name" : "仓库名称"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "ebf85aa0-c1a8-47fa-890f-7bdeaab6f914",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 30,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "code" : "MomWarehouseCode(MomWarehouseId)",
                        "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "originalId" : "ebf85aa0-c1a8-47fa-890f-7bdeaab6f914",
                        "name" : "仓库编码"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "fce76eb2-e4aa-45cb-91aa-23c122f9a441",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "code" : "MomMaterialCode(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "originalId" : "fce76eb2-e4aa-45cb-91aa-23c122f9a441",
                        "name" : "物料编码"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "51f9f362-fd9d-46c2-998e-c07d71c092f4",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "code" : "MomMaterialName(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "originalId" : "51f9f362-fd9d-46c2-998e-c07d71c092f4",
                        "name" : "物料名称"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "f73b7c51-6b35-47c5-95d0-3f354639885e",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "code" : "MomSpecifications(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "originalId" : "f73b7c51-6b35-47c5-95d0-3f354639885e",
                        "name" : "规格"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "a76566ae-cc60-4226-b05f-8ae18652d8d5",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                        "code" : "MomMark(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMark",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                        "originalId" : "a76566ae-cc60-4226-b05f-8ae18652d8d5",
                        "name" : "牌号"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "0aa3495a-fbb0-4593-91c8-a35381cb584f",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "code" : "MomPeriodValidity(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "originalId" : "0aa3495a-fbb0-4593-91c8-a35381cb584f",
                        "name" : "有效期"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "2c7578c8-5e58-4206-b4f8-9e2bed95520d",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
                        "code" : "MomUnit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomUnit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomUnit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomUnit",
                        "originalId" : "2c7578c8-5e58-4206-b4f8-9e2bed95520d",
                        "name" : "单位"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "409ec2f9-c2a4-4e7c-8f08-79e35762c746",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 0,
                          "length" : 0,
                          "name" : "Number"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
                        "code" : "MomQuantity(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomQuantity",
                        "originalId" : "409ec2f9-c2a4-4e7c-8f08-79e35762c746",
                        "name" : "数量"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "cee39026-fd63-4c6c-bdd8-fcbfc00ebb77",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "code" : "MomOverdueTime(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "originalId" : "cee39026-fd63-4c6c-bdd8-fcbfc00ebb77",
                        "name" : "超期时间"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "aa15176a-702e-4a97-adf0-2d2d31d6d145",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "code" : "MomJobNumber(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "originalId" : "aa15176a-702e-4a97-adf0-2d2d31d6d145",
                        "name" : "工号"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "9f2eb49a-025f-4278-86b2-5576e5f470ae",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 255,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "code" : "MomInspectionCode(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "originalId" : "9f2eb49a-025f-4278-86b2-5576e5f470ae",
                        "name" : "检验编码"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "e667c55f-2b68-4ac9-bf43-a4353d898303",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "code" : "MomDistributionTime(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "originalId" : "e667c55f-2b68-4ac9-bf43-a4353d898303",
                        "name" : "发放时间"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "841b731b-5612-4da3-9a06-9b3c7b659dd0",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 0,
                          "length" : 0,
                          "name" : "Number"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "code" : "MomInventoryUpperLimit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "originalId" : "841b731b-5612-4da3-9a06-9b3c7b659dd0",
                        "name" : "库存上限"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "8c3757f5-0b0a-4fec-877f-47482514c529",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 0,
                          "length" : 0,
                          "name" : "Number"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "code" : "MomInventoryLowerLimit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "originalId" : "8c3757f5-0b0a-4fec-877f-47482514c529",
                        "name" : "库存下限"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "0a342db1-c71c-45f6-861a-c7ed7feb2c3c",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                        "label" : "momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "originalId" : "0a342db1-c71c-45f6-861a-c7ed7feb2c3c",
                        "name" : "货位"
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
                        "id" : "b1c42c45-6b94-40a0-9425-e1946538c664",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode",
                        "code" : "MomInspectionCode",
                        "originalId" : "b1c42c45-6b94-40a0-9425-e1946538c664",
                        "label" : "momInventoryDetailsId_MomInspectionCode"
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
                        "id" : "6e29df5c-6220-44d2-abc8-e8840d272800",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
                        "code" : "MomPeriodValidity",
                        "originalId" : "6e29df5c-6220-44d2-abc8-e8840d272800",
                        "label" : "momInventoryDetailsId_MomPeriodValidity"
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
                        "id" : "6a227890-8c36-4fbf-bb37-c81fa7954766",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName(MomReservoirAreaId)",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                        "originalId" : "6a227890-8c36-4fbf-bb37-c81fa7954766",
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
                        "id" : "1312671c-93c6-4cf7-abeb-da02a06be115",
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
                        "originalId" : "1312671c-93c6-4cf7-abeb-da02a06be115",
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
                        "id" : "af4d030f-c547-4707-85a2-851964d54260",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 30,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode(MomReservoirAreaId)",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "originalId" : "af4d030f-c547-4707-85a2-851964d54260",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode"
                      } ],
                      "entities" : [ ],
                      "primary" : "momInventoryDetailsId",
                      "displayName" : "库存明细",
                      "name" : "DGMOMGLLJJCKGLKCMXBd64"
                    },
                    "path" : "MomInventoryDetailsId",
                    "code" : "MomInventoryDetailsId",
                    "label" : "momInventoryDetailsId",
                    "bindingPath" : "momInventoryDetailsId",
                    "bindingField" : "momInventoryDetailsId",
                    "originalId" : "2e166d8a-30e9-4dcb-a1ea-28fa7dedb0c2",
                    "name" : "库存明细id"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "5d822903-3c87-4009-b742-e9cdcc395124",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "path" : "MomInventoryNumber",
                    "code" : "MomInventoryNumber",
                    "label" : "momInventoryNumber",
                    "bindingPath" : "momInventoryNumber",
                    "bindingField" : "momInventoryNumber",
                    "originalId" : "5d822903-3c87-4009-b742-e9cdcc395124",
                    "name" : "盘点数量"
                  }, {
                    "$type" : "ComplexField",
                    "id" : "c4d41e5a-c220-4264-9657-7a68fc5537c0",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "2ad34c58-c381-4670-a19a-f9a7f5625cd2",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId",
                        "code" : "MomEmployeeId",
                        "label" : "momEmployeeId",
                        "bindingPath" : "momEmployeeId.momEmployeeId",
                        "bindingField" : "momEmployeeId",
                        "originalId" : "2ad34c58-c381-4670-a19a-f9a7f5625cd2",
                        "name" : "操作人员"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "42fc0685-7763-4c0c-888e-1d544dea869c",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_ID",
                        "code" : "ID",
                        "label" : "momEmployeeId_ID",
                        "bindingPath" : "momEmployeeId.momEmployeeId_ID",
                        "bindingField" : "momEmployeeId_MomEmployeeId_ID",
                        "originalId" : "42fc0685-7763-4c0c-888e-1d544dea869c",
                        "name" : "ID"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "4b65a987-b04c-4a0d-831f-5fa38798a181",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_Code",
                        "code" : "Code",
                        "label" : "momEmployeeId_Code",
                        "bindingPath" : "momEmployeeId.momEmployeeId_Code",
                        "bindingField" : "momEmployeeId_MomEmployeeId_Code",
                        "originalId" : "4b65a987-b04c-4a0d-831f-5fa38798a181",
                        "name" : "编号"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "19aa1a52-5781-4702-9f51-2c9fda655997",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_Name",
                        "code" : "Name",
                        "label" : "momEmployeeId_Name",
                        "bindingPath" : "momEmployeeId.momEmployeeId_Name",
                        "bindingField" : "momEmployeeId_MomEmployeeId_Name",
                        "originalId" : "19aa1a52-5781-4702-9f51-2c9fda655997",
                        "name" : "名称"
                      } ],
                      "entities" : [ ],
                      "primary" : "momEmployeeId",
                      "displayName" : "用户",
                      "name" : "GspUser2ad3"
                    },
                    "path" : "MomEmployeeId",
                    "code" : "MomEmployeeId",
                    "label" : "momEmployeeId",
                    "bindingPath" : "momEmployeeId",
                    "bindingField" : "momEmployeeId",
                    "originalId" : "c4d41e5a-c220-4264-9657-7a68fc5537c0",
                    "name" : "操作人员"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "59293075-91d6-4ffa-a348-818c24c5ef73",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomInventoryTime",
                    "code" : "MomInventoryTime",
                    "label" : "momInventoryTime",
                    "bindingPath" : "momInventoryTime",
                    "bindingField" : "momInventoryTime",
                    "originalId" : "59293075-91d6-4ffa-a348-818c24c5ef73",
                    "name" : "盘点时间"
                  }, {
                    "$type" : "ComplexField",
                    "id" : "f7d9adc9-b872-4825-9e00-edf8ea478121",
                    "type" : {
                      "$type" : "ObjectType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "f7d9adc9-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "code" : "CreatedBy",
                        "label" : "createdBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                        "name" : "创建人"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "f7d9adc9-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "code" : "CreatedOn",
                        "label" : "createdOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                        "name" : "创建时间"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "f7d9adc9-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 256,
                          "name" : "String"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "code" : "LastChangedBy",
                        "label" : "lastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                        "name" : "最后修改人"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "f7d9adc9-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "displayName" : "日期时间",
                          "name" : "DateTime"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "code" : "LastChangedOn",
                        "label" : "lastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                        "name" : "最后修改时间"
                      } ],
                      "name" : "AdministrativeInfoF7d9",
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "code" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "originalId" : "f7d9adc9-b872-4825-9e00-edf8ea478121",
                    "name" : "数据新增和更新的人和时间"
                  }, {
                    "$type" : "SimpleField",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "readonly" : false,
                    "defaultValue" : "",
                    "id" : "46bbca1f-ddd1-49a3-86ae-ae627375b6fc",
                    "type" : {
                      "$type" : "BooleanType",
                      "displayName" : "布尔",
                      "name" : "Boolean"
                    },
                    "path" : "MomDataState",
                    "code" : "MomDataState",
                    "label" : "momDataState",
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState",
                    "originalId" : "46bbca1f-ddd1-49a3-86ae-ae627375b6fc",
                    "name" : "数据状态（0：有效 1：无效）"
                  }, {
                    "$type" : "ComplexField",
                    "id" : "89aef39b-84f5-4df1-840f-7b806c15b7dc",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "e9f863cc-e8c7-4a6c-9785-380282d5b44e",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX",
                        "code" : "MomSLCRKMX",
                        "label" : "momSLCRKMX",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX",
                        "bindingField" : "momSLCRKMX",
                        "originalId" : "e9f863cc-e8c7-4a6c-9785-380282d5b44e",
                        "name" : "申领出入库信息"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "23b91407-cce1-42e1-aa0a-bd85783db9b2",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_ID",
                        "code" : "ID",
                        "label" : "momSLCRKMX_ID",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_ID",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_ID",
                        "originalId" : "23b91407-cce1-42e1-aa0a-bd85783db9b2",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "a8c74a8d-bdd5-4823-b36f-b4e8f5f25f78",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_ParentID",
                        "code" : "ParentID",
                        "label" : "momSLCRKMX_ParentID",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_ParentID",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_ParentID",
                        "originalId" : "a8c74a8d-bdd5-4823-b36f-b4e8f5f25f78",
                        "name" : "上级对象主键"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "6c0561e7-61dd-4d3e-8b01-1c2ea940514f",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomMaterialId",
                        "code" : "MomMaterialId",
                        "label" : "momSLCRKMX_MomMaterialId",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomMaterialId",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomMaterialId",
                        "originalId" : "6c0561e7-61dd-4d3e-8b01-1c2ea940514f",
                        "name" : "物料id"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "26f753c8-6f87-4944-b50e-11d83a0396d9",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 0,
                          "length" : 0,
                          "name" : "Number"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomQuantity",
                        "code" : "MomQuantity",
                        "label" : "momSLCRKMX_MomQuantity",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomQuantity",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomQuantity",
                        "originalId" : "26f753c8-6f87-4944-b50e-11d83a0396d9",
                        "name" : "出入库数量"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "e9c2756a-cba7-476b-8d64-8e80c8f016ac",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "label" : "momSLCRKMX_MomGoodsAllocation",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomGoodsAllocation",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomGoodsAllocation",
                        "originalId" : "e9c2756a-cba7-476b-8d64-8e80c8f016ac",
                        "name" : "出入库货位"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "999d9f1f-d02a-46a6-9f16-9c247e78a050",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 4000,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomWorkOrderRemarks",
                        "code" : "MomWorkOrderRemarks",
                        "label" : "momSLCRKMX_MomWorkOrderRemarks",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomWorkOrderRemarks",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomWorkOrderRemarks",
                        "originalId" : "999d9f1f-d02a-46a6-9f16-9c247e78a050",
                        "name" : "备注"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "e1a27eff-cb16-48e8-89e3-21dd3e35f5e5",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 0,
                          "length" : 0,
                          "name" : "Number"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomAvailableStock",
                        "code" : "MomAvailableStock",
                        "label" : "momSLCRKMX_MomAvailableStock",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomAvailableStock",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomAvailableStock",
                        "originalId" : "e1a27eff-cb16-48e8-89e3-21dd3e35f5e5",
                        "name" : "可用库存"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "defaultValue" : "",
                        "id" : "4608064a-7679-40c6-83fb-d2eaa11a778a",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomReservoirArea",
                        "code" : "MomReservoirArea",
                        "label" : "momSLCRKMX_MomReservoirArea",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomReservoirArea",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomReservoirArea",
                        "originalId" : "4608064a-7679-40c6-83fb-d2eaa11a778a",
                        "name" : "出入库货区"
                      } ],
                      "entities" : [ ],
                      "primary" : "momSLCRKMX",
                      "displayName" : "申领出入库信息",
                      "name" : "DGMOMGLLJJCKGLSLCRKE9f8"
                    },
                    "path" : "MomSLCRKMX",
                    "code" : "MomSLCRKMX",
                    "label" : "momSLCRKMX",
                    "bindingPath" : "momSLCRKMX",
                    "bindingField" : "momSLCRKMX",
                    "originalId" : "89aef39b-84f5-4df1-840f-7b806c15b7dc",
                    "name" : "申领出入库信息"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "readonly" : false,
                    "path" : "ProfitLossFigures",
                    "id" : "08f5e5be-3861-4d44-9c69-c5a88b7194f9",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "label" : "profitLossFigures",
                    "originalId" : "08f5e5be-3861-4d44-9c69-c5a88b7194f9",
                    "code" : "ProfitLossFigures",
                    "bindingField" : "profitLossFigures",
                    "bindingPath" : "profitLossFigures",
                    "name" : "盈亏数"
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
                    "id" : "7662db33-2b3d-4cd8-a82e-ab4472470e8b",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomPhysicalInventory",
                    "originalId" : "7662db33-2b3d-4cd8-a82e-ab4472470e8b",
                    "bindingPath" : "momPhysicalInventory",
                    "bindingField" : "momPhysicalInventory",
                    "code" : "MomPhysicalInventory",
                    "label" : "momPhysicalInventory"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "displayName" : "盘点任务明细",
                  "name" : "DGMOMGLSYMPDMX"
                },
                "code" : "DGMOMGLSYMPDMX",
                "label" : "dgmomglsympdmxs",
                "name" : "盘点任务明细"
              } ],
              "primary" : "id",
              "displayName" : "盘点任务",
              "name" : "DGMOMGLSYMPD"
            },
            "code" : "DGMOMGLSYMPD",
            "label" : "dgmomglsympds",
            "name" : "盘点任务"
          } ],
          "variables" : [ ],
          "code" : "DGMOMGLHQYPDMX_frm",
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLHQYPDMX_frm",
          "name" : "盘点明细_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLHQYPDMX_state_machine",
          "name" : "盘点明细_frm",
          "uri" : "b28bb701-019b-420f-9884-7fb0ac381c35",
          "code" : "DGMOMGLHQYPDMX_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "盘点任务",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLHQYPDMX_state_machine",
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
            "id" : "cdfd6257-af9d-45f0-8527-3fbf8cfc4373",
            "code" : "toolBarItemClick",
            "name" : "保存点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "db6736ab-547b-4a4e-bffe-4dcb8fc8e01c",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "06debff0-bb3c-4ff4-85fb-e5ea7b1d1a46",
            "code" : "rootviewmodeltoolBarItemClick21",
            "name" : "报溢报损点击事件1",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "db6736ab-547b-4a4e-bffe-4dcb8fc8e01c",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "94046de5-8d13-4bb0-83bf-0aad2687090d",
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
            "isInvalid" : false
          }, {
            "id" : "f8ebb3ab-0bf9-46ce-b6e0-bf496455df25",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "盘点任务",
          "fields" : [ {
            "type" : "Form",
            "id" : "1e77938f-f1ca-4639-b7d5-1be866892a7f",
            "fieldName" : "momTaskCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "7f215f22-e5cf-496e-aef6-5136cc47148b",
            "fieldName" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "972c3084-3b02-46a1-a656-e6685a3460e9",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "dgmomglsympdmx-component-viewmodel",
          "code" : "dgmomglsympdmx-component-viewmodel",
          "name" : "盘点任务明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "7433d708-ecff-4d2a-9d5d-d46276c5e6f0",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "fce76eb2-e4aa-45cb-91aa-23c122f9a441",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "51f9f362-fd9d-46c2-998e-c07d71c092f4",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f73b7c51-6b35-47c5-95d0-3f354639885e",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "a76566ae-cc60-4226-b05f-8ae18652d8d5",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "0a342db1-c71c-45f6-861a-c7ed7feb2c3c",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "5d822903-3c87-4009-b742-e9cdcc395124",
            "fieldName" : "momInventoryNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "19aa1a52-5781-4702-9f51-2c9fda655997",
            "fieldName" : "momEmployeeId_MomEmployeeId_Name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "盘点人员",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "59293075-91d6-4ffa-a348-818c24c5ef73",
            "fieldName" : "momInventoryTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "b1c42c45-6b94-40a0-9425-e1946538c664",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "6e29df5c-6220-44d2-abc8-e8840d272800",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "6a227890-8c36-4fbf-bb37-c81fa7954766",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomglsympdmxs",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "05cddda4-fbe0-444e-8df4-2554fc192632",
            "code" : "dgmomglsympdmxAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9fc029e3-0866-41fe-95ec-0025d562ffed",
            "code" : "dgmomglsympdmxRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomglsympdmx-component}/dgmomglsympdmxs/id}"
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
          "enableValidation" : true,
          "allowEmpty" : true,
          "pagination" : {
            "enable" : false
          }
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
              "class" : "f-page f-page-card f-page-is-mainsubcard"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'盘点明细'}}</h4>"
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
                    "visible" : false,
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
                    "visible" : false,
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "toolBarItemClick",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "text" : "取消",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "Cancel1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "toolBarItem-xbn4",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "报损报溢",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodeltoolBarItemClick21",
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
              "id" : "main-container",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "like-card-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-struct-like-card"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
                }, {
                  "id" : "detail-container",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-struct-wrapper",
                    "style" : "height:100%;"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "detail-section",
                    "type" : "Section",
                    "appearance" : {
                      "class" : "f-section-tabs f-section-in-mainsubcard"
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
                    "enableAccordion" : true,
                    "accordionMode" : "default",
                    "showHeader" : false,
                    "headerTemplate" : "",
                    "titleTemplate" : "",
                    "extendedHeaderAreaTemplate" : "",
                    "toolbarTemplate" : "",
                    "extendedAreaTemplate" : "",
                    "contents" : [ {
                      "id" : "detail-tab",
                      "type" : "Tab",
                      "controlSource" : "Farris",
                      "appearance" : {
                        "class" : "f-component-tabs f-tabs-has-grid"
                      },
                      "selected" : "dgmomglsympdmx-tab-page",
                      "size" : {
                        "height" : null
                      },
                      "position" : "top",
                      "contents" : [ {
                        "id" : "dgmomglsympdmx-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "盘点任务明细",
                        "appearance" : null,
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomglsympdmx-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomglsympdmx-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomglsympdmx-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "dgmomglsympdmxAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "root-viewmodel.dgmomglsympdmx-component-viewmodel.dgmomglsympdmxAddItem1"
                          }, {
                            "id" : "dgmomglsympdmxRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "root-viewmodel.dgmomglsympdmx-component-viewmodel.dgmomglsympdmxRemoveItem1"
                          } ]
                        },
                        "visible" : true
                      } ],
                      "tabChange" : null,
                      "tabRemove" : null,
                      "contentFill" : false,
                      "autoTitleWidth" : false,
                      "titleWidth" : 0,
                      "titleLength" : 7,
                      "visible" : true,
                      "beforeSelect" : null
                    } ],
                    "isScrollSpyItem" : false,
                    "toolbar" : {
                      "id" : "detail-section-toolbar",
                      "type" : "SectionToolbar",
                      "position" : "inHead",
                      "contents" : [ ]
                    }
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false,
                  "inlineStyle" : null
                } ],
                "visible" : true,
                "draggable" : false,
                "isLikeCardContainer" : true,
                "isScrollspyContainer" : false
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
          "componentType" : "form-col-4",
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
            "visible" : false,
            "mainTitle" : "基本信息",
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
            "enableAccordion" : true,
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
                "class" : "f-form-layout farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "momTaskCode_1e77938f_v67j",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "任务编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTaskCode",
                  "field" : "1e77938f-f1ca-4639-b7d5-1be866892a7f",
                  "fullPath" : "MomTaskCode"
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
                "path" : "momTaskCode",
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
                "id" : "momWareHouseId_MomWareHouseId_MomWarehouseName_7f215f22_8v61",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "仓库名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
                  "field" : "7f215f22-e5cf-496e-aef6-5136cc47148b",
                  "fullPath" : "MomWareHouseId.MomWareHouseId_MomWarehouseName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 100,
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
                "path" : "momWareHouseId.momWareHouseId_MomWarehouseName",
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
              }, {
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_972c3084_ypsh",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "库区名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-3 col-el-2"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "972c3084-3b02-46a1-a656-e6685a3460e9",
                  "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 99,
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
                "path" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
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
              } ],
              "controlsInline" : true,
              "formAutoIntl" : true,
              "visible" : false,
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
        }, {
          "id" : "dgmomglsympdmx-component",
          "type" : "Component",
          "viewModel" : "dgmomglsympdmx-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomglsympdmx-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomglsympdmx",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgmomglsympdmxs",
              "fields" : [ {
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_fce76eb2_cq9v",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                  "field" : "fce76eb2-e4aa-45cb-91aa-23c122f9a441",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_fce76eb2_hn2d",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "field" : "fce76eb2-e4aa-45cb-91aa-23c122f9a441"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6a227890_oh4v",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "库区名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                  "field" : "6a227890-8c36-4fbf-bb37-c81fa7954766",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_6a227890_nh5g",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "库区名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                    "field" : "6a227890-8c36-4fbf-bb37-c81fa7954766",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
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
                  "readonly" : false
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_51f9f362_jn7k",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                  "field" : "51f9f362-fd9d-46c2-998e-c07d71c092f4",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_51f9f362_ts77",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "field" : "51f9f362-fd9d-46c2-998e-c07d71c092f4"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_f73b7c51_it6a",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                  "field" : "f73b7c51-6b35-47c5-95d0-3f354639885e",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_f73b7c51_p0i9",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "field" : "f73b7c51-6b35-47c5-95d0-3f354639885e"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_a76566ae_2ue2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                  "field" : "a76566ae-cc60-4226-b05f-8ae18652d8d5",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_a76566ae_g6mo",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "牌号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                    "field" : "a76566ae-cc60-4226-b05f-8ae18652d8d5"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_b1c42c45_x0zk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "检验编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                  "field" : "b1c42c45-6b94-40a0-9425-e1946538c664",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_b1c42c45_9ovc",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "检验编码",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode",
                    "field" : "b1c42c45-6b94-40a0-9425-e1946538c664",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 255,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode",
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
                  "readonly" : false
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_6e29df5c_dwwr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "有效期",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                  "field" : "6e29df5c-6220-44d2-abc8-e8840d272800",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
                "dataType" : "datetime",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_6e29df5c_8i1s",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "有效期",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                    "field" : "6e29df5c-6220-44d2-abc8-e8840d272800",
                    "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity"
                  },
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
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "hourStep" : 1,
                  "minuteStep" : 1,
                  "secondStep" : 1,
                  "firstDayOfWeek" : "mo",
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
                  "localizationType" : "DateTime",
                  "format" : "'yyyy-MM-dd'",
                  "readonly" : false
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_0a342db1_6soo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "货位",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                  "field" : "0a342db1-c71c-45f6-861a-c7ed7feb2c3c",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_0a342db1_ztwf",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "货位",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "field" : "0a342db1-c71c-45f6-861a-c7ed7feb2c3c"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 99,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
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
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_7433d708_vw0d",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "captionTemplate" : null,
                "dataField" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                  "field" : "7433d708-ecff-4d2a-9d5d-d46276c5e6f0",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_7433d708_fc8u",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "实物库存",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                    "field" : "7433d708-ecff-4d2a-9d5d-d46276c5e6f0"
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
                  "minValue" : null,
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
                  "path" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momInventoryNumber_5d822903_o316",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点数量",
                "captionTemplate" : null,
                "dataField" : "momInventoryNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryNumber",
                  "field" : "5d822903-3c87-4009-b742-e9cdcc395124",
                  "fullPath" : "MomInventoryNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryNumber_5d822903_6vm0",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "盘点数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryNumber",
                    "field" : "5d822903-3c87-4009-b742-e9cdcc395124"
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
                  "minValue" : null,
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
                  "path" : "momInventoryNumber",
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
                "captionTipStyler" : ""
              }, {
                "id" : "momEmployeeId_MomEmployeeId_Name_19aa1a52_rtyt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点人员",
                "captionTemplate" : null,
                "dataField" : "momEmployeeId.momEmployeeId_Name",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeId_MomEmployeeId_Name",
                  "field" : "19aa1a52-5781-4702-9f51-2c9fda655997",
                  "fullPath" : "MomEmployeeId.MomEmployeeId_Name"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momEmployeeId_MomEmployeeId_Name_19aa1a52_rcwi",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "盘点人员",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momEmployeeId_MomEmployeeId_Name",
                    "field" : "19aa1a52-5781-4702-9f51-2c9fda655997"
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
                  "path" : "momEmployeeId.momEmployeeId_Name",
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
                "id" : "momInventoryTime_59293075_z0u1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "盘点时间",
                "captionTemplate" : null,
                "dataField" : "momInventoryTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryTime",
                  "field" : "59293075-91d6-4ffa-a348-818c24c5ef73",
                  "fullPath" : "MomInventoryTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momInventoryTime_59293075_alfk",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "盘点时间",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momInventoryTime",
                    "field" : "59293075-91d6-4ffa-a348-818c24c5ef73"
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
                  "path" : "momInventoryTime",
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
                "captionTipStyler" : ""
              } ],
              "appearance" : {
                "class" : "f-component-grid f-utils-fill"
              },
              "size" : null,
              "disable" : false,
              "focusedItem" : null,
              "focusedIndex" : null,
              "pagination" : false,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageList" : false,
              "identifyField" : null,
              "multiSelect" : true,
              "showCheckbox" : true,
              "showAllCheckbox" : true,
              "checkOnSelect" : false,
              "selectOnCheck" : false,
              "selectable" : null,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "editable" : "viewModel.stateMachine['editable']",
              "fieldEditable" : true,
              "fitColumns" : false,
              "autoFitColumns" : false,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "",
              "showLineNumber" : false,
              "appendRow" : "dgmomglsympdmxAddItem1",
              "pageChange" : null,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "virtualized" : false,
              "showFooter" : false,
              "footerTemplate" : "",
              "footerDataFrom" : "client",
              "footerDataCommand" : null,
              "footerHeight" : 29,
              "enableFilterRow" : false,
              "remoteFilter" : false,
              "showFilterBar" : false,
              "useControlPanel" : false,
              "autoHeight" : false,
              "rowClick" : null,
              "showSelectedList" : false,
              "selectedItemFormatter" : null,
              "lineNumberWidth" : 36,
              "enableMorePageSelect" : false,
              "headerWrap" : false,
              "emptyTemplate" : null,
              "emptyDataHeight" : 240,
              "rowHeight" : 30,
              "showPageSize" : false,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "filterType" : "none",
              "enableSmartFilter" : false,
              "lineNumberTitle" : "",
              "maxHeight" : 300,
              "enableHighlightCell" : false,
              "enableEditCellStyle" : false,
              "showRowGroupPanel" : false,
              "enableDragColumn" : false,
              "groupSummaryPosition" : "groupFooterRow",
              "clearSelectionsWhenDataIsEmpty" : true,
              "keepSelect" : true,
              "enableEditByCard" : "none",
              "pageSizeChanged" : null,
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
              "allowEmpty" : true
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
          } ],
          "componentType" : "dataGrid",
          "visible" : true,
          "onInit" : null,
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
            "host" : "05cddda4-fbe0-444e-8df4-2554fc192632",
            "handler" : "AddItem"
          }, {
            "host" : "9fc029e3-0866-41fe-95ec-0025d562ffed",
            "handler" : "RemoveItem"
          }, {
            "host" : "94046de5-8d13-4bb0-83bf-0aad2687090d",
            "handler" : "SaveAndClose"
          }, {
            "host" : "f8ebb3ab-0bf9-46ce-b6e0-bf496455df25",
            "handler" : "Close"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "db6736ab-547b-4a4e-bffe-4dcb8fc8e01c",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "name" : "DGMOMGLHQYPDMX_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "cdfd6257-af9d-45f0-8527-3fbf8cfc4373",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "06debff0-bb3c-4ff4-85fb-e5ea7b1d1a46",
            "handler" : "toolBarItemClick2"
          } ],
          "code" : "DGMOMGLHQYPDMX_frm_Controller",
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
          "events" : [ {
            "code" : "saveclick",
            "name" : "点击保存mx",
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
          "fieldId" : "19aa1a52-5781-4702-9f51-2c9fda655997",
          "expression" : [ ]
        }, {
          "fieldId" : "59293075-91d6-4ffa-a348-818c24c5ef73",
          "expression" : [ ]
        } ],
        "metadataId" : "c50b4cbe-fd73-46b5-864f-185b28326539",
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
                "id" : "cdfd6257-af9d-45f0-8527-3fbf8cfc4373",
                "label" : "toolBarItemClick",
                "name" : "保存点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "db6736ab-547b-4a4e-bffe-4dcb8fc8e01c",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "db6736ab-547b-4a4e-bffe-4dcb8fc8e01c",
                "label" : "DGMOMGLHQYPDMX_frm_Controller",
                "name" : "盘点明细_frm_Controller"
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
                "id" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
                "label" : "Cancel1",
                "name" : "取消变更",
                "handlerName" : "Cancel",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel",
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
            "id" : "toolBarItem-xbn4",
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
                "id" : "06debff0-bb3c-4ff4-85fb-e5ea7b1d1a46",
                "label" : "rootviewmodeltoolBarItemClick21",
                "name" : "报溢报损点击事件1",
                "handlerName" : "toolBarItemClick2",
                "params" : [ ],
                "cmpId" : "db6736ab-547b-4a4e-bffe-4dcb8fc8e01c",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "db6736ab-547b-4a4e-bffe-4dcb8fc8e01c",
                "label" : "DGMOMGLHQYPDMX_frm_Controller",
                "name" : "盘点明细_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dgmomglsympdmxAddButton",
            "viewModelId" : "dgmomglsympdmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsympdmx-component",
                "viewModelId" : "dgmomglsympdmx-component-viewmodel"
              },
              "command" : {
                "id" : "05cddda4-fbe0-444e-8df4-2554fc192632",
                "label" : "dgmomglsympdmxAddItem1",
                "name" : "增加一条子表数据",
                "handlerName" : "AddItem",
                "params" : [ ],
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
            "id" : "dgmomglsympdmxRemoveButton",
            "viewModelId" : "dgmomglsympdmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsympdmx-component",
                "viewModelId" : "dgmomglsympdmx-component-viewmodel"
              },
              "command" : {
                "id" : "9fc029e3-0866-41fe-95ec-0025d562ffed",
                "label" : "dgmomglsympdmxRemoveItem1",
                "name" : "删除一条子表数据",
                "handlerName" : "RemoveItem",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除子表数据的标识",
                  "value" : "{DATA~/#{dgmomglsympdmx-component}/dgmomglsympdmxs/id}"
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
            "id" : "dataGrid_dgmomglsympdmx",
            "viewModelId" : "dgmomglsympdmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsympdmx-component",
                "viewModelId" : "dgmomglsympdmx-component-viewmodel"
              },
              "command" : {
                "id" : "05cddda4-fbe0-444e-8df4-2554fc192632",
                "label" : "dgmomglsympdmxAddItem1",
                "name" : "增加一条子表数据",
                "handlerName" : "AddItem",
                "params" : [ ],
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}