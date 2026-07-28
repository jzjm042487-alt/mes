{
  "Header" : {
    "Code" : "DGMOMGLSYMPDWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
    "CertId" : null,
    "Name" : "盘点任务维护",
    "FileName" : "DGMOMGLSYMPDWH.frm",
    "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c",
    "Language" : null,
    "Extendable" : false,
    "ID" : "f295e66e-eb5f-4a7a-8f36-1ecbf888dc5d",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "359e3909-ecc8-42ff-88b2-f245b2bd9a7b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
      "Code" : "DGMOMGLSYMPDWH.frm",
      "Name" : "DGMOMGLSYMPDWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ae9f1123-c4cc-495a-a600-379f0f159a2c"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "f295e66e-eb5f-4a7a-8f36-1ecbf888dc5d",
    "CreationDate" : null,
    "Contents" : {
      "module" : {
        "id" : "DGMOMGLSYMPDWH",
        "code" : "DGMOMGLSYMPDWH",
        "name" : "盘点任务维护",
        "caption" : "盘点任务维护",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2023-10-04T07:56:00.449Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "2d99e930-989a-4266-b6dc-7cb00b4c137e",
          "eapiCode" : "DGMOMGLSYMPDWH_frm",
          "eapiName" : "盘点任务维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front",
          "name" : "盘点任务维护_frm",
          "id" : "a525b48a-7f9b-4cb1-8efb-6d743e3ca300",
          "sourceType" : "vo",
          "entities" : [ {
            "name" : "盘点任务",
            "id" : "674d7a90-fba4-4592-9c9e-6c839bacd489",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "name" : "主键",
                "id" : "f9737559-5c98-4b60-9195-d1df88acb04a",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id",
                "code" : "ID",
                "label" : "id",
                "originalId" : "f9737559-5c98-4b60-9195-d1df88acb04a"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "name" : "版本",
                "id" : "dfe3f93b-ade2-4311-895c-c0a93d618cc0",
                "type" : {
                  "$type" : "DateTimeType",
                  "name" : "DateTime",
                  "displayName" : "日期时间"
                },
                "path" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version",
                "code" : "Version",
                "label" : "version",
                "originalId" : "dfe3f93b-ade2-4311-895c-c0a93d618cc0"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "任务编号",
                "id" : "4070cecb-2d48-435c-b299-337b0098295d",
                "type" : {
                  "$type" : "StringType",
                  "length" : 36,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomTaskCode",
                "bindingPath" : "momTaskCode",
                "bindingField" : "momTaskCode",
                "code" : "MomTaskCode",
                "label" : "momTaskCode",
                "originalId" : "4070cecb-2d48-435c-b299-337b0098295d"
              }, {
                "$type" : "ComplexField",
                "name" : "盘点仓库",
                "id" : "6b630e95-3cb6-4797-9198-06ec657c1dd4",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "盘点仓库",
                    "id" : "fd34ae99-6fa2-4891-8111-4e4511852644",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId",
                    "bindingPath" : "momWareHouseId.momWareHouseId",
                    "bindingField" : "momWareHouseId",
                    "code" : "MomWareHouseId",
                    "label" : "momWareHouseId",
                    "originalId" : "fd34ae99-6fa2-4891-8111-4e4511852644"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "b2706cfa-c326-4bd6-82dd-fab95594e4f0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_ID",
                    "code" : "ID",
                    "label" : "momWareHouseId_ID",
                    "originalId" : "b2706cfa-c326-4bd6-82dd-fab95594e4f0"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库名称",
                    "id" : "6d6ac8a1-4d2d-4421-b8e7-c208552e9e70",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseName",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseName",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
                    "code" : "MomWarehouseName",
                    "label" : "momWareHouseId_MomWarehouseName",
                    "originalId" : "6d6ac8a1-4d2d-4421-b8e7-c208552e9e70"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库编码",
                    "id" : "36146837-a737-439e-ac34-35e455e22009",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseCode",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseCode",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseCode",
                    "code" : "MomWarehouseCode",
                    "label" : "momWareHouseId_MomWarehouseCode",
                    "originalId" : "36146837-a737-439e-ac34-35e455e22009"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库负责人",
                    "id" : "ddf74219-73fc-485a-a966-90702a4baec3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead",
                    "code" : "MomWarehouseHead",
                    "label" : "momWareHouseId_MomWarehouseHead",
                    "originalId" : "ddf74219-73fc-485a-a966-90702a4baec3"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "所属工厂",
                    "id" : "d23fbb6f-638d-4d99-8ced-db9e3833481f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory",
                    "code" : "MomAffiliatedFactory",
                    "label" : "momWareHouseId_MomAffiliatedFactory",
                    "originalId" : "d23fbb6f-638d-4d99-8ced-db9e3833481f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "ID",
                    "id" : "9d3c00c7-f51e-47af-8888-0507390015fe",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead_ID",
                    "code" : "ID(MomWarehouseHead)",
                    "label" : "momWareHouseId_MomWarehouseHead_ID",
                    "originalId" : "9d3c00c7-f51e-47af-8888-0507390015fe"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "名称",
                    "id" : "24cb16fd-dbe0-4abe-a8ca-b998118b59de",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomWarehouseHead_Name",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomWarehouseHead_Name",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomWarehouseHead_Name",
                    "code" : "Name(MomWarehouseHead)",
                    "label" : "momWareHouseId_MomWarehouseHead_Name",
                    "originalId" : "24cb16fd-dbe0-4abe-a8ca-b998118b59de"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "数据所属车间",
                    "id" : "1fbeca83-2c18-41f0-8d41-c9da320e3700",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_Workshopld",
                    "bindingPath" : "momWareHouseId.momWareHouseId_Workshopld",
                    "bindingField" : "momWareHouseId_MomWareHouseId_Workshopld",
                    "code" : "Workshopld",
                    "label" : "momWareHouseId_Workshopld",
                    "originalId" : "1fbeca83-2c18-41f0-8d41-c9da320e3700"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "5b0bf2ef-01a3-4810-8633-52400051321e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_ID",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory_ID",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory_ID",
                    "code" : "ID(MomAffiliatedFactory)",
                    "label" : "momWareHouseId_MomAffiliatedFactory_ID",
                    "originalId" : "5b0bf2ef-01a3-4810-8633-52400051321e"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "工厂名称",
                    "id" : "54aaa336-07e5-4e1c-80ef-bb108583d7e1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingPath" : "momWareHouseId.momWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "bindingField" : "momWareHouseId_MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "code" : "MomFactoryName(MomAffiliatedFactory)",
                    "label" : "momWareHouseId_MomAffiliatedFactory_MomFactoryName",
                    "originalId" : "54aaa336-07e5-4e1c-80ef-bb108583d7e1"
                  } ],
                  "entities" : [ ],
                  "primary" : "momWareHouseId",
                  "name" : "DGMOMGLLJJCKGLCKXXFd34",
                  "displayName" : "仓库信息"
                },
                "path" : "MomWareHouseId",
                "bindingPath" : "momWareHouseId",
                "bindingField" : "momWareHouseId",
                "code" : "MomWareHouseId",
                "label" : "momWareHouseId",
                "originalId" : "6b630e95-3cb6-4797-9198-06ec657c1dd4"
              }, {
                "$type" : "ComplexField",
                "name" : "盘点库区",
                "id" : "b6c885b7-05c1-42d5-9b5c-7123e33a1d23",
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
                    "id" : "5bb651ad-48fe-4c19-b00d-cd0e99bce6a8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_ID",
                    "code" : "ID",
                    "label" : "momReservoirArea_ID",
                    "originalId" : "5bb651ad-48fe-4c19-b00d-cd0e99bce6a8",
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
                    "id" : "053ed179-3374-434c-a3f0-513e3948ba3d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
                    "code" : "MomReservoirAreaCode",
                    "label" : "momReservoirArea_MomReservoirAreaCode",
                    "originalId" : "053ed179-3374-434c-a3f0-513e3948ba3d",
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
                    "id" : "ff38c106-7555-4ee0-9f73-25ba46f1c53d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
                    "code" : "MomReservoirAreaName",
                    "label" : "momReservoirArea_MomReservoirAreaName",
                    "originalId" : "ff38c106-7555-4ee0-9f73-25ba46f1c53d",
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
                    "id" : "19a1b266-c518-4785-880e-b245132f05bd",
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
                    "originalId" : "19a1b266-c518-4785-880e-b245132f05bd",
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
                    "id" : "c8fe72c4-6f44-4913-a8ad-7c6f62732176",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup",
                    "code" : "MomAssignmentGroup",
                    "label" : "momReservoirArea_MomAssignmentGroup",
                    "originalId" : "c8fe72c4-6f44-4913-a8ad-7c6f62732176",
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
                    "id" : "f632e94f-1419-4e0e-8298-31e0326ff0b0",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_ID",
                    "code" : "ID(MomWarehouseName)",
                    "label" : "momReservoirArea_MomWarehouseName_ID",
                    "originalId" : "f632e94f-1419-4e0e-8298-31e0326ff0b0",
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
                    "id" : "8c735698-8648-42b2-9106-c3a781328deb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 99,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomWarehouseName_MomWarehouseName",
                    "code" : "MomWarehouseName(MomWarehouseName)",
                    "label" : "momReservoirArea_MomWarehouseName_MomWarehouseName",
                    "originalId" : "8c735698-8648-42b2-9106-c3a781328deb",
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
                    "id" : "a49d495c-4384-4e8f-8495-711d733fdc0f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_ID",
                    "code" : "ID(MomAssignmentGroup)",
                    "label" : "momReservoirArea_MomAssignmentGroup_ID",
                    "originalId" : "a49d495c-4384-4e8f-8495-711d733fdc0f",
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
                    "id" : "28494bd2-7bc2-4427-8212-0d805df9c524",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomReservoirArea.MomReservoirArea_MomAssignmentGroup_MomTeamName",
                    "code" : "MomTeamName(MomAssignmentGroup)",
                    "label" : "momReservoirArea_MomAssignmentGroup_MomTeamName",
                    "originalId" : "28494bd2-7bc2-4427-8212-0d805df9c524",
                    "bindingField" : "momReservoirArea_MomReservoirArea_MomAssignmentGroup_MomTeamName",
                    "bindingPath" : "momReservoirArea.momReservoirArea_MomAssignmentGroup_MomTeamName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momReservoirArea",
                  "displayName" : "库区信息",
                  "name" : "DGMOMGLLJJCKGLKQXXAf84"
                },
                "path" : "MomReservoirArea",
                "bindingPath" : "momReservoirArea",
                "bindingField" : "momReservoirArea",
                "code" : "MomReservoirArea",
                "label" : "momReservoirArea",
                "originalId" : "b6c885b7-05c1-42d5-9b5c-7123e33a1d23"
              }, {
                "$type" : "ComplexField",
                "name" : "库存明细id",
                "id" : "825db6a1-e1ee-40e4-9357-21db5cf37dc4",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库存明细id",
                    "id" : "119acb36-80be-4e57-a13c-45521a3cec4f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId",
                    "bindingField" : "momInventoryDetailsId",
                    "code" : "MomInventoryDetailsId",
                    "label" : "momInventoryDetailsId",
                    "originalId" : "119acb36-80be-4e57-a13c-45521a3cec4f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "040ddd82-8393-47f3-8f04-a93be999dfb9",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_ID",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_ID",
                    "code" : "ID",
                    "label" : "momInventoryDetailsId_ID",
                    "originalId" : "040ddd82-8393-47f3-8f04-a93be999dfb9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "可用库存",
                    "id" : "a452e3e4-b5f4-4e6e-a296-07a08e94191a",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomAvailableStock",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomAvailableStock",
                    "code" : "MomAvailableStock",
                    "label" : "momInventoryDetailsId_MomAvailableStock",
                    "originalId" : "a452e3e4-b5f4-4e6e-a296-07a08e94191a"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "待出库数量",
                    "id" : "00982967-d19a-46d4-9f07-3a45ef4aa73f",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomOutBoundQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomOutBoundQuantity",
                    "code" : "MomOutBoundQuantity",
                    "label" : "momInventoryDetailsId_MomOutBoundQuantity",
                    "originalId" : "00982967-d19a-46d4-9f07-3a45ef4aa73f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "实物库存",
                    "id" : "ffe71b79-9ecd-4f7c-84c4-8249633d6be5",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                    "code" : "MomPhysicallnventory",
                    "label" : "momInventoryDetailsId_MomPhysicallnventory",
                    "originalId" : "ffe71b79-9ecd-4f7c-84c4-8249633d6be5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "可领用库存",
                    "id" : "ed3a09ea-6ea2-404f-96f6-4a8fcb2189d3",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomCollectibleQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity",
                    "code" : "MomCollectibleQuantity",
                    "label" : "momInventoryDetailsId_MomCollectibleQuantity",
                    "originalId" : "ed3a09ea-6ea2-404f-96f6-4a8fcb2189d3"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "出入库明细id",
                    "id" : "b201df2c-6d33-4f1b-ad1e-f7e1edabac34",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomlnOrOutBoundId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomlnOrOutBoundId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomlnOrOutBoundId",
                    "code" : "MomlnOrOutBoundId",
                    "label" : "momInventoryDetailsId_MomlnOrOutBoundId",
                    "originalId" : "b201df2c-6d33-4f1b-ad1e-f7e1edabac34"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库id",
                    "id" : "7d861725-fc9c-490a-b530-6844a7d34b7b",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouseId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouseId",
                    "code" : "MomWarehouseId",
                    "label" : "momInventoryDetailsId_MomWarehouseId",
                    "originalId" : "7d861725-fc9c-490a-b530-6844a7d34b7b"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库区id",
                    "id" : "2cb328d5-c24f-46fa-8b23-5aa4d869d767",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId",
                    "code" : "MomReservoirAreaId",
                    "label" : "momInventoryDetailsId_MomReservoirAreaId",
                    "originalId" : "2cb328d5-c24f-46fa-8b23-5aa4d869d767"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "物料信息id",
                    "id" : "64001f87-a4ea-4867-a8d9-6d5580255da0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId",
                    "code" : "MomMaterialId",
                    "label" : "momInventoryDetailsId_MomMaterialId",
                    "originalId" : "64001f87-a4ea-4867-a8d9-6d5580255da0"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "货位id",
                    "id" : "07441080-c0fa-4e73-85b6-a2e81f189a68",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocationId",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocationId",
                    "code" : "MomGoodsAllocationId",
                    "label" : "momInventoryDetailsId_MomGoodsAllocationId",
                    "originalId" : "07441080-c0fa-4e73-85b6-a2e81f189a68"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "开始烘焙时间",
                    "id" : "76b93e33-3425-4dd4-9b9c-46a07855c28d",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomStartBakingTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomStartBakingTime",
                    "code" : "MomStartBakingTime",
                    "label" : "momInventoryDetailsId_MomStartBakingTime",
                    "originalId" : "76b93e33-3425-4dd4-9b9c-46a07855c28d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "完成烘焙时间",
                    "id" : "134ac0c2-f269-437c-9d88-66a6e296b6e4",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomEndBakingTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomEndBakingTime",
                    "code" : "MomEndBakingTime",
                    "label" : "momInventoryDetailsId_MomEndBakingTime",
                    "originalId" : "134ac0c2-f269-437c-9d88-66a6e296b6e4"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "物料编码",
                    "id" : "eec522c4-f3d2-49bd-8c39-9867203c119e",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "code" : "MomMaterialCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                    "originalId" : "eec522c4-f3d2-49bd-8c39-9867203c119e"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "物料名称",
                    "id" : "dacaeb58-7b75-4673-b74e-a35346a06354",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "code" : "MomMaterialName(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialName",
                    "originalId" : "dacaeb58-7b75-4673-b74e-a35346a06354"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "规格",
                    "id" : "53f83d67-4b80-4148-ab6e-030dd79a085d",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "code" : "MomSpecifications(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomSpecifications",
                    "originalId" : "53f83d67-4b80-4148-ab6e-030dd79a085d"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "牌号",
                    "id" : "5683832e-3a9c-4d3f-ae3c-f4dd7dee6835",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                    "code" : "MomMark(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomMark",
                    "originalId" : "5683832e-3a9c-4d3f-ae3c-f4dd7dee6835"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "单位",
                    "id" : "04a2cde3-cabc-4ece-b9ab-361d66bb42fc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomUnit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomUnit",
                    "code" : "MomUnit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomUnit",
                    "originalId" : "04a2cde3-cabc-4ece-b9ab-361d66bb42fc"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "有效期",
                    "id" : "2d4c4eef-cb86-4c08-9e5d-6c657f126e9f",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "code" : "MomPeriodValidity(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                    "originalId" : "2d4c4eef-cb86-4c08-9e5d-6c657f126e9f"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库名称",
                    "id" : "d894292b-7220-4a0a-b6dc-fa1a52da94c2",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "code" : "MomWarehouseName(MomWarehouseId)",
                    "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                    "originalId" : "d894292b-7220-4a0a-b6dc-fa1a52da94c2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "仓库编码",
                    "id" : "0fd44d74-155d-4223-bb06-125074453d09",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 30,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "code" : "MomWarehouseCode(MomWarehouseId)",
                    "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                    "originalId" : "0fd44d74-155d-4223-bb06-125074453d09"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "数量",
                    "id" : "637339db-1eb4-4155-bf6b-15ad9d4e75d9",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomQuantity",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomQuantity",
                    "code" : "MomQuantity(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomQuantity",
                    "originalId" : "637339db-1eb4-4155-bf6b-15ad9d4e75d9"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "超期时间",
                    "id" : "e9edbe54-577a-4906-b03c-2f0161e30465",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "code" : "MomOverdueTime(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                    "originalId" : "e9edbe54-577a-4906-b03c-2f0161e30465"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "工号",
                    "id" : "4f3a748e-3248-4033-ad34-c64d65ea72c4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "code" : "MomJobNumber(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomJobNumber",
                    "originalId" : "4f3a748e-3248-4033-ad34-c64d65ea72c4"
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
                    "id" : "1cad9d77-0421-4857-a9ff-0e70a240fd5a",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "code" : "MomInspectionCode(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                    "originalId" : "1cad9d77-0421-4857-a9ff-0e70a240fd5a"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "发放时间",
                    "id" : "9335a5ab-b9e3-4eac-b301-5f47f9c18ad2",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "code" : "MomDistributionTime(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                    "originalId" : "9335a5ab-b9e3-4eac-b301-5f47f9c18ad2"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库存上限",
                    "id" : "86e28a99-854b-432c-9498-7cc2af6674d5",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "code" : "MomInventoryUpperLimit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                    "originalId" : "86e28a99-854b-432c-9498-7cc2af6674d5"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "库存下限",
                    "id" : "ae9bc9cb-8ad2-4fc9-8382-80c6899911aa",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 0,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 0
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "code" : "MomInventoryLowerLimit(MomMaterialId)",
                    "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                    "originalId" : "ae9bc9cb-8ad2-4fc9-8382-80c6899911aa"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "货位",
                    "id" : "0f36da58-235e-404e-9cd5-9ab99817c053",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 99,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                    "label" : "momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                    "originalId" : "0f36da58-235e-404e-9cd5-9ab99817c053"
                  } ],
                  "entities" : [ ],
                  "primary" : "momInventoryDetailsId",
                  "name" : "DGMOMGLLJJCKGLKCMX119a",
                  "displayName" : "库存明细"
                },
                "path" : "MomInventoryDetailsId",
                "bindingPath" : "momInventoryDetailsId",
                "bindingField" : "momInventoryDetailsId",
                "code" : "MomInventoryDetailsId",
                "label" : "momInventoryDetailsId",
                "originalId" : "825db6a1-e1ee-40e4-9357-21db5cf37dc4"
              }, {
                "$type" : "SimpleField",
                "name" : "指定人员id",
                "id" : "91a5c556-eb6b-4c3c-91b5-f3e434fe16a0",
                "type" : {
                  "$type" : "StringType",
                  "length" : 4000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDesignatedPeopleId",
                "bindingPath" : "momDesignatedPeopleId",
                "bindingField" : "momDesignatedPeopleId",
                "code" : "MomDesignatedPeopleId",
                "label" : "momDesignatedPeopleId",
                "originalId" : "91a5c556-eb6b-4c3c-91b5-f3e434fe16a0",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "editor" : {
                  "$type" : "TextBox"
                }
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "name" : "盘点状态",
                "id" : "1590a0d7-a0b5-40be-a4cf-163325b3b27a",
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
                "bindingPath" : "momInventoryState",
                "bindingField" : "momInventoryState",
                "code" : "MomInventoryState",
                "label" : "momInventoryState",
                "originalId" : "1590a0d7-a0b5-40be-a4cf-163325b3b27a"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "3fac3a68-456a-4de3-b2ce-1e2cf26c2f98",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo3fac",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "创建人",
                    "id" : "3fac3a68-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "3fac3a68-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "3fac3a68-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "3fac3a68-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "3fac3a68-456a-4de3-b2ce-1e2cf26c2f98"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "require" : false,
                "name" : "数据状态（0：有效 1：无效）",
                "id" : "cc64f370-1368-45a1-ba7e-0a2a20d91265",
                "type" : {
                  "$type" : "BooleanType",
                  "name" : "Boolean",
                  "displayName" : "布尔"
                },
                "path" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "cc64f370-1368-45a1-ba7e-0a2a20d91265"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "readonly" : false,
                "require" : false,
                "name" : "指定人员名称",
                "id" : "3b056837-0cec-4357-ab60-0260c6474f4c",
                "type" : {
                  "$type" : "StringType",
                  "length" : 4000,
                  "name" : "String",
                  "displayName" : "字符串"
                },
                "path" : "MomDesignatedPeopleName",
                "originalId" : "3b056837-0cec-4357-ab60-0260c6474f4c",
                "bindingField" : "momDesignatedPeopleName",
                "bindingPath" : "momDesignatedPeopleName",
                "code" : "MomDesignatedPeopleName",
                "label" : "momDesignatedPeopleName"
              } ],
              "entities" : [ {
                "name" : "盘点任务明细",
                "id" : "303b39aa-7ce6-4187-81fe-9962770ff027",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : true,
                    "name" : "主键",
                    "id" : "5517cd11-3af1-4670-8a66-455fcc655d06",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "bindingPath" : "id",
                    "bindingField" : "id",
                    "code" : "ID",
                    "label" : "id",
                    "originalId" : "5517cd11-3af1-4670-8a66-455fcc655d06"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : true,
                    "name" : "上级对象主键",
                    "id" : "df83fc5a-459f-4b3a-8020-3e29ee6e01bc",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID",
                    "code" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "df83fc5a-459f-4b3a-8020-3e29ee6e01bc"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "库存明细id",
                    "id" : "032e7ba2-3c83-409c-9373-c4f833e91bf6",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库存明细id",
                        "id" : "bd64429c-b208-459c-a702-d5b2bd1edb86",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId",
                        "bindingField" : "momInventoryDetailsId",
                        "code" : "MomInventoryDetailsId",
                        "label" : "momInventoryDetailsId",
                        "originalId" : "bd64429c-b208-459c-a702-d5b2bd1edb86"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "79df4617-dfdf-42b3-a5dc-6ee39f28cefb",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_ID",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_ID",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_ID",
                        "code" : "ID",
                        "label" : "momInventoryDetailsId_ID",
                        "originalId" : "79df4617-dfdf-42b3-a5dc-6ee39f28cefb"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "可用库存",
                        "id" : "2739625a-35cf-47c7-a05f-15d5a9bee951",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomAvailableStock",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomAvailableStock",
                        "code" : "MomAvailableStock",
                        "label" : "momInventoryDetailsId_MomAvailableStock",
                        "originalId" : "2739625a-35cf-47c7-a05f-15d5a9bee951"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "待出库数量",
                        "id" : "63ffb93c-386c-4fbb-adab-a94213fa5528",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomOutBoundQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomOutBoundQuantity",
                        "code" : "MomOutBoundQuantity",
                        "label" : "momInventoryDetailsId_MomOutBoundQuantity",
                        "originalId" : "63ffb93c-386c-4fbb-adab-a94213fa5528"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "实物库存",
                        "id" : "bc9d964f-5fd2-466d-89b3-2c74df3f69c8",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory",
                        "code" : "MomPhysicallnventory",
                        "label" : "momInventoryDetailsId_MomPhysicallnventory",
                        "originalId" : "bc9d964f-5fd2-466d-89b3-2c74df3f69c8"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "可领用库存",
                        "id" : "707df518-6439-498c-a60a-057daba20492",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomCollectibleQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomCollectibleQuantity",
                        "code" : "MomCollectibleQuantity",
                        "label" : "momInventoryDetailsId_MomCollectibleQuantity",
                        "originalId" : "707df518-6439-498c-a60a-057daba20492"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "仓库id",
                        "id" : "c83359c8-3845-4e6f-973e-428d3741ae0a",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouseId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouseId",
                        "code" : "MomWarehouseId",
                        "label" : "momInventoryDetailsId_MomWarehouseId",
                        "originalId" : "c83359c8-3845-4e6f-973e-428d3741ae0a"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库区id",
                        "id" : "25c45bcc-9371-458a-99a8-fb80724b9caf",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId",
                        "code" : "MomReservoirAreaId",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId",
                        "originalId" : "25c45bcc-9371-458a-99a8-fb80724b9caf"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "物料信息id",
                        "id" : "78fec5cf-05bd-4a99-8816-064ce4e510b5",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId",
                        "code" : "MomMaterialId",
                        "label" : "momInventoryDetailsId_MomMaterialId",
                        "originalId" : "78fec5cf-05bd-4a99-8816-064ce4e510b5"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "货位id",
                        "id" : "2a6039a6-1be9-4b84-926b-67e56d282298",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocationId",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocationId",
                        "code" : "MomGoodsAllocationId",
                        "label" : "momInventoryDetailsId_MomGoodsAllocationId",
                        "originalId" : "2a6039a6-1be9-4b84-926b-67e56d282298"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "开始烘焙时间",
                        "id" : "c64c761f-f576-4640-9e37-a53236c535d7",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomStartBakingTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomStartBakingTime",
                        "code" : "MomStartBakingTime",
                        "label" : "momInventoryDetailsId_MomStartBakingTime",
                        "originalId" : "c64c761f-f576-4640-9e37-a53236c535d7"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "完成烘焙时间",
                        "id" : "d2f8c801-e01c-4fc1-87ae-1d80d9beadab",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomEndBakingTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomEndBakingTime",
                        "code" : "MomEndBakingTime",
                        "label" : "momInventoryDetailsId_MomEndBakingTime",
                        "originalId" : "d2f8c801-e01c-4fc1-87ae-1d80d9beadab"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "仓库名称",
                        "id" : "94041e29-eacd-420c-a6ee-c24cb065589b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 100,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "code" : "MomWarehouseName(MomWarehouseId)",
                        "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseName",
                        "originalId" : "94041e29-eacd-420c-a6ee-c24cb065589b"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "仓库编码",
                        "id" : "785a4e33-349a-4741-9e0d-f6909639150e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "code" : "MomWarehouseCode(MomWarehouseId)",
                        "label" : "momInventoryDetailsId_MomWarehouse_MomWarehouseCode",
                        "originalId" : "785a4e33-349a-4741-9e0d-f6909639150e"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "物料编码",
                        "id" : "b0053d35-ec7f-443d-b57f-f6352a2ce059",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "code" : "MomMaterialCode(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialCode",
                        "originalId" : "b0053d35-ec7f-443d-b57f-f6352a2ce059"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "物料名称",
                        "id" : "f1b85f18-d387-493e-9e9f-9118e862e498",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "code" : "MomMaterialName(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMaterialName",
                        "originalId" : "f1b85f18-d387-493e-9e9f-9118e862e498"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "规格",
                        "id" : "d30eddf2-514e-41c0-a133-36807b19527b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "code" : "MomSpecifications(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomSpecifications",
                        "originalId" : "d30eddf2-514e-41c0-a133-36807b19527b"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "牌号",
                        "id" : "7014c8c3-ad92-49e8-b2f9-dcb1c57da6af",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark",
                        "code" : "MomMark(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomMark",
                        "originalId" : "7014c8c3-ad92-49e8-b2f9-dcb1c57da6af"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "有效期",
                        "id" : "f451365a-13b3-4b4f-b665-b8a660295220",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "code" : "MomPeriodValidity(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomPeriodValidity",
                        "originalId" : "f451365a-13b3-4b4f-b665-b8a660295220"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "单位",
                        "id" : "cac63baf-50f4-424d-a340-27127af25b57",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomUnit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomUnit",
                        "code" : "MomUnit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomUnit",
                        "originalId" : "cac63baf-50f4-424d-a340-27127af25b57"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "数量",
                        "id" : "05b3d26a-f677-4f44-98bb-811fd39543aa",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomQuantity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomQuantity",
                        "code" : "MomQuantity(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomQuantity",
                        "originalId" : "05b3d26a-f677-4f44-98bb-811fd39543aa"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "超期时间",
                        "id" : "9fd08c9b-f4cb-44e3-9d28-2b2d9bc52121",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "code" : "MomOverdueTime(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomOverdueTime",
                        "originalId" : "9fd08c9b-f4cb-44e3-9d28-2b2d9bc52121"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "工号",
                        "id" : "f3a54880-c09b-4582-8075-5fb2481a1882",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "code" : "MomJobNumber(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomJobNumber",
                        "originalId" : "f3a54880-c09b-4582-8075-5fb2481a1882"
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
                        "id" : "4790dbbf-1a4d-4952-9e56-484885b79a40",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "code" : "MomInspectionCode(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInspectionCode",
                        "originalId" : "4790dbbf-1a4d-4952-9e56-484885b79a40"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "发放时间",
                        "id" : "eb775513-25ca-4686-9683-1f49a9f9786e",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "code" : "MomDistributionTime(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomDistributionTime",
                        "originalId" : "eb775513-25ca-4686-9683-1f49a9f9786e"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库存上限",
                        "id" : "0ba89195-0c6b-4c5c-bbdc-6b8d1542bc85",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "code" : "MomInventoryUpperLimit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
                        "originalId" : "0ba89195-0c6b-4c5c-bbdc-6b8d1542bc85"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库存下限",
                        "id" : "137c3647-0e7e-4b9b-bbe1-95a38ab1de59",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "code" : "MomInventoryLowerLimit(MomMaterialId)",
                        "label" : "momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
                        "originalId" : "137c3647-0e7e-4b9b-bbe1-95a38ab1de59"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "货位",
                        "id" : "dfdd8811-668c-433a-9c0b-dd28fbc829f1",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation(MomGoodsAllocationId)",
                        "label" : "momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
                        "originalId" : "dfdd8811-668c-433a-9c0b-dd28fbc829f1"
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
                        "id" : "539dd6db-a054-436a-9e48-8dbb0d237cea",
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
                        "originalId" : "539dd6db-a054-436a-9e48-8dbb0d237cea",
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
                        "id" : "063ddce2-a94f-4393-87a3-35e88d70d226",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity",
                        "code" : "MomPeriodValidity",
                        "originalId" : "063ddce2-a94f-4393-87a3-35e88d70d226",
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
                        "id" : "451d2b80-d287-4c04-84b5-33dc2a7d6b95",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName(MomReservoirAreaId)",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName",
                        "originalId" : "451d2b80-d287-4c04-84b5-33dc2a7d6b95",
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
                        "id" : "088c9096-a6d9-4047-b0f0-4e1a1c6da655",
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
                        "originalId" : "088c9096-a6d9-4047-b0f0-4e1a1c6da655",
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
                        "id" : "8cec4298-64b2-4750-ad77-aea7bdfe96aa",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 30,
                          "name" : "String"
                        },
                        "path" : "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode(MomReservoirAreaId)",
                        "label" : "momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "originalId" : "8cec4298-64b2-4750-ad77-aea7bdfe96aa",
                        "bindingField" : "momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode",
                        "bindingPath" : "momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode"
                      } ],
                      "entities" : [ ],
                      "primary" : "momInventoryDetailsId",
                      "name" : "DGMOMGLLJJCKGLKCMXBd64",
                      "displayName" : "库存明细"
                    },
                    "path" : "MomInventoryDetailsId",
                    "bindingPath" : "momInventoryDetailsId",
                    "bindingField" : "momInventoryDetailsId",
                    "code" : "MomInventoryDetailsId",
                    "label" : "momInventoryDetailsId",
                    "originalId" : "032e7ba2-3c83-409c-9373-c4f833e91bf6"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "盘点数量",
                    "id" : "b20c8a0e-f2c8-4667-be72-f49d77ebf030",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomInventoryNumber",
                    "bindingPath" : "momInventoryNumber",
                    "bindingField" : "momInventoryNumber",
                    "code" : "MomInventoryNumber",
                    "label" : "momInventoryNumber",
                    "originalId" : "b20c8a0e-f2c8-4667-be72-f49d77ebf030"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "操作人员",
                    "id" : "d551a82a-3681-4534-a3aa-ccc92d331d81",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "操作人员",
                        "id" : "2ad34c58-c381-4670-a19a-f9a7f5625cd2",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId",
                        "bindingPath" : "momEmployeeId.momEmployeeId",
                        "bindingField" : "momEmployeeId",
                        "code" : "MomEmployeeId",
                        "label" : "momEmployeeId",
                        "originalId" : "2ad34c58-c381-4670-a19a-f9a7f5625cd2"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "ID",
                        "id" : "6d47d988-3ad5-4d57-9268-6fbdcb285221",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_ID",
                        "bindingPath" : "momEmployeeId.momEmployeeId_ID",
                        "bindingField" : "momEmployeeId_MomEmployeeId_ID",
                        "code" : "ID",
                        "label" : "momEmployeeId_ID",
                        "originalId" : "6d47d988-3ad5-4d57-9268-6fbdcb285221"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "编号",
                        "id" : "d8dc0cd9-574f-432c-9e38-35c212513c53",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_Code",
                        "bindingPath" : "momEmployeeId.momEmployeeId_Code",
                        "bindingField" : "momEmployeeId_MomEmployeeId_Code",
                        "code" : "Code",
                        "label" : "momEmployeeId_Code",
                        "originalId" : "d8dc0cd9-574f-432c-9e38-35c212513c53"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "名称",
                        "id" : "692df63e-2283-4dbe-927c-080edb0e1c83",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomEmployeeId.MomEmployeeId_Name",
                        "bindingPath" : "momEmployeeId.momEmployeeId_Name",
                        "bindingField" : "momEmployeeId_MomEmployeeId_Name",
                        "code" : "Name",
                        "label" : "momEmployeeId_Name",
                        "originalId" : "692df63e-2283-4dbe-927c-080edb0e1c83"
                      } ],
                      "entities" : [ ],
                      "primary" : "momEmployeeId",
                      "name" : "GspUser2ad3",
                      "displayName" : "用户"
                    },
                    "path" : "MomEmployeeId",
                    "bindingPath" : "momEmployeeId",
                    "bindingField" : "momEmployeeId",
                    "code" : "MomEmployeeId",
                    "label" : "momEmployeeId",
                    "originalId" : "d551a82a-3681-4534-a3aa-ccc92d331d81"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "盘点时间",
                    "id" : "1dbda9b5-4a04-4fa1-9b80-bef8dfa25ea9",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomInventoryTime",
                    "bindingPath" : "momInventoryTime",
                    "bindingField" : "momInventoryTime",
                    "code" : "MomInventoryTime",
                    "label" : "momInventoryTime",
                    "originalId" : "1dbda9b5-4a04-4fa1-9b80-bef8dfa25ea9"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "数据新增和更新的人和时间",
                    "id" : "1f8c0660-2350-43af-8f07-e3c45c1ada58",
                    "type" : {
                      "$type" : "ObjectType",
                      "name" : "AdministrativeInfo1f8c",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "创建人",
                        "id" : "1f8c0660-cbd0-415b-b9b5-2dd85c02e3d8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.CreatedBy",
                        "bindingPath" : "momCreateEdit.createdBy",
                        "bindingField" : "momCreateEdit_CreatedBy",
                        "code" : "CreatedBy",
                        "label" : "createdBy",
                        "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "创建时间",
                        "id" : "1f8c0660-1961-459e-8e08-c613ea144d1c",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.CreatedOn",
                        "bindingPath" : "momCreateEdit.createdOn",
                        "bindingField" : "momCreateEdit_CreatedOn",
                        "code" : "CreatedOn",
                        "label" : "createdOn",
                        "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "最后修改人",
                        "id" : "1f8c0660-db7d-4441-a911-2d11ca7e8a44",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 256,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomCreateEdit.LastChangedBy",
                        "bindingPath" : "momCreateEdit.lastChangedBy",
                        "bindingField" : "momCreateEdit_LastChangedBy",
                        "code" : "LastChangedBy",
                        "label" : "lastChangedBy",
                        "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "最后修改时间",
                        "id" : "1f8c0660-495b-4f29-a8fa-30644dd72fe6",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomCreateEdit.LastChangedOn",
                        "bindingPath" : "momCreateEdit.lastChangedOn",
                        "bindingField" : "momCreateEdit_LastChangedOn",
                        "code" : "LastChangedOn",
                        "label" : "lastChangedOn",
                        "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                      } ],
                      "displayName" : "更新信息"
                    },
                    "path" : "MomCreateEdit",
                    "bindingPath" : "momCreateEdit",
                    "bindingField" : "momCreateEdit",
                    "code" : "MomCreateEdit",
                    "label" : "momCreateEdit",
                    "originalId" : "1f8c0660-2350-43af-8f07-e3c45c1ada58"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "name" : "数据状态（0：有效 1：无效）",
                    "id" : "81b5e090-34db-4b4b-a8f5-8c6c753ec2ef",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState",
                    "code" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "81b5e090-34db-4b4b-a8f5-8c6c753ec2ef"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "申领出入库信息",
                    "id" : "e29289a6-11c0-429f-9f14-ba3b742816eb",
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
                        "name" : "申领出入库信息",
                        "id" : "e9f863cc-e8c7-4a6c-9785-380282d5b44e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX",
                        "originalId" : "e9f863cc-e8c7-4a6c-9785-380282d5b44e",
                        "bindingField" : "momSLCRKMX",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX",
                        "label" : "momSLCRKMX",
                        "code" : "MomSLCRKMX"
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
                        "id" : "ebad5256-c210-4075-aed6-e70414c9781e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_ID",
                        "originalId" : "ebad5256-c210-4075-aed6-e70414c9781e",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_ID",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_ID",
                        "label" : "momSLCRKMX_ID",
                        "code" : "ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "上级对象主键",
                        "id" : "77f1fe41-5de1-40d5-af90-7f07389bd834",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_ParentID",
                        "originalId" : "77f1fe41-5de1-40d5-af90-7f07389bd834",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_ParentID",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_ParentID",
                        "label" : "momSLCRKMX_ParentID",
                        "code" : "ParentID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "物料id",
                        "id" : "17157b07-2c7c-4da5-a249-2e08c78c5143",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomMaterialId",
                        "originalId" : "17157b07-2c7c-4da5-a249-2e08c78c5143",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomMaterialId",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomMaterialId",
                        "label" : "momSLCRKMX_MomMaterialId",
                        "code" : "MomMaterialId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "name" : "出入库数量",
                        "id" : "461aa951-eea6-47f2-9eb7-ac28ec106b72",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomQuantity",
                        "originalId" : "461aa951-eea6-47f2-9eb7-ac28ec106b72",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomQuantity",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomQuantity",
                        "label" : "momSLCRKMX_MomQuantity",
                        "code" : "MomQuantity"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "出入库货位",
                        "id" : "51d792be-ffa6-4c19-a4b3-42013ff1b0b3",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomGoodsAllocation",
                        "originalId" : "51d792be-ffa6-4c19-a4b3-42013ff1b0b3",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomGoodsAllocation",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomGoodsAllocation",
                        "label" : "momSLCRKMX_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "备注",
                        "id" : "9f8f9e4e-9c82-494d-b0f5-61f8a438f11d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 4000,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomWorkOrderRemarks",
                        "originalId" : "9f8f9e4e-9c82-494d-b0f5-61f8a438f11d",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomWorkOrderRemarks",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomWorkOrderRemarks",
                        "label" : "momSLCRKMX_MomWorkOrderRemarks",
                        "code" : "MomWorkOrderRemarks"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "name" : "可用库存",
                        "id" : "0523aa97-5818-40fd-957e-dede3641a5e1",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomAvailableStock",
                        "originalId" : "0523aa97-5818-40fd-957e-dede3641a5e1",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomAvailableStock",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomAvailableStock",
                        "label" : "momSLCRKMX_MomAvailableStock",
                        "code" : "MomAvailableStock"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "name" : "出入库货区",
                        "id" : "ab9bf0aa-9f05-4e40-bfb2-94ae42ccc17c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomSLCRKMX.MomSLCRKMX_MomReservoirArea",
                        "originalId" : "ab9bf0aa-9f05-4e40-bfb2-94ae42ccc17c",
                        "bindingField" : "momSLCRKMX_MomSLCRKMX_MomReservoirArea",
                        "bindingPath" : "momSLCRKMX.momSLCRKMX_MomReservoirArea",
                        "label" : "momSLCRKMX_MomReservoirArea",
                        "code" : "MomReservoirArea"
                      } ],
                      "entities" : [ ],
                      "primary" : "momSLCRKMX",
                      "name" : "DGMOMGLLJJCKGLSLCRKE9f8",
                      "displayName" : "申领出入库信息"
                    },
                    "path" : "MomSLCRKMX",
                    "originalId" : "e29289a6-11c0-429f-9f14-ba3b742816eb",
                    "bindingField" : "momSLCRKMX",
                    "bindingPath" : "momSLCRKMX",
                    "label" : "momSLCRKMX",
                    "code" : "MomSLCRKMX"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "盈亏数",
                    "id" : "924774df-ca81-4d7c-ab7c-b5212e77ff8d",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "ProfitLossFigures",
                    "originalId" : "924774df-ca81-4d7c-ab7c-b5212e77ff8d",
                    "bindingPath" : "profitLossFigures",
                    "bindingField" : "profitLossFigures",
                    "code" : "ProfitLossFigures",
                    "label" : "profitLossFigures"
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
                    "id" : "c33a6dda-19ed-4121-b9b4-5f9915f20258",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomPhysicalInventory",
                    "originalId" : "c33a6dda-19ed-4121-b9b4-5f9915f20258",
                    "bindingPath" : "momPhysicalInventory",
                    "bindingField" : "momPhysicalInventory",
                    "code" : "MomPhysicalInventory",
                    "label" : "momPhysicalInventory"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "name" : "DGMOMGLSYMPDMX",
                  "displayName" : "盘点任务明细"
                },
                "code" : "DGMOMGLSYMPDMX",
                "label" : "dgmomglsympdmxs"
              } ],
              "primary" : "id",
              "name" : "DGMOMGLSYMPD",
              "displayName" : "盘点任务"
            },
            "code" : "DGMOMGLSYMPD",
            "label" : "dgmomglsympds"
          } ],
          "code" : "DGMOMGLSYMPDWH_frm",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/DGMOMGLSYMPDWH_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "DGMOMGLSYMPDWH_state_machine",
          "name" : "盘点任务维护_frm",
          "uri" : "73f8aeec-4118-4256-8f61-d112fe0d036b",
          "code" : "DGMOMGLSYMPDWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYPD.DGMOMGLHQYPD.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "盘点任务",
          "fields" : [ ],
          "stateMachine" : "DGMOMGLSYMPDWH_state_machine",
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
            "id" : "1bf79484-e502-4cf8-b2d3-b19df0b3a3f1",
            "code" : "toolBarItemClick",
            "name" : "确定点击事件",
            "params" : [ {
              "name" : "id",
              "shownName" : "id",
              "value" : "{DATA~/#{root-component}/id}"
            }, {
              "name" : "wuliao",
              "shownName" : "wuliao",
              "value" : "{DATA~/#{dgmomglsympdmx-ukrc-component}/dgmomglsympdmxs/momInventoryDetailsId/momInventoryDetailsId}"
            }, {
              "name" : "cangku",
              "shownName" : "cangku",
              "value" : "{DATA~/#{basic-form-component}/momWareHouseId/momWareHouseId_MomWarehouseName}"
            }, {
              "name" : "kuqu",
              "shownName" : "kuqu",
              "value" : "{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea_MomReservoirAreaName}"
            }, {
              "name" : "inventoryMxId",
              "shownName" : "inventoryMxId",
              "value" : "{DATA~/#{dgmomglsympdmx-ukrc-component}/dgmomglsympdmxs/momInventoryDetailsId/momInventoryDetailsId}"
            } ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "b7860694-d89e-4b2e-8083-208bc2ffb4b7",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "82c7ce02-4f55-4a9d-b74c-f7a9af7fa91d",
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
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "a5bc0299-68c5-4fe6-8d81-66c0e3bbf5d0",
            "code" : "rootviewmodelmyload1",
            "name" : "自定义初始化1",
            "params" : [ ],
            "handlerName" : "myload",
            "cmpId" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "e0888385-b34d-4a00-a030-944dee897e37",
            "code" : "momWareHouseId",
            "name" : "仓库id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "c63de43d-3a4e-432f-ba72-f416149846cd",
            "code" : "momReservoirAreaId",
            "name" : "库区id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "72e8f28e-1622-4042-8d47-5a55f16d3dc3",
            "code" : "addshow",
            "name" : "新增显示",
            "type" : "Boolean",
            "category" : "locale"
          }, {
            "id" : "41140a10-4984-420b-8a1f-2fcd4f92d1c6",
            "code" : "editshow",
            "name" : "编辑显示",
            "type" : "Boolean",
            "category" : "locale"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "盘点任务",
          "fields" : [ {
            "type" : "Form",
            "id" : "6d6ac8a1-4d2d-4421-b8e7-c208552e9e70",
            "fieldName" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPD.momWareHouseId_MomWareHouseId_MomWarehouseName",
                  "displayName" : "仓库帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momWarehouseName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWareHouseId.momWareHouseId','momWarehouseName':'momWareHouseId.momWareHouseId_MomWarehouseName'}",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33"
              },
              "name" : "仓库名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "3b056837-0cec-4357-ab60-0260c6474f4c",
            "fieldName" : "momDesignatedPeopleName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPD.momDesignatedPeopleName",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "name",
                "displayType" : "List",
                "mapFields" : "{'id':'momDesignatedPeopleId','name':'momDesignatedPeopleName'}",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              },
              "name" : "指定人员名称",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "4070cecb-2d48-435c-b299-337b0098295d",
            "fieldName" : "momTaskCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "ff38c106-7555-4ee0-9f73-25ba46f1c53d",
            "fieldName" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPD.momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "displayName" : "盘点用库区管理",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momReservoirAreaName",
                "displayType" : "List",
                "mapFields" : "{'id':'momReservoirArea.momReservoirArea','momReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
                "helpId" : "2ea67feb-f4c2-4e8b-9617-38173b8487c1"
              },
              "name" : "库区名称",
              "require" : false,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "96f47079-99fa-4282-925b-cc6182c03aea",
            "code" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking",
            "name" : "库区名称帮助前事件",
            "params" : [ {
              "name" : "momWareHouseId",
              "shownName" : "momWareHouseId",
              "value" : "{DATA~/#{basic-form-component}/momWareHouseId/momWareHouseId}"
            } ],
            "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking",
            "cmpId" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "736249a9-594b-4a9d-b32a-9954eb275f71",
            "code" : "basicformviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking1",
            "name" : "库区名称帮助前事件1",
            "params" : [ {
              "name" : "momWareHouseId",
              "shownName" : "momWareHouseId",
              "value" : "{DATA~/#{basic-form-component}/momWareHouseId/momWareHouseId}"
            } ],
            "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking",
            "cmpId" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "basic-form-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "dgmomglsympdmx-ukrc-component-viewmodel",
          "code" : "dgmomglsympdmx-ukrc-component-viewmodel",
          "name" : "盘点任务明细",
          "bindTo" : "/dgmomglsympdmxs",
          "parent" : "root-viewmodel",
          "fields" : [ {
            "type" : "Form",
            "id" : "f1b85f18-d387-493e-9e9f-9118e862e498",
            "fieldName" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPDMX.momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                  "displayName" : "库存明细盘点用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momMaterialId.momMaterialId_MomMaterialName",
                "displayType" : "List",
                "mapFields" : "{'id':'momInventoryDetailsId.momInventoryDetailsId','momMaterialId.momMaterialId_MomMaterialName':'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName'}",
                "helpId" : "c8a1bd97-7d3d-4c1b-80e7-0108697af30b"
              },
              "name" : "物料名称",
              "require" : false,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          } ],
          "commands" : [ {
            "id" : "40bed5b2-f104-4282-8133-dfb71760a642",
            "code" : "momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking",
            "name" : "物料名称帮助前事件",
            "params" : [ {
              "name" : "momWareHouseId",
              "shownName" : "momWareHouseId",
              "value" : "{DATA~/#{basic-form-component}/momWareHouseId/momWareHouseId}"
            }, {
              "name" : "MomDesignatedPeopleId",
              "shownName" : "MomDesignatedPeopleId",
              "value" : "{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}"
            } ],
            "handlerName" : "momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking",
            "cmpId" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglsympdmx-ukrc-component"
          } ],
          "states" : [ ],
          "enableValidation" : true,
          "pagination" : {
            "enable" : false
          }
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "viewModel" : "root-viewmodel",
          "componentType" : "Frame",
          "onInit" : "rootviewmodelmyload1",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'盘点任务维护'}}</h4>"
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
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "确定",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : {
                      "path" : "addshow",
                      "field" : "72e8f28e-1622-4042-8d47-5a55f16d3dc3",
                      "fullPath" : "addshow",
                      "type" : "Variable"
                    },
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
                  "id" : "dgmomglsympdmx-ukrc-component-ref",
                  "type" : "ComponentRef",
                  "component" : "dgmomglsympdmx-ukrc-component",
                  "visible" : true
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
            "visible" : true,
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
                "class" : "f-form-layout farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "仓库名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWareHouseId_MomWareHouseId_MomWarehouseName",
                  "field" : "6d6ac8a1-4d2d-4421-b8e7-c208552e9e70",
                  "fullPath" : "MomWareHouseId.MomWareHouseId_MomWarehouseName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPD.momWareHouseId_MomWareHouseId_MomWarehouseName",
                  "displayName" : "仓库帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momWarehouseName",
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
                "mapFields" : "{'id':'momWareHouseId.momWareHouseId','momWarehouseName':'momWareHouseId.momWareHouseId_MomWarehouseName'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 100,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : null,
                "lookupPicked" : null,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "enableExtendLoadMethod" : true,
                "editable" : true,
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
                "path" : "momWareHouseId.momWareHouseId_MomWarehouseName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33"
              }, {
                "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "库区名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "field" : "ff38c106-7555-4ee0-9f73-25ba46f1c53d",
                  "fullPath" : "MomReservoirArea.MomReservoirArea_MomReservoirAreaName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPD.momReservoirArea_MomReservoirArea_MomReservoirAreaName",
                  "displayName" : "盘点用库区管理",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momReservoirAreaName",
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
                "mapFields" : "{'id':'momReservoirArea.momReservoirArea','momReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 99,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : "basicformviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking1",
                "lookupPicked" : null,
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
                "path" : "momReservoirArea.momReservoirArea_MomReservoirAreaName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "helpId" : "2ea67feb-f4c2-4e8b-9617-38173b8487c1"
              }, {
                "id" : "momDesignatedPeopleName_3b056837_q7hr",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "指定人员名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDesignatedPeopleName",
                  "field" : "3b056837-0cec-4357-ab60-0260c6474f4c",
                  "fullPath" : "MomDesignatedPeopleName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPD.momDesignatedPeopleName",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "name",
                "valueField" : "id",
                "displayType" : "List",
                "multiSelect" : true,
                "pageList" : "10,20,30,50",
                "pageSize" : 20,
                "pageIndex" : null,
                "pagination" : null,
                "dialogTitle" : "",
                "showMaxButton" : null,
                "showCloseButton" : null,
                "resizable" : null,
                "buttonAlign" : null,
                "mapFields" : "{'id':'momDesignatedPeopleId','name':'momDesignatedPeopleName'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 4000,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : null,
                "lookupPicked" : null,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "enableExtendLoadMethod" : true,
                "editable" : true,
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
                "path" : "momDesignatedPeopleName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              }, {
                "id" : "momTaskCode_4070cecb_0cmd",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "任务编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTaskCode",
                  "field" : "4070cecb-2d48-435c-b299-337b0098295d",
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
                "visible" : false,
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
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : ""
              } ],
              "controlsInline" : true,
              "formAutoIntl" : true,
              "visible" : true,
              "labelAutoOverflow" : false,
              "unifiedLayout" : {
                "uniqueColClassInSM" : 12,
                "uniqueColClassInMD" : 6,
                "uniqueColClassInLG" : 6,
                "uniqueColClassInEL" : 6
              }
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
          "id" : "dgmomglsympdmx-ukrc-component",
          "type" : "Component",
          "viewModel" : "dgmomglsympdmx-ukrc-component-viewmodel",
          "componentType" : "form-col-4",
          "appearance" : {
            "class" : "f-struct-wrapper"
          },
          "visible" : true,
          "onInit" : null,
          "afterViewInit" : null,
          "contents" : [ {
            "id" : "dgmomglsympdmx-ukrc-form-section",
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
              "id" : "dgmomglsympdmx-ukrc-form-layout",
              "type" : "Form",
              "appearance" : {
                "class" : "f-form-layout farris-form farris-form-controls-inline"
              },
              "visible" : true,
              "controlsInline" : true,
              "formAutoIntl" : true,
              "contents" : [ {
                "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "物料名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                  "field" : "f1b85f18-d387-493e-9e9f-9118e862e498",
                  "fullPath" : "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLSYMPDMX.momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName",
                  "displayName" : "库存明细盘点用",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momMaterialId.momMaterialId_MomMaterialName",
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
                "mapFields" : "{'id':'momInventoryDetailsId.momInventoryDetailsId','momMaterialId.momMaterialId_MomMaterialName':'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 99,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : "momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking",
                "lookupPicked" : null,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "enableExtendLoadMethod" : true,
                "editable" : true,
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
                "path" : "momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "helpId" : "c8a1bd97-7d3d-4c1b-80e7-0108697af30b",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null
              } ],
              "labelAutoOverflow" : false
            } ],
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            }
          } ]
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
            "host" : "b7860694-d89e-4b2e-8083-208bc2ffb4b7",
            "handler" : "Close"
          }, {
            "host" : "82c7ce02-4f55-4a9d-b74c-f7a9af7fa91d",
            "handler" : "SaveAndClose"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
          "name" : "DGMOMGLSYMPDWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "1bf79484-e502-4cf8-b2d3-b19df0b3a3f1",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "40bed5b2-f104-4282-8133-dfb71760a642",
            "handler" : "momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking"
          }, {
            "host" : "96f47079-99fa-4282-925b-cc6182c03aea",
            "handler" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking"
          }, {
            "host" : "a5bc0299-68c5-4fe6-8d81-66c0e3bbf5d0",
            "handler" : "myload"
          }, {
            "host" : "736249a9-594b-4a9d-b32a-9954eb275f71",
            "handler" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking"
          } ],
          "code" : "DGMOMGLSYMPDWH_frm_Controller",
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
            "name" : "点击保存",
            "event" : "click",
            "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-save",
            "params" : [ ],
            "type" : "controlEvent"
          }, {
            "code" : "editsaveclick",
            "name" : "编辑点击保存",
            "event" : "click",
            "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-e33n",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "f295e66e-eb5f-4a7a-8f36-1ecbf888dc5d",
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
                "id" : "1bf79484-e502-4cf8-b2d3-b19df0b3a3f1",
                "label" : "toolBarItemClick",
                "name" : "确定点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "id",
                  "value" : "{DATA~/#{root-component}/id}"
                }, {
                  "name" : "wuliao",
                  "shownName" : "wuliao",
                  "value" : "{DATA~/#{dgmomglsympdmx-ukrc-component}/dgmomglsympdmxs/momInventoryDetailsId/momInventoryDetailsId}"
                }, {
                  "name" : "cangku",
                  "shownName" : "cangku",
                  "value" : "{DATA~/#{basic-form-component}/momWareHouseId/momWareHouseId_MomWarehouseName}"
                }, {
                  "name" : "kuqu",
                  "shownName" : "kuqu",
                  "value" : "{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea_MomReservoirAreaName}"
                }, {
                  "name" : "inventoryMxId",
                  "shownName" : "inventoryMxId",
                  "value" : "{DATA~/#{dgmomglsympdmx-ukrc-component}/dgmomglsympdmxs/momInventoryDetailsId/momInventoryDetailsId}"
                } ],
                "cmpId" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
                "label" : "DGMOMGLSYMPDWH_frm_Controller",
                "name" : "盘点任务维护_frm_Controller"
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
                "id" : "a5bc0299-68c5-4fe6-8d81-66c0e3bbf5d0",
                "label" : "rootviewmodelmyload1",
                "name" : "自定义初始化1",
                "handlerName" : "myload",
                "params" : [ ],
                "cmpId" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
                "label" : "DGMOMGLSYMPDWH_frm_Controller",
                "name" : "盘点任务维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicking",
                "name" : "帮助前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "736249a9-594b-4a9d-b32a-9954eb275f71",
                "label" : "basicformviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking1",
                "name" : "库区名称帮助前事件1",
                "handlerName" : "momReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking",
                "params" : [ {
                  "name" : "momWareHouseId",
                  "shownName" : "momWareHouseId",
                  "value" : "{DATA~/#{basic-form-component}/momWareHouseId/momWareHouseId}"
                } ],
                "cmpId" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
                "label" : "DGMOMGLSYMPDWH_frm_Controller",
                "name" : "盘点任务维护_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6",
            "viewModelId" : "dgmomglsympdmx-ukrc-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "lookupPicking",
                "name" : "帮助前事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsympdmx-ukrc-component",
                "viewModelId" : "dgmomglsympdmx-ukrc-component-viewmodel"
              },
              "command" : {
                "id" : "40bed5b2-f104-4282-8133-dfb71760a642",
                "label" : "momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking",
                "name" : "物料名称帮助前事件",
                "handlerName" : "momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking",
                "params" : [ {
                  "name" : "momWareHouseId",
                  "shownName" : "momWareHouseId",
                  "value" : "{DATA~/#{basic-form-component}/momWareHouseId/momWareHouseId}"
                }, {
                  "name" : "MomDesignatedPeopleId",
                  "shownName" : "MomDesignatedPeopleId",
                  "value" : "{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}"
                } ],
                "cmpId" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "b5ebf02c-8ae2-4c09-882f-13deb4b55a62",
                "label" : "DGMOMGLSYMPDWH_frm_Controller",
                "name" : "盘点任务维护_frm_Controller"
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
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYPD/bo-dgmomglhqypd-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}