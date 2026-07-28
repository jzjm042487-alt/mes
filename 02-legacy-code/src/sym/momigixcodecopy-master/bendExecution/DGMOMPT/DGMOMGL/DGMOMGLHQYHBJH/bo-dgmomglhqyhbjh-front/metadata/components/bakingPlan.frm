{
  "Header" : {
    "Code" : "bakingPlan",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front",
    "CertId" : null,
    "Name" : "烘焙计划",
    "FileName" : "bakingPlan.frm",
    "BizobjectID" : "729a2816-3d1f-6da3-8177-869f7b92cb05",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "7474bb20-739a-4c1f-bb55-30b0520d88d4",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "7e9335b3-b933-4fd6-b04f-4940c54a929b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front",
      "Code" : "bakingPlan.frm",
      "Name" : "bakingPlan.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "729a2816-3d1f-6da3-8177-869f7b92cb05"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "7474bb20-739a-4c1f-bb55-30b0520d88d4",
    "Contents" : {
      "module" : {
        "id" : "bakingPlan",
        "code" : "bakingPlan",
        "name" : "烘焙计划",
        "caption" : "烘焙计划",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-08-29T06:17:11.901Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "double-list-template",
        "templateId" : "double-list-template",
        "schemas" : [ {
          "eapiId" : "bd7d2fb6-369f-4a52-8d34-5ca74c87bad3",
          "eapiCode" : "bakingPlan_frm",
          "eapiName" : "烘焙计划_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHBJH/bo-dgmomglhqyhbjh-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front",
          "code" : "bakingPlan_frm",
          "entities" : [ {
            "code" : "DGMOMGLHQYHBJH",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : true,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "originalId" : "eb4fd9f1-8988-4687-b205-f3a06254caa0",
                "code" : "ID",
                "path" : "ID",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "eb4fd9f1-8988-4687-b205-f3a06254caa0",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "originalId" : "e2e30211-14f2-4f51-9480-3124ccf08fff",
                "code" : "Version",
                "path" : "Version",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "e2e30211-14f2-4f51-9480-3124ccf08fff",
                "label" : "version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "multiLanguage" : false,
                "originalId" : "52ea2250-d4d2-4d77-a2ea-d00384b329f1",
                "code" : "MomCode",
                "path" : "MomCode",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "id" : "52ea2250-d4d2-4d77-a2ea-d00384b329f1",
                "label" : "momCode",
                "bindingField" : "momCode",
                "bindingPath" : "momCode",
                "name" : "单据编号"
              }, {
                "$type" : "ComplexField",
                "originalId" : "2b460eda-90f1-4a8c-a07d-db5dfc0dd424",
                "code" : "MomEmployeeID",
                "path" : "MomEmployeeID",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "0c4fd3ee-97c1-4baf-8c87-6a5449e94785",
                    "code" : "MomEmployeeID",
                    "path" : "MomEmployeeID.MomEmployeeID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "0c4fd3ee-97c1-4baf-8c87-6a5449e94785",
                    "label" : "momEmployeeID",
                    "bindingField" : "momEmployeeID",
                    "bindingPath" : "momEmployeeID.momEmployeeID",
                    "name" : "提报人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "dab117bd-49ed-43d4-8667-8d459dec4de8",
                    "code" : "ID",
                    "path" : "MomEmployeeID.MomEmployeeID_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "dab117bd-49ed-43d4-8667-8d459dec4de8",
                    "label" : "momEmployeeID_ID",
                    "bindingField" : "momEmployeeID_MomEmployeeID_ID",
                    "bindingPath" : "momEmployeeID.momEmployeeID_ID",
                    "name" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "c60ba68e-9ba4-4495-8d3f-29f31c3a8a41",
                    "code" : "Name",
                    "path" : "MomEmployeeID.MomEmployeeID_Name",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "c60ba68e-9ba4-4495-8d3f-29f31c3a8a41",
                    "label" : "momEmployeeID_Name",
                    "bindingField" : "momEmployeeID_MomEmployeeID_Name",
                    "bindingPath" : "momEmployeeID.momEmployeeID_Name",
                    "name" : "名称"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "58691854-0ee9-40ed-848e-0840183338fe",
                    "code" : "Code",
                    "path" : "MomEmployeeID.MomEmployeeID_Code",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "58691854-0ee9-40ed-848e-0840183338fe",
                    "label" : "momEmployeeID_Code",
                    "bindingField" : "momEmployeeID_MomEmployeeID_Code",
                    "bindingPath" : "momEmployeeID.momEmployeeID_Code",
                    "name" : "编号"
                  } ],
                  "primary" : "momEmployeeID",
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUser0c4f"
                },
                "id" : "2b460eda-90f1-4a8c-a07d-db5dfc0dd424",
                "label" : "momEmployeeID",
                "bindingField" : "momEmployeeID",
                "bindingPath" : "momEmployeeID",
                "name" : "提报人"
              }, {
                "$type" : "ComplexField",
                "originalId" : "0102b045-86a4-493d-9116-c120502dab22",
                "code" : "MomTeamGroup",
                "path" : "MomTeamGroup",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "927e4807-0568-46f6-a836-94925497bd99",
                    "code" : "MomTeamGroup",
                    "path" : "MomTeamGroup.MomTeamGroup",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "927e4807-0568-46f6-a836-94925497bd99",
                    "label" : "momTeamGroup",
                    "bindingField" : "momTeamGroup",
                    "bindingPath" : "momTeamGroup.momTeamGroup",
                    "name" : "提报班组"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "57d481ae-afa6-4fef-8216-054c54a7ea5b",
                    "code" : "ID",
                    "path" : "MomTeamGroup.MomTeamGroup_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "57d481ae-afa6-4fef-8216-054c54a7ea5b",
                    "label" : "momTeamGroup_ID",
                    "bindingField" : "momTeamGroup_MomTeamGroup_ID",
                    "bindingPath" : "momTeamGroup.momTeamGroup_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "4a801bdb-cacd-4409-82ef-7741c621b6b1",
                    "code" : "MomTeamName",
                    "path" : "MomTeamGroup.MomTeamGroup_MomTeamName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "4a801bdb-cacd-4409-82ef-7741c621b6b1",
                    "label" : "momTeamGroup_MomTeamName",
                    "bindingField" : "momTeamGroup_MomTeamGroup_MomTeamName",
                    "bindingPath" : "momTeamGroup.momTeamGroup_MomTeamName",
                    "name" : "班组名称"
                  } ],
                  "primary" : "momTeamGroup",
                  "entities" : [ ],
                  "displayName" : "班组管理",
                  "name" : "DGMOMGLHQYBZGL927e"
                },
                "id" : "0102b045-86a4-493d-9116-c120502dab22",
                "label" : "momTeamGroup",
                "bindingField" : "momTeamGroup",
                "bindingPath" : "momTeamGroup",
                "name" : "提报班组"
              }, {
                "$type" : "ComplexField",
                "originalId" : "38917a86-4c59-41ba-968a-e2f481368490",
                "code" : "MomWareHouse",
                "path" : "MomWareHouse",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "b8c180d1-96f0-4208-b751-0f392447a068",
                    "code" : "MomWareHouse",
                    "path" : "MomWareHouse.MomWareHouse",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "b8c180d1-96f0-4208-b751-0f392447a068",
                    "label" : "momWareHouse",
                    "bindingField" : "momWareHouse",
                    "bindingPath" : "momWareHouse.momWareHouse",
                    "name" : "所属仓库"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "608f2230-85e3-4424-a848-22ddfe89520d",
                    "code" : "ID",
                    "path" : "MomWareHouse.MomWareHouse_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "608f2230-85e3-4424-a848-22ddfe89520d",
                    "label" : "momWareHouse_ID",
                    "bindingField" : "momWareHouse_MomWareHouse_ID",
                    "bindingPath" : "momWareHouse.momWareHouse_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "950f2cb9-d808-4d7d-a048-84d340266039",
                    "code" : "MomWarehouseName",
                    "path" : "MomWareHouse.MomWareHouse_MomWarehouseName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "id" : "950f2cb9-d808-4d7d-a048-84d340266039",
                    "label" : "momWareHouse_MomWarehouseName",
                    "bindingField" : "momWareHouse_MomWareHouse_MomWarehouseName",
                    "bindingPath" : "momWareHouse.momWareHouse_MomWarehouseName",
                    "name" : "仓库名称"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "a05d44c1-c791-4267-b040-9bd06e78a0ac",
                    "code" : "MomWarehouseCode",
                    "path" : "MomWareHouse.MomWareHouse_MomWarehouseCode",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "id" : "a05d44c1-c791-4267-b040-9bd06e78a0ac",
                    "label" : "momWareHouse_MomWarehouseCode",
                    "bindingField" : "momWareHouse_MomWareHouse_MomWarehouseCode",
                    "bindingPath" : "momWareHouse.momWareHouse_MomWarehouseCode",
                    "name" : "仓库编码"
                  } ],
                  "primary" : "momWareHouse",
                  "entities" : [ ],
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXXB8c1"
                },
                "id" : "38917a86-4c59-41ba-968a-e2f481368490",
                "label" : "momWareHouse",
                "bindingField" : "momWareHouse",
                "bindingPath" : "momWareHouse",
                "name" : "所属仓库"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "multiLanguage" : false,
                "originalId" : "45626960-dd19-4abf-a208-1906ba12dcd5",
                "code" : "MomTime",
                "path" : "MomTime",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "id" : "45626960-dd19-4abf-a208-1906ba12dcd5",
                "label" : "momTime",
                "bindingField" : "momTime",
                "bindingPath" : "momTime",
                "name" : "单据时间"
              }, {
                "$type" : "ComplexField",
                "originalId" : "079b3e8b-42fb-4664-bf9c-f26204a7ef40",
                "code" : "MomProductionManagement",
                "path" : "MomProductionManagement",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "51d625e1-128d-49f8-afdd-033e3d4b4cf0",
                    "code" : "MomProductionManagement",
                    "path" : "MomProductionManagement.MomProductionManagement",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "51d625e1-128d-49f8-afdd-033e3d4b4cf0",
                    "label" : "momProductionManagement",
                    "bindingField" : "momProductionManagement",
                    "bindingPath" : "momProductionManagement.momProductionManagement",
                    "name" : "生产管理"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "e7a10f11-9320-4f83-b00d-a2c95dd0db3d",
                    "code" : "ID",
                    "path" : "MomProductionManagement.Mom_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "e7a10f11-9320-4f83-b00d-a2c95dd0db3d",
                    "label" : "mom_ID",
                    "bindingField" : "momProductionManagement_Mom_ID",
                    "bindingPath" : "momProductionManagement.mom_ID",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "03dd3395-bde4-4477-88e9-6778ea6cc672",
                    "code" : "momJobNumber",
                    "path" : "MomProductionManagement.Mom_momJobNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "03dd3395-bde4-4477-88e9-6778ea6cc672",
                    "label" : "mom_momJobNumber",
                    "bindingField" : "momProductionManagement_Mom_momJobNumber",
                    "bindingPath" : "momProductionManagement.mom_momJobNumber",
                    "name" : "工号"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "c37a696d-b474-4950-a30a-80fb7c2e6200",
                    "code" : "momPartsDrawingNumber",
                    "path" : "MomProductionManagement.Mom_momPartsDrawingNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "c37a696d-b474-4950-a30a-80fb7c2e6200",
                    "label" : "mom_momPartsDrawingNumber",
                    "bindingField" : "momProductionManagement_Mom_momPartsDrawingNumber",
                    "bindingPath" : "momProductionManagement.mom_momPartsDrawingNumber",
                    "name" : "部件图号"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "43942ba7-6954-4a82-8018-958b09fc470d",
                    "code" : "momPartsDrawingName",
                    "path" : "MomProductionManagement.Mom_momPartsDrawingName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "id" : "43942ba7-6954-4a82-8018-958b09fc470d",
                    "label" : "mom_momPartsDrawingName",
                    "bindingField" : "momProductionManagement_Mom_momPartsDrawingName",
                    "bindingPath" : "momProductionManagement.mom_momPartsDrawingName",
                    "name" : "部件名称"
                  } ],
                  "primary" : "momProductionManagement",
                  "entities" : [ ],
                  "displayName" : "生产管理",
                  "name" : "DGMOMGLCLFSCGL51d6"
                },
                "id" : "079b3e8b-42fb-4664-bf9c-f26204a7ef40",
                "label" : "momProductionManagement",
                "bindingField" : "momProductionManagement",
                "bindingPath" : "momProductionManagement",
                "name" : "生产管理"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "multiLanguage" : false,
                "originalId" : "16a4c189-c1cb-4cb3-904c-a091467520e2",
                "code" : "MomNotes",
                "path" : "MomNotes",
                "type" : {
                  "$type" : "TextType",
                  "displayName" : "文本",
                  "length" : 0,
                  "name" : "Text"
                },
                "id" : "16a4c189-c1cb-4cb3-904c-a091467520e2",
                "label" : "momNotes",
                "bindingField" : "momNotes",
                "bindingPath" : "momNotes",
                "name" : "单据备注"
              }, {
                "$type" : "ComplexField",
                "originalId" : "04c68964-f2de-42a6-b1e9-4ec0b3488c65",
                "code" : "MomCreateEdit",
                "path" : "MomCreateEdit",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "path" : "MomCreateEdit.CreatedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "04c68964-cbd0-415b-b9b5-2dd85c02e3d8",
                    "label" : "createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "path" : "MomCreateEdit.CreatedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "04c68964-1961-459e-8e08-c613ea144d1c",
                    "label" : "createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "path" : "MomCreateEdit.LastChangedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "id" : "04c68964-db7d-4441-a911-2d11ca7e8a44",
                    "label" : "lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "multiLanguage" : false,
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "path" : "MomCreateEdit.LastChangedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "id" : "04c68964-495b-4f29-a8fa-30644dd72fe6",
                    "label" : "lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfo04c6",
                  "displayName" : "更新信息"
                },
                "id" : "04c68964-f2de-42a6-b1e9-4ec0b3488c65",
                "label" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "multiLanguage" : false,
                "originalId" : "60533c04-2e62-4aae-a589-54e7c692d547",
                "code" : "MomDataState",
                "path" : "MomDataState",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "id" : "60533c04-2e62-4aae-a589-54e7c692d547",
                "label" : "momDataState",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "SimpleField",
                "readonly" : false,
                "require" : false,
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "multiLanguage" : false,
                "originalId" : "ade7c273-4da9-4491-b131-4f50581a7c30",
                "code" : "MomBakingStatus",
                "path" : "MomBakingStatus",
                "type" : {
                  "$type" : "EnumType",
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  },
                  "enumValues" : [ {
                    "name" : "未烘焙",
                    "value" : "0"
                  }, {
                    "name" : "已烘焙",
                    "value" : "1"
                  }, {
                    "name" : "烘焙中",
                    "value" : "2"
                  }, {
                    "name" : "已撤销",
                    "value" : "3"
                  } ],
                  "displayName" : "枚举",
                  "name" : "Enum"
                },
                "id" : "ade7c273-4da9-4491-b131-4f50581a7c30",
                "label" : "momBakingStatus",
                "bindingField" : "momBakingStatus",
                "bindingPath" : "momBakingStatus",
                "name" : "烘焙状态"
              }, {
                "$type" : "ComplexField",
                "name" : "班次",
                "id" : "d08369f0-dd8d-47a4-ab20-fdfeeb4351d9",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "班次",
                    "id" : "e8964b76-2b1e-4189-a6bd-06d5dd3a1530",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId",
                    "label" : "momClassesId",
                    "originalId" : "e8964b76-2b1e-4189-a6bd-06d5dd3a1530",
                    "bindingPath" : "momClassesId.momClassesId",
                    "bindingField" : "momClassesId",
                    "code" : "MomClassesId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "cfd6d8e6-e5ac-42b4-bac2-bbb084f20bf5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId_ID",
                    "label" : "momClassesId_ID",
                    "originalId" : "cfd6d8e6-e5ac-42b4-bac2-bbb084f20bf5",
                    "bindingPath" : "momClassesId.momClassesId_ID",
                    "bindingField" : "momClassesId_MomClassesId_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "班次名称",
                    "id" : "21eafb31-4c58-4c77-a49e-86e4e7170670",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId_MomClassesName",
                    "label" : "momClassesId_MomClassesName",
                    "originalId" : "21eafb31-4c58-4c77-a49e-86e4e7170670",
                    "bindingPath" : "momClassesId.momClassesId_MomClassesName",
                    "bindingField" : "momClassesId_MomClassesId_MomClassesName",
                    "code" : "MomClassesName"
                  } ],
                  "primary" : "momClassesId",
                  "entities" : [ ],
                  "name" : "DgYjyClassesManageE896",
                  "displayName" : "班次管理"
                },
                "path" : "MomClassesId",
                "label" : "momClassesId",
                "originalId" : "d08369f0-dd8d-47a4-ab20-fdfeeb4351d9",
                "bindingPath" : "momClassesId",
                "bindingField" : "momClassesId",
                "code" : "MomClassesId"
              }, {
                "$type" : "ComplexField",
                "name" : "模板id",
                "id" : "9ce20987-51c9-4d90-9e87-af8484563046",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "模板id",
                    "id" : "31444d65-a6b2-4cfc-a69b-b47b2c535140",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTemplateId.MomTemplateId",
                    "label" : "momTemplateId",
                    "originalId" : "31444d65-a6b2-4cfc-a69b-b47b2c535140",
                    "bindingPath" : "momTemplateId.momTemplateId",
                    "bindingField" : "momTemplateId",
                    "code" : "MomTemplateId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "2959b651-02dc-451b-b94d-39faae5f40be",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTemplateId.MomTemplateId_ID",
                    "label" : "momTemplateId_ID",
                    "originalId" : "2959b651-02dc-451b-b94d-39faae5f40be",
                    "bindingPath" : "momTemplateId.momTemplateId_ID",
                    "bindingField" : "momTemplateId_MomTemplateId_ID",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "模板名称",
                    "id" : "9573f876-609f-4959-b281-fd5ce099c262",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTemplateId.MomTemplateId_MomTemplateName",
                    "label" : "momTemplateId_MomTemplateName",
                    "originalId" : "9573f876-609f-4959-b281-fd5ce099c262",
                    "bindingPath" : "momTemplateId.momTemplateId_MomTemplateName",
                    "bindingField" : "momTemplateId_MomTemplateId_MomTemplateName",
                    "code" : "MomTemplateName"
                  } ],
                  "primary" : "momTemplateId",
                  "entities" : [ ],
                  "name" : "DGMOMGLHQYHBJHMB3144",
                  "displayName" : "烘焙计划模板"
                },
                "path" : "MomTemplateId",
                "label" : "momTemplateId",
                "originalId" : "9ce20987-51c9-4d90-9e87-af8484563046",
                "bindingPath" : "momTemplateId",
                "bindingField" : "momTemplateId",
                "code" : "MomTemplateId"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "a0b76141-4d97-46fb-bb3b-4d57e050b979",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillStateA0b7",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "readonly" : false,
                    "name" : "状态",
                    "id" : "a0b76141-0101-468f-ae3f-40c76c0f06b0",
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
                        "name" : "制单",
                        "value" : "Billing"
                      }, {
                        "name" : "提交审批",
                        "value" : "SubmitApproval"
                      }, {
                        "name" : "审批通过",
                        "value" : "Approved"
                      }, {
                        "name" : "审批不通过",
                        "value" : "ApprovalNotPassed"
                      } ]
                    },
                    "path" : "BillStatus.BillState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
                    "code" : "BillState",
                    "label" : "billState",
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus",
                "originalId" : "a0b76141-4d97-46fb-bb3b-4d57e050b979",
                "code" : "BillStatus",
                "label" : "billStatus",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "33a13497-1283-4e78-9178-2ca734cf9fb5",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstance33a1",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "name" : "流程实例",
                    "id" : "33a13497-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ProcessInstance.ProcessInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
                    "code" : "ProcessInstance",
                    "label" : "processInstance",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance",
                "originalId" : "33a13497-1283-4e78-9178-2ca734cf9fb5",
                "code" : "ProcessInstance",
                "label" : "processInstance",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance"
              } ],
              "primary" : "id",
              "entities" : [ {
                "code" : "DGMOMGLHQYHBJHMX",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : true,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "c85a6b6a-a3d5-437d-907b-5c64e68cef05",
                    "code" : "ID",
                    "path" : "ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "c85a6b6a-a3d5-437d-907b-5c64e68cef05",
                    "label" : "id",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : true,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "0d59edec-df78-4218-a7d5-228da9249f85",
                    "code" : "ParentID",
                    "path" : "ParentID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "id" : "0d59edec-df78-4218-a7d5-228da9249f85",
                    "label" : "parentID",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "name" : "上级对象主键"
                  }, {
                    "$type" : "ComplexField",
                    "originalId" : "20272e09-42e7-42c6-be37-ec9c51cc5cba",
                    "code" : "MomInventory",
                    "path" : "MomInventory",
                    "type" : {
                      "$type" : "EntityType",
                      "primary" : "momInventory",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "readonly" : false,
                        "id" : "7cb957e1-fd04-4c8e-9b77-f8a074bf2b26",
                        "path" : "MomInventory.MomInventory",
                        "bindingField" : "momInventory",
                        "bindingPath" : "momInventory.momInventory",
                        "label" : "momInventory",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "originalId" : "7cb957e1-fd04-4c8e-9b77-f8a074bf2b26",
                        "code" : "MomInventory",
                        "name" : "出入库信息"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "readonly" : false,
                        "id" : "c4149dcb-7547-4266-bb54-f8f2b0040299",
                        "path" : "MomInventory.MomInventory_ID",
                        "bindingField" : "momInventory_MomInventory_ID",
                        "bindingPath" : "momInventory.momInventory_ID",
                        "label" : "momInventory_ID",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "originalId" : "c4149dcb-7547-4266-bb54-f8f2b0040299",
                        "code" : "ID",
                        "name" : "主键"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "readonly" : false,
                        "id" : "27eb98b8-7bcb-416a-8008-9841f29ac262",
                        "path" : "MomInventory.MomInventory_MomAvailableStock",
                        "bindingField" : "momInventory_MomInventory_MomAvailableStock",
                        "bindingPath" : "momInventory.momInventory_MomAvailableStock",
                        "label" : "momInventory_MomAvailableStock",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 0,
                          "length" : 0,
                          "name" : "Number"
                        },
                        "originalId" : "27eb98b8-7bcb-416a-8008-9841f29ac262",
                        "code" : "MomAvailableStock",
                        "name" : "可用库存"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "readonly" : false,
                        "id" : "31ce7702-a954-4c53-9c71-a41c43ce4514",
                        "path" : "MomInventory.MomInventory_MomOutBoundQuantity",
                        "bindingField" : "momInventory_MomInventory_MomOutBoundQuantity",
                        "bindingPath" : "momInventory.momInventory_MomOutBoundQuantity",
                        "label" : "momInventory_MomOutBoundQuantity",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "precision" : 0,
                          "length" : 0,
                          "name" : "Number"
                        },
                        "originalId" : "31ce7702-a954-4c53-9c71-a41c43ce4514",
                        "code" : "MomOutBoundQuantity",
                        "name" : "待出库数量"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "出入库明细id",
                        "id" : "27122c7a-5502-4fc6-9758-e74e272d80fe",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundId",
                        "label" : "momInventory_MomlnOrOutBoundId",
                        "code" : "MomlnOrOutBoundId",
                        "originalId" : "27122c7a-5502-4fc6-9758-e74e272d80fe",
                        "bindingPath" : "momInventory.momInventory_MomlnOrOutBoundId",
                        "bindingField" : "momInventory_MomInventory_MomlnOrOutBoundId"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "实物库存",
                        "id" : "a0338c22-d887-44bd-90a8-02a61b1779d1",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomPhysicallnventory",
                        "label" : "momInventory_MomPhysicallnventory",
                        "code" : "MomPhysicallnventory",
                        "originalId" : "a0338c22-d887-44bd-90a8-02a61b1779d1",
                        "bindingPath" : "momInventory.momInventory_MomPhysicallnventory",
                        "bindingField" : "momInventory_MomInventory_MomPhysicallnventory"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "可领用库存",
                        "id" : "1287b7c0-3c6a-485e-87be-4e2a0c7850d0",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomCollectibleQuantity",
                        "label" : "momInventory_MomCollectibleQuantity",
                        "code" : "MomCollectibleQuantity",
                        "originalId" : "1287b7c0-3c6a-485e-87be-4e2a0c7850d0",
                        "bindingPath" : "momInventory.momInventory_MomCollectibleQuantity",
                        "bindingField" : "momInventory_MomInventory_MomCollectibleQuantity"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "物料编码",
                        "id" : "374c1cc0-76d4-478a-a94d-d7738dabb739",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                        "label" : "momInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                        "code" : "MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "374c1cc0-76d4-478a-a94d-d7738dabb739",
                        "bindingPath" : "momInventory.momInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                        "bindingField" : "momInventory_MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "物料名称",
                        "id" : "7871cd16-fdf7-4f11-a733-ffafb22d3ccd",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                        "label" : "momInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                        "code" : "MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "7871cd16-fdf7-4f11-a733-ffafb22d3ccd",
                        "bindingPath" : "momInventory.momInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                        "bindingField" : "momInventory_MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "牌号",
                        "id" : "2e19f11d-018e-4821-bab9-604c66a97f76",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMark",
                        "label" : "momInventory_MomlnOrOutBoundld_MomMaterialId_MomMark",
                        "code" : "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "2e19f11d-018e-4821-bab9-604c66a97f76",
                        "bindingPath" : "momInventory.momInventory_MomlnOrOutBoundld_MomMaterialId_MomMark",
                        "bindingField" : "momInventory_MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMark"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "规格",
                        "id" : "eeead5fb-e886-4e72-89d1-5576cbebe493",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                        "label" : "momInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                        "code" : "MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "eeead5fb-e886-4e72-89d1-5576cbebe493",
                        "bindingPath" : "momInventory.momInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                        "bindingField" : "momInventory_MomInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "单位",
                        "id" : "6a697f58-c3ad-455a-9349-9963ee2dd6cc",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                        "label" : "momInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                        "code" : "MomUnit(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "6a697f58-c3ad-455a-9349-9963ee2dd6cc",
                        "bindingPath" : "momInventory.momInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                        "bindingField" : "momInventory_MomInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "物料信息id",
                        "id" : "608c835e-90b0-46af-ae46-7e4adb8a9300",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId",
                        "label" : "momInventory_MomMaterialId",
                        "code" : "MomMaterialId",
                        "originalId" : "608c835e-90b0-46af-ae46-7e4adb8a9300",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "物料编码",
                        "id" : "d184775b-19fb-44f8-8c28-c74b493928af",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomMaterialCode",
                        "label" : "momInventory_MomMaterialId_MomMaterialCode",
                        "code" : "MomMaterialCode(MomMaterialId)",
                        "originalId" : "d184775b-19fb-44f8-8c28-c74b493928af",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomMaterialCode",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomMaterialCode"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "物料名称",
                        "id" : "b26265fe-9aa3-48bf-9227-61750e7f8038",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomMaterialName",
                        "label" : "momInventory_MomMaterialId_MomMaterialName",
                        "code" : "MomMaterialName(MomMaterialId)",
                        "originalId" : "b26265fe-9aa3-48bf-9227-61750e7f8038",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomMaterialName",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomMaterialName"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "规格",
                        "id" : "58dc43c8-c43d-41a6-84b2-d095e136ea08",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomSpecifications",
                        "label" : "momInventory_MomMaterialId_MomSpecifications",
                        "code" : "MomSpecifications(MomMaterialId)",
                        "originalId" : "58dc43c8-c43d-41a6-84b2-d095e136ea08",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomSpecifications",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomSpecifications"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "牌号",
                        "id" : "08f54f7b-3379-4968-86a1-cbb23df8a95a",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomMark",
                        "label" : "momInventory_MomMaterialId_MomMark",
                        "code" : "MomMark(MomMaterialId)",
                        "originalId" : "08f54f7b-3379-4968-86a1-cbb23df8a95a",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomMark",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomMark"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "name" : "有效期",
                        "id" : "2773f323-3cc3-44e4-b6ef-66ce8a976d34",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomPeriodValidity",
                        "label" : "momInventory_MomMaterialId_MomPeriodValidity",
                        "code" : "MomPeriodValidity(MomMaterialId)",
                        "originalId" : "2773f323-3cc3-44e4-b6ef-66ce8a976d34",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomPeriodValidity",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomPeriodValidity"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "单位",
                        "id" : "8ab145e2-8ac6-41d4-9616-adb51fac1575",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomUnit",
                        "label" : "momInventory_MomMaterialId_MomUnit",
                        "code" : "MomUnit(MomMaterialId)",
                        "originalId" : "8ab145e2-8ac6-41d4-9616-adb51fac1575",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomUnit",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomUnit"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "数量",
                        "id" : "153b4e78-a7fa-4946-a9f2-00a8b57cbcfe",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomQuantity",
                        "label" : "momInventory_MomMaterialId_MomQuantity",
                        "code" : "MomQuantity(MomMaterialId)",
                        "originalId" : "153b4e78-a7fa-4946-a9f2-00a8b57cbcfe",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomQuantity",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomQuantity"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "name" : "超期时间",
                        "id" : "e2bf6dc5-3bb4-4242-9f84-c1a60af3e375",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomOverdueTime",
                        "label" : "momInventory_MomMaterialId_MomOverdueTime",
                        "code" : "MomOverdueTime(MomMaterialId)",
                        "originalId" : "e2bf6dc5-3bb4-4242-9f84-c1a60af3e375",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomOverdueTime",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomOverdueTime"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "工号",
                        "id" : "e49a01cd-704d-4a8c-a40c-d428a535d0bf",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomJobNumber",
                        "label" : "momInventory_MomMaterialId_MomJobNumber",
                        "code" : "MomJobNumber(MomMaterialId)",
                        "originalId" : "e49a01cd-704d-4a8c-a40c-d428a535d0bf",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomJobNumber",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomJobNumber"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "name" : "检验编码",
                        "id" : "ad3fdc9f-644a-428d-b281-8b4ef2201fa7",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomInspectionCode",
                        "label" : "momInventory_MomMaterialId_MomInspectionCode",
                        "code" : "MomInspectionCode(MomMaterialId)",
                        "originalId" : "ad3fdc9f-644a-428d-b281-8b4ef2201fa7",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomInspectionCode",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomInspectionCode"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "DateBox",
                          "format" : "'yyyy-MM-dd'"
                        },
                        "readonly" : false,
                        "name" : "发放时间",
                        "id" : "852ea9fb-1294-4fd0-9dba-918131abdad8",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomDistributionTime",
                        "label" : "momInventory_MomMaterialId_MomDistributionTime",
                        "code" : "MomDistributionTime(MomMaterialId)",
                        "originalId" : "852ea9fb-1294-4fd0-9dba-918131abdad8",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomDistributionTime",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomDistributionTime"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "库存上限",
                        "id" : "d65c2b2a-c554-452c-86d5-fc14ff9dea6e",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomInventoryUpperLimit",
                        "label" : "momInventory_MomMaterialId_MomInventoryUpperLimit",
                        "code" : "MomInventoryUpperLimit(MomMaterialId)",
                        "originalId" : "d65c2b2a-c554-452c-86d5-fc14ff9dea6e",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomInventoryUpperLimit",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomInventoryUpperLimit"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "库存下限",
                        "id" : "9778f567-dd8e-4e2d-8897-10a1bdeb7511",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomInventoryLowerLimit",
                        "label" : "momInventory_MomMaterialId_MomInventoryLowerLimit",
                        "code" : "MomInventoryLowerLimit(MomMaterialId)",
                        "originalId" : "9778f567-dd8e-4e2d-8897-10a1bdeb7511",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomInventoryLowerLimit",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomInventoryLowerLimit"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "标准烘焙时间",
                        "id" : "ca239e25-09e9-43b0-b7f0-2e2435f70931",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomStandardBakingTime",
                        "label" : "momInventory_MomMaterialId_MomStandardBakingTime",
                        "code" : "MomStandardBakingTime(MomMaterialId)",
                        "originalId" : "ca239e25-09e9-43b0-b7f0-2e2435f70931",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomStandardBakingTime",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomStandardBakingTime"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "烘焙时间上限",
                        "id" : "1465516c-9452-4a77-8215-c69ae3966d0a",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomBakingTimeUpperLimit",
                        "label" : "momInventory_MomMaterialId_MomBakingTimeUpperLimit",
                        "code" : "MomBakingTimeUpperLimit(MomMaterialId)",
                        "originalId" : "1465516c-9452-4a77-8215-c69ae3966d0a",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomBakingTimeUpperLimit",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomBakingTimeUpperLimit"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "烘焙时间下限",
                        "id" : "99fc5261-b9d5-49fd-b4c8-a10c6717cc04",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomBakingTimeLowerLimit",
                        "label" : "momInventory_MomMaterialId_MomBakingTimeLowerLimit",
                        "code" : "MomBakingTimeLowerLimit(MomMaterialId)",
                        "originalId" : "99fc5261-b9d5-49fd-b4c8-a10c6717cc04",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomBakingTimeLowerLimit",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomBakingTimeLowerLimit"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "标准烘焙温度",
                        "id" : "b8b30d08-1e12-408b-99a8-84bfa29f1155",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomStandardBakingTemp",
                        "label" : "momInventory_MomMaterialId_MomStandardBakingTemp",
                        "code" : "MomStandardBakingTemp(MomMaterialId)",
                        "originalId" : "b8b30d08-1e12-408b-99a8-84bfa29f1155",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomStandardBakingTemp",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomStandardBakingTemp"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "烘焙温度上限",
                        "id" : "92e5bb96-de51-442d-bbf0-b940557bdf4c",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomUpperLimitOfBakingTemp",
                        "label" : "momInventory_MomMaterialId_MomUpperLimitOfBakingTemp",
                        "code" : "MomUpperLimitOfBakingTemp(MomMaterialId)",
                        "originalId" : "92e5bb96-de51-442d-bbf0-b940557bdf4c",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomUpperLimitOfBakingTemp",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomUpperLimitOfBakingTemp"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "常规最大烘焙次数",
                        "id" : "8470d600-d34a-4a3f-9c01-5959bd74827e",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomRegularMaximumBakingTimes",
                        "label" : "momInventory_MomMaterialId_MomRegularMaximumBakingTimes",
                        "code" : "MomRegularMaximumBakingTimes(MomMaterialId)",
                        "originalId" : "8470d600-d34a-4a3f-9c01-5959bd74827e",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomRegularMaximumBakingTimes",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomRegularMaximumBakingTimes"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "烘焙温度下限",
                        "id" : "9e3ff94c-0462-454c-8a36-b1e8d4866c6f",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomLowerLimitOfBakingTemp",
                        "label" : "momInventory_MomMaterialId_MomLowerLimitOfBakingTemp",
                        "code" : "MomLowerLimitOfBakingTemp(MomMaterialId)",
                        "originalId" : "9e3ff94c-0462-454c-8a36-b1e8d4866c6f",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomLowerLimitOfBakingTemp",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomLowerLimitOfBakingTemp"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "readonly" : false,
                        "name" : "是否核电",
                        "id" : "0de67f93-fb02-40ee-a6b4-7eb281c6c80a",
                        "type" : {
                          "$type" : "EnumType",
                          "enumValues" : [ {
                            "name" : "否",
                            "value" : "0"
                          }, {
                            "name" : "是",
                            "value" : "1"
                          } ],
                          "name" : "Enum",
                          "displayName" : "枚举",
                          "valueType" : {
                            "$type" : "StringType",
                            "length" : 36,
                            "name" : "String",
                            "displayName" : "字符串"
                          }
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomIsNuclearPower",
                        "label" : "momInventory_MomMaterialId_MomIsNuclearPower",
                        "code" : "MomIsNuclearPower(MomMaterialId)",
                        "originalId" : "0de67f93-fb02-40ee-a6b4-7eb281c6c80a",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomIsNuclearPower",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomIsNuclearPower"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "核电最大烘焙次数",
                        "id" : "41f39432-6255-4913-95fc-cd73c2c1b65c",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                        "label" : "momInventory_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                        "code" : "MomNuclearPowerMaxBakingTimes(MomMaterialId)",
                        "originalId" : "41f39432-6255-4913-95fc-cd73c2c1b65c",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomNuclearPowerMaxBakingTimes",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomNuclearPowerMaxBakingTimes"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "name" : "出库时长限制",
                        "id" : "0b967ec0-228d-4a0f-933b-ed2e73052e67",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 0,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 0
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomOutboundTimeLimit",
                        "label" : "momInventory_MomMaterialId_MomOutboundTimeLimit",
                        "code" : "MomOutboundTimeLimit(MomMaterialId)",
                        "originalId" : "0b967ec0-228d-4a0f-933b-ed2e73052e67",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomOutboundTimeLimit",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomOutboundTimeLimit"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "readonly" : false,
                        "name" : "是否专用",
                        "id" : "492a6a7b-994d-4f6f-9d1a-a789b2d01a41",
                        "type" : {
                          "$type" : "EnumType",
                          "enumValues" : [ {
                            "name" : "否",
                            "value" : "0"
                          }, {
                            "name" : "是",
                            "value" : "1"
                          } ],
                          "name" : "Enum",
                          "displayName" : "枚举",
                          "valueType" : {
                            "$type" : "StringType",
                            "length" : 36,
                            "name" : "String",
                            "displayName" : "字符串"
                          }
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomIsSpecialUse",
                        "label" : "momInventory_MomMaterialId_MomIsSpecialUse",
                        "code" : "MomIsSpecialUse(MomMaterialId)",
                        "originalId" : "492a6a7b-994d-4f6f-9d1a-a789b2d01a41",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomIsSpecialUse",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomIsSpecialUse"
                      }, {
                        "$type" : "SimpleField",
                        "require" : false,
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "MultiTextBox"
                        },
                        "readonly" : false,
                        "name" : "备注",
                        "id" : "32cea32a-925d-4ff8-bfac-18e03b946afe",
                        "type" : {
                          "$type" : "TextType",
                          "length" : 0,
                          "name" : "Text",
                          "displayName" : "文本"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomNotes",
                        "label" : "momInventory_MomMaterialId_MomNotes",
                        "code" : "MomNotes(MomMaterialId)",
                        "originalId" : "32cea32a-925d-4ff8-bfac-18e03b946afe",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomNotes",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomNotes"
                      } ],
                      "entities" : [ ],
                      "displayName" : "库存明细",
                      "name" : "DGMOMGLLJJCKGLKCMX7cb9"
                    },
                    "id" : "20272e09-42e7-42c6-be37-ec9c51cc5cba",
                    "label" : "momInventory",
                    "bindingField" : "momInventory",
                    "bindingPath" : "momInventory",
                    "name" : "出入库信息"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "abcfe1de-f560-4d2c-b5d4-e1f91e2e6830",
                    "code" : "MomNotes",
                    "path" : "MomNotes",
                    "type" : {
                      "$type" : "TextType",
                      "displayName" : "文本",
                      "length" : 0,
                      "name" : "Text"
                    },
                    "id" : "abcfe1de-f560-4d2c-b5d4-e1f91e2e6830",
                    "label" : "momNotes",
                    "bindingField" : "momNotes",
                    "bindingPath" : "momNotes",
                    "name" : "备注"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "multiLanguage" : false,
                    "originalId" : "c581aa5e-8bdc-4ece-949d-aeca908f6c75",
                    "code" : "MomDataState",
                    "path" : "MomDataState",
                    "type" : {
                      "$type" : "BooleanType",
                      "displayName" : "布尔",
                      "name" : "Boolean"
                    },
                    "id" : "c581aa5e-8bdc-4ece-949d-aeca908f6c75",
                    "label" : "momDataState",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "name" : "数据状态(0:有效，1:无效)"
                  }, {
                    "$type" : "SimpleField",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "multiLanguage" : false,
                    "readonly" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "label" : "momNumber",
                    "originalId" : "ea82bf2e-16d1-44fb-be77-401bfab9f0fb",
                    "path" : "MomNumber",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "id" : "ea82bf2e-16d1-44fb-be77-401bfab9f0fb",
                    "bindingField" : "momNumber",
                    "bindingPath" : "momNumber",
                    "code" : "MomNumber",
                    "name" : "数量"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "物料ID",
                    "id" : "fd0a0b33-7a88-48de-8fbe-2e82299aec5a",
                    "type" : {
                      "$type" : "EntityType",
                      "entities" : [ ],
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "物料ID",
                        "id" : "854a22a5-a97c-4a9f-b005-75b40ec3ab41",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID",
                        "code" : "MomMaterialID",
                        "originalId" : "854a22a5-a97c-4a9f-b005-75b40ec3ab41",
                        "label" : "momMaterialID",
                        "bindingField" : "momMaterialID",
                        "bindingPath" : "momMaterialID.momMaterialID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "主键",
                        "id" : "1e509a36-e835-4190-afc6-dee429d146af",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_ID",
                        "code" : "ID",
                        "originalId" : "1e509a36-e835-4190-afc6-dee429d146af",
                        "label" : "momMaterialID_ID",
                        "bindingField" : "momMaterialID_MomMaterialID_ID",
                        "bindingPath" : "momMaterialID.momMaterialID_ID"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "物料编码",
                        "id" : "bc790af8-ccb4-404b-a414-458fa21a1bd4",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_MomMaterialCode",
                        "code" : "MomMaterialCode",
                        "originalId" : "bc790af8-ccb4-404b-a414-458fa21a1bd4",
                        "label" : "momMaterialID_MomMaterialCode",
                        "bindingField" : "momMaterialID_MomMaterialID_MomMaterialCode",
                        "bindingPath" : "momMaterialID.momMaterialID_MomMaterialCode"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "物料名称",
                        "id" : "61e01e1b-196d-42d0-92d0-0c4cec59457f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_MomMaterialName",
                        "code" : "MomMaterialName",
                        "originalId" : "61e01e1b-196d-42d0-92d0-0c4cec59457f",
                        "label" : "momMaterialID_MomMaterialName",
                        "bindingField" : "momMaterialID_MomMaterialID_MomMaterialName",
                        "bindingPath" : "momMaterialID.momMaterialID_MomMaterialName"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "牌号",
                        "id" : "2e03a651-5c43-4d94-8208-7a3bb82cf1cc",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_MomMark",
                        "code" : "MomMark",
                        "originalId" : "2e03a651-5c43-4d94-8208-7a3bb82cf1cc",
                        "label" : "momMaterialID_MomMark",
                        "bindingField" : "momMaterialID_MomMaterialID_MomMark",
                        "bindingPath" : "momMaterialID.momMaterialID_MomMark"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "规格",
                        "id" : "f9e8c692-3274-4ee8-8cfc-937aed2888b5",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_MomSpecifications",
                        "code" : "MomSpecifications",
                        "originalId" : "f9e8c692-3274-4ee8-8cfc-937aed2888b5",
                        "label" : "momMaterialID_MomSpecifications",
                        "bindingField" : "momMaterialID_MomMaterialID_MomSpecifications",
                        "bindingPath" : "momMaterialID.momMaterialID_MomSpecifications"
                      }, {
                        "$type" : "SimpleField",
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "name" : "单位",
                        "id" : "3b750eea-de84-403a-b912-94d69dd86f89",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_MomUnit",
                        "code" : "MomUnit",
                        "originalId" : "3b750eea-de84-403a-b912-94d69dd86f89",
                        "label" : "momMaterialID_MomUnit",
                        "bindingField" : "momMaterialID_MomMaterialID_MomUnit",
                        "bindingPath" : "momMaterialID.momMaterialID_MomUnit"
                      } ],
                      "primary" : "momMaterialID",
                      "name" : "DGMOMGLLJJCKGLJCSJWH854a",
                      "displayName" : "基础数据维护"
                    },
                    "path" : "MomMaterialID",
                    "code" : "MomMaterialID",
                    "originalId" : "fd0a0b33-7a88-48de-8fbe-2e82299aec5a",
                    "label" : "momMaterialID",
                    "bindingField" : "momMaterialID",
                    "bindingPath" : "momMaterialID"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "生产管理id",
                    "id" : "85474955-f65c-4093-a74e-705ebbfb0d08",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "生产管理id",
                        "id" : "d2b0634d-3fa9-4891-a4f1-606bf0785379",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId",
                        "label" : "momProductionOrderId",
                        "originalId" : "d2b0634d-3fa9-4891-a4f1-606bf0785379",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId",
                        "bindingField" : "momProductionOrderId",
                        "code" : "MomProductionOrderId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "698a591f-b2b1-484d-a749-443e2ef3d86d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_ID",
                        "label" : "momProductionOrderId_ID",
                        "originalId" : "698a591f-b2b1-484d-a749-443e2ef3d86d",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_ID",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_ID",
                        "code" : "ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "工号",
                        "id" : "cef10866-d166-415f-8484-b89501ce3fcf",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_momJobNumber",
                        "label" : "momProductionOrderId_momJobNumber",
                        "originalId" : "cef10866-d166-415f-8484-b89501ce3fcf",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_momJobNumber",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
                        "code" : "momJobNumber"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "部件图号",
                        "id" : "22065a43-4aa0-477c-b337-6990c6401251",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber",
                        "label" : "momProductionOrderId_momPartsDrawingNumber",
                        "originalId" : "22065a43-4aa0-477c-b337-6990c6401251",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_momPartsDrawingNumber",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
                        "code" : "momPartsDrawingNumber"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "部件名称",
                        "id" : "df39089a-3669-43b1-9730-459789ea5a39",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingName",
                        "label" : "momProductionOrderId_momPartsDrawingName",
                        "originalId" : "df39089a-3669-43b1-9730-459789ea5a39",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_momPartsDrawingName",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingName",
                        "code" : "momPartsDrawingName"
                      } ],
                      "primary" : "momProductionOrderId",
                      "entities" : [ ],
                      "name" : "DGMOMGLCLFSCGLD2b0",
                      "displayName" : "生产管理"
                    },
                    "path" : "MomProductionOrderId",
                    "label" : "momProductionOrderId",
                    "originalId" : "85474955-f65c-4093-a74e-705ebbfb0d08",
                    "bindingPath" : "momProductionOrderId",
                    "bindingField" : "momProductionOrderId",
                    "code" : "MomProductionOrderId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "备用字段（烘焙计划明细回显用）",
                    "id" : "113c58e4-3e56-44bf-9ba4-6beea9d46446",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 200,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy",
                    "label" : "momBy",
                    "originalId" : "113c58e4-3e56-44bf-9ba4-6beea9d46446",
                    "bindingPath" : "momBy",
                    "bindingField" : "momBy",
                    "code" : "MomBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "multiLanguage" : false,
                    "readonly" : false,
                    "name" : "净需求量",
                    "id" : "0f6668c3-ba93-4166-abec-d58e59c7e29c",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomNetRequirement",
                    "originalId" : "0f6668c3-ba93-4166-abec-d58e59c7e29c",
                    "label" : "momNetRequirement",
                    "bindingField" : "momNetRequirement",
                    "bindingPath" : "momNetRequirement",
                    "code" : "MomNetRequirement"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "displayName" : "烘焙计划明细",
                  "name" : "DGMOMGLHQYHBJHMX"
                },
                "id" : "6a392f77-ad63-48a2-a8e7-c310ecc50bc9",
                "label" : "dgmomglhqyhbjhmxs",
                "name" : "烘焙计划明细"
              } ],
              "displayName" : "烘焙计划",
              "name" : "DGMOMGLHQYHBJH"
            },
            "id" : "3d5fb8d8-c055-4854-8042-305961391cfe",
            "label" : "dgmomglhqyhbjhs",
            "name" : "烘焙计划"
          } ],
          "id" : "8f459e6e-deb1-4983-8c3f-3bd8344fd855",
          "variables" : [ {
            "$type" : "SimpleField",
            "multiLanguage" : false,
            "defaultValue" : "",
            "editor" : {
              "$type" : "TextBox"
            },
            "readonly" : false,
            "require" : false,
            "name" : "原始数据id",
            "id" : "cc7b9e7b-db65-4623-8680-da08c6b4b888",
            "type" : {
              "$type" : "StringType",
              "length" : 36,
              "name" : "String",
              "displayName" : "字符串"
            },
            "path" : "id",
            "originalId" : "cc7b9e7b-db65-4623-8680-da08c6b4b888",
            "code" : "id",
            "label" : "id",
            "bindingField" : "id",
            "bindingPath" : "id"
          } ],
          "sourceType" : "vo",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/bakingPlan_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "name" : "烘焙计划_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "bakingPlanWH_state_machine",
          "name" : "烘焙计划新增_frm",
          "uri" : "fc8eb0c5-bf9d-4f44-aab9-72af8a55de33",
          "code" : "bakingPlanWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "烘焙计划",
          "fields" : [ ],
          "stateMachine" : "",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "5d47065a-16f4-4997-9f59-f99d60a045da",
            "code" : "toolBarItemClick",
            "name" : "复制点击事件",
            "params" : [ ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "a1238f26-64e1-4d6c-8ff2-d7cbd11c21d9",
            "code" : "rootviewmodelmyclick1",
            "name" : "myclick1",
            "params" : [ {
              "name" : "state",
              "shownName" : "state",
              "value" : "{DATA~/#{left-data-grid-component}/momBakingStatus}",
              "defaultValue" : null
            } ],
            "handlerName" : "myclick",
            "cmpId" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "26dda993-b789-4c05-9ffe-911ec997c6bd",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"cancelChanges\":true,\"width\":\"2000\",\"height\":\"1000\",\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2250",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"rootviewmodelhqyhelpAdd1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "4c7d9ee1-30c1-402c-a244-451eaac8e93a",
            "code" : "rootviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"cancelChanges\":true,\"width\":\"2000\",\"height\":\"800\",\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2250",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{left-data-grid-component}/id}\",\"action\":\"LoadAndEdit1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "2696d2b9-4f2b-45cf-bc8d-50d17617c276",
            "code" : "rootviewmodelopenDialog3",
            "name" : "弹出窗口3",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"cancelChanges\":true,\"width\":\"2000\",\"height\":\"800\",\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2250",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{left-data-grid-component}/id}\",\"action\":\"rootviewmodelmyaddhqy1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "0b253787-c7ec-4422-894f-badb4f34bff3",
            "code" : "rootviewmodelLoad1",
            "name" : "加载数据1",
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
            "id" : "016cca9c-4927-4aea-8e80-1123dc29f7c2",
            "code" : "rootviewmodelopenDialog4",
            "name" : "弹出窗口4",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"cancelChanges\":true,\"width\":\"1500\",\"height\":\"800\",\"title\":\"\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_2250",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"id\":\"{DATA~/#{left-data-grid-component}/id}\",\"action\":\"LoadAndView1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "875861c2-229f-4b5f-ac8d-445b9fa3308c",
            "code" : "rootviewmodelmymethod1",
            "name" : "自定义调用弹窗1",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog2",
              "defaultValue" : null
            }, {
              "name" : "state",
              "shownName" : "state",
              "value" : "{DATA~/#{left-data-grid-component}/momBakingStatus}",
              "defaultValue" : null
            }, {
              "name" : "component",
              "shownName" : "component",
              "value" : "left-data-grid-component",
              "defaultValue" : null
            }, {
              "name" : "grid",
              "shownName" : "grid",
              "value" : "left-data-grid",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "07b58fcd-3aed-46db-8d4c-a9cfbd30aeff",
            "code" : "rootviewmodelmymethod2",
            "name" : "自定义调用弹窗2",
            "params" : [ {
              "name" : "method",
              "shownName" : "method",
              "value" : "rootviewmodelopenDialog4",
              "defaultValue" : null
            }, {
              "name" : "state",
              "shownName" : "state",
              "value" : "{DATA~/#{left-data-grid-component}/momBakingStatus}",
              "defaultValue" : null
            }, {
              "name" : "component",
              "shownName" : "component",
              "value" : "left-data-grid-component",
              "defaultValue" : null
            }, {
              "name" : "grid",
              "shownName" : "grid",
              "value" : "left-data-grid",
              "defaultValue" : null
            } ],
            "handlerName" : "mymethod",
            "cmpId" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "289c0a86-1ed3-4a84-8a7c-b0cf91ca36d2",
            "code" : "rootviewmodeltoolBarItemClick21",
            "name" : "批量生产移库任务点击事件1",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "9b47a08a-26fb-4104-b7e6-f1056e2a51e9",
            "code" : "toolBarItemClick3",
            "name" : "删除点击事件3",
            "params" : [ ],
            "handlerName" : "toolBarItemClick3",
            "cmpId" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "6dcd4d45-5370-441d-8628-03e8e676f947",
            "code" : "rootviewmodelopenDialog5",
            "name" : "弹出窗口5",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_4546",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"rootLoad1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "c5b37306-aa10-4949-96fa-08ce5044f979",
            "code" : "rootviewmodeltoolBarItemClick41",
            "name" : "烘焙撤回点击事件41",
            "params" : [ ],
            "handlerName" : "toolBarItemClick4",
            "cmpId" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "cc7b9e7b-db65-4623-8680-da08c6b4b888",
            "code" : "id",
            "name" : "原始数据id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "left-data-grid-component-viewmodel",
          "code" : "left-data-grid-component-viewmodel",
          "name" : "烘焙计划",
          "fields" : [ {
            "type" : "Form",
            "id" : "52ea2250-d4d2-4d77-a2ea-d00384b329f1",
            "fieldName" : "momCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "c60ba68e-9ba4-4495-8d3f-29f31c3a8a41",
            "fieldName" : "momEmployeeID_MomEmployeeID_Name",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "4a801bdb-cacd-4409-82ef-7741c621b6b1",
            "fieldName" : "momTeamGroup_MomTeamGroup_MomTeamName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "950f2cb9-d808-4d7d-a048-84d340266039",
            "fieldName" : "momWareHouse_MomWareHouse_MomWarehouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "04c68964-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "45626960-dd19-4abf-a208-1906ba12dcd5",
            "fieldName" : "momTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "16a4c189-c1cb-4cb3-904c-a091467520e2",
            "fieldName" : "momNotes",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "21eafb31-4c58-4c77-a49e-86e4e7170670",
            "fieldName" : "momClassesId_MomClassesId_MomClassesName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "commands" : [ {
            "id" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
            "code" : "LoadNavList1",
            "name" : "加载导航列表数据",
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
            "handlerName" : "LoadNavList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
            "code" : "LoadSubList1",
            "name" : "加载子列表数据",
            "params" : [ {
              "name" : "fid",
              "shownName" : "待加载列表数据的父对象标识",
              "value" : "{DATA~/#{left-data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "子列表组件标识",
              "value" : "right-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadSubList",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "left-data-grid-component"
          }, {
            "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "LoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "left-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "left-data-grid-component"
          }, {
            "id" : "37c4b704-9213-42ec-be24-6d992a79a49a",
            "code" : "leftdatagridcomponentviewmodelFilter1",
            "name" : "过滤列表数据1",
            "params" : [ {
              "name" : "commandName",
              "shownName" : "过滤回调方法",
              "value" : "LoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "left-data-grid-component",
              "defaultValue" : null
            } ],
            "handlerName" : "Filter",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "2b4807ef-4c6c-4a91-a4dc-679631d45e86",
            "code" : "leftdatagridcomponentviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{left-data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "LoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{left-data-grid-component}",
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
            "targetComponent" : "left-data-grid-component"
          }, {
            "id" : "849be33b-6cf9-41bd-b85e-6a21bd03fe32",
            "code" : "leftdatagridcomponentviewmodeltoolBarItemClick41",
            "name" : "烘焙撤回点击事件41",
            "params" : [ ],
            "handlerName" : "toolBarItemClick4",
            "cmpId" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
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
        }, {
          "id" : "right-data-grid-component-viewmodel",
          "code" : "right-data-grid-component-viewmodel",
          "name" : "烘焙计划明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "abcfe1de-f560-4d2c-b5d4-e1f91e2e6830",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ea82bf2e-16d1-44fb-be77-401bfab9f0fb",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "2e03a651-5c43-4d94-8208-7a3bb82cf1cc",
            "fieldName" : "momMaterialID_MomMaterialID_MomMark",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "f9e8c692-3274-4ee8-8cfc-937aed2888b5",
            "fieldName" : "momMaterialID_MomMaterialID_MomSpecifications",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "61e01e1b-196d-42d0-92d0-0c4cec59457f",
            "fieldName" : "momMaterialID_MomMaterialID_MomMaterialName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "bc790af8-ccb4-404b-a414-458fa21a1bd4",
            "fieldName" : "momMaterialID_MomMaterialID_MomMaterialCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "3b750eea-de84-403a-b912-94d69dd86f89",
            "fieldName" : "momMaterialID_MomMaterialID_MomUnit",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "cef10866-d166-415f-8484-b89501ce3fcf",
            "fieldName" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "22065a43-4aa0-477c-b337-6990c6401251",
            "fieldName" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "0f6668c3-ba93-4166-abec-d58e59c7e29c",
            "fieldName" : "momNetRequirement",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          } ],
          "commands" : [ {
            "id" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{left-data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功后的提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Remove",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "right-data-grid-component"
          }, {
            "id" : "0bff6d80-33f5-46a5-8e42-3c2631bdfcef",
            "code" : "RouteToAdd1",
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
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToAdd",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1a666047-59ec-461d-ac44-bbf067865ac5",
            "code" : "RouteToEdit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToEdit",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c383dcc6-1270-473a-9b71-78d695788231",
            "code" : "RouteToView1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{left-data-grid-component}/id}\"}",
              "defaultValue" : null
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "tabName",
              "shownName" : "标签页标题",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "enableRefresh",
              "shownName" : "支持刷新列表数据",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RouteToView",
            "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "28165f25-4b33-42d6-8c28-99b498d1fe5e",
            "code" : "rightdatagridcomponentviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{left-data-grid-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "LoadNavList1",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{left-data-grid-component}",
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
            "targetComponent" : "right-data-grid-component"
          } ],
          "serviceRefs" : [ ],
          "states" : [ ],
          "bindTo" : "/dgmomglhqyhbjhmxs",
          "parent" : "root-viewmodel",
          "enableValidation" : false,
          "allowEmpty" : true,
          "pagination" : {
            "enable" : false
          }
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-navigate f-page-is-grid-grid"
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
                    "html" : "<span class=\"f-title-icon f-text-orna-dict\"><i class=\"f-icon f-icon-page-title-dictionary\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'烘焙计划'}}</h4>",
                    "__parentId__" : "header-title-container"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "draggable" : false,
                  "isLikeCardContainer" : false,
                  "__parentId__" : "header-nav"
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
                    "disable" : false,
                    "text" : "新增",
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-suej",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "查看",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelmymethod2",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-awfv",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "复制",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "toolBarItemClick",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-qi6n",
                    "type" : "ToolBarItem",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : false,
                    "text" : "烘焙计划模板列表",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelopenDialog5",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  } ],
                  "visible" : true,
                  "buttonSize" : "default",
                  "popDirection" : "default",
                  "__parentId__" : "header-nav"
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "draggable" : false,
                "isLikeCardContainer" : false,
                "__parentId__" : "page-header"
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false,
              "__parentId__" : "root-layout"
            }, {
              "id" : "main-container",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "content-splitter",
                "type" : "Splitter",
                "appearance" : {
                  "class" : "f-page-content f-utils-flex-column"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "content-list",
                  "type" : "SplitterPane",
                  "appearance" : {
                    "class" : "f-col-h6 f-page-content-nav"
                  },
                  "size" : null,
                  "resizable" : true,
                  "resizeHandlers" : "s",
                  "contents" : [ {
                    "id" : "left-data-grid-component-ref",
                    "type" : "ComponentRef",
                    "component" : "left-data-grid-component",
                    "visible" : true,
                    "__parentId__" : "content-list"
                  } ],
                  "visible" : true,
                  "__parentId__" : "content-splitter"
                }, {
                  "id" : "content-main",
                  "type" : "SplitterPane",
                  "appearance" : {
                    "class" : "f-page-content-main"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "right-data-grid-component-ref",
                    "type" : "ComponentRef",
                    "component" : "right-data-grid-component",
                    "visible" : true,
                    "__parentId__" : "content-main"
                  }, {
                    "id" : "modalcontainer_2250",
                    "type" : "ModalContainer",
                    "appearance" : null,
                    "visible" : true,
                    "contentType" : "form",
                    "externalCmp" : "bakingPlanWH-la23-component",
                    "url" : null,
                    "useIsolateJs" : true,
                    "component" : "bakingPlanWH-la23-component-bakingPlanWH-root-component",
                    "__parentId__" : "content-main"
                  }, {
                    "id" : "modalcontainer_4546",
                    "type" : "ModalContainer",
                    "appearance" : null,
                    "visible" : true,
                    "contentType" : "form",
                    "externalCmp" : "DGMOMGLHQYHBJHMBList-haqt-component",
                    "url" : null,
                    "useIsolateJs" : false,
                    "component" : "DGMOMGLHQYHBJHMBList-haqt-component-DGMOMGLHQYHBJHMBList-root-component",
                    "__parentId__" : "content-main"
                  } ],
                  "visible" : true,
                  "resizable" : false,
                  "resizeHandlers" : "",
                  "__parentId__" : "content-splitter"
                } ],
                "visible" : true,
                "orientation" : "horizontal",
                "__parentId__" : "main-container"
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false,
              "__parentId__" : "root-layout"
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "draggable" : false,
            "isLikeCardContainer" : false,
            "__parentId__" : "root-component"
          } ],
          "appearance" : null,
          "visible" : true,
          "afterViewInit" : null,
          "__parentId__" : null
        }, {
          "id" : "left-data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "left-data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "LoadNavList1",
          "contents" : [ {
            "id" : "left-data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-nav"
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
              "id" : "list-filter-container-xszx",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-filter-container"
              },
              "visible" : true,
              "contents" : [ {
                "id" : "list-filter-xszx",
                "type" : "ListFilter",
                "appearance" : null,
                "controlSource" : "normal",
                "filterList" : [ {
                  "id" : "52ea2250-d4d2-4d77-a2ea-d00384b329f1",
                  "labelCode" : "MomCode",
                  "code" : "MomCode",
                  "name" : "单据编号",
                  "control" : {
                    "id" : "52ea2250-d4d2-4d77-a2ea-d00384b329f1",
                    "controltype" : "text",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : "",
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "dab117bd-49ed-43d4-8667-8d459dec4de8",
                  "labelCode" : "MomEmployeeID.MomEmployeeID_ID",
                  "code" : "ID",
                  "name" : "提报人",
                  "control" : {
                    "id" : "dab117bd-49ed-43d4-8667-8d459dec4de8",
                    "controltype" : "help",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009",
                    "uri" : "DGMOMGLHQYHBJH.momEmployeeID_MomEmployeeID_ID",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "name",
                    "displayType" : "List",
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "expandLevel" : -1,
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20,
                    "modalConfig" : {
                      "modalCmp" : null,
                      "mapFields" : "",
                      "showHeader" : true,
                      "title" : "",
                      "showCloseButton" : true,
                      "showMaxButton" : true,
                      "width" : 800,
                      "height" : 600,
                      "showFooterButtons" : true,
                      "footerButtons" : [ ]
                    }
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "608f2230-85e3-4424-a848-22ddfe89520d",
                  "labelCode" : "MomWareHouse.MomWareHouse_ID",
                  "code" : "ID",
                  "name" : "仓库名称",
                  "control" : {
                    "id" : "608f2230-85e3-4424-a848-22ddfe89520d",
                    "controltype" : "help",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33",
                    "uri" : "DGMOMGLHQYHBJH.momWareHouse_MomWareHouse_ID",
                    "idField" : "id",
                    "valueField" : "id",
                    "textField" : "momWarehouseName",
                    "displayType" : "List",
                    "enableFullTree" : false,
                    "loadTreeDataType" : "default",
                    "multiSelect" : false,
                    "enableCascade" : false,
                    "expandLevel" : -1,
                    "conditions" : [ ],
                    "pageList" : "10,20,30,50",
                    "pageSize" : 20
                  },
                  "placeHolder" : ""
                }, {
                  "id" : "04c68964-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "04c68964-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "isExtend" : false,
                    "required" : false,
                    "showLabel" : true,
                    "format" : "yyyy-MM-dd"
                  }
                } ],
                "liveSearch" : false,
                "alLeft" : true,
                "autoWidth" : false,
                "filterClass" : "",
                "autoLabel" : true,
                "query" : "leftdatagridcomponentviewmodelFilter1",
                "binding" : null,
                "disable" : false,
                "showReminder" : false,
                "showExtendInSidebar" : true,
                "visible" : true,
                "searchChange" : null,
                "clearSelectedText" : "清空筛选",
                "clear" : null,
                "defaultEmptyValueSearch" : true,
                "__parentId__" : "list-filter-container-xszx"
              } ],
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false,
              "__parentId__" : "left-data-grid-section"
            }, {
              "id" : "left-data-grid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dgmomglhqyhbjhs",
              "fields" : [ {
                "id" : "momCode_52ea2250_y9kc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据编号",
                "captionTemplate" : null,
                "dataField" : "momCode",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCode",
                  "field" : "52ea2250-d4d2-4d77-a2ea-d00384b329f1",
                  "fullPath" : "MomCode"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momTime_45626960_ehnh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTime",
                  "field" : "45626960-dd19-4abf-a208-1906ba12dcd5",
                  "fullPath" : "MomTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momTime",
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
                  "dateFormat" : "yyyy-MM-dd"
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
                "localizationType" : "DateTime",
                "colTemplate" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momWareHouse_MomWareHouse_MomWarehouseName_950f2cb9_n1c5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWareHouse.momWareHouse_MomWarehouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWareHouse_MomWareHouse_MomWarehouseName",
                  "field" : "950f2cb9-d808-4d7d-a048-84d340266039",
                  "fullPath" : "MomWareHouse.MomWareHouse_MomWarehouseName"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momEmployeeID_MomEmployeeID_Name_c60ba68e_7xsv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "提报人",
                "captionTemplate" : null,
                "dataField" : "momEmployeeID.momEmployeeID_Name",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeID_MomEmployeeID_Name",
                  "field" : "c60ba68e-9ba4-4495-8d3f-29f31c3a8a41",
                  "fullPath" : "MomEmployeeID.MomEmployeeID_Name"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momTeamGroup_MomTeamGroup_MomTeamName_4a801bdb_ee94",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "提报班组",
                "captionTemplate" : null,
                "dataField" : "momTeamGroup.momTeamGroup_MomTeamName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamGroup_MomTeamGroup_MomTeamName",
                  "field" : "4a801bdb-cacd-4409-82ef-7741c621b6b1",
                  "fullPath" : "MomTeamGroup.MomTeamGroup_MomTeamName"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momClassesId_MomClassesId_MomClassesName_21eafb31_8zmm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "班次名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momClassesId_MomClassesId_MomClassesName",
                  "field" : "21eafb31-4c58-4c77-a49e-86e4e7170670",
                  "fullPath" : "MomClassesId.MomClassesId_MomClassesName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momClassesId.momClassesId_MomClassesName",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momCreateEdit_CreatedOn_04c68964_7hji",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "制单时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "04c68964-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "MomCreateEdit.CreatedOn"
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momNotes_16a4c189_lww7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据备注",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "16a4c189-c1cb-4cb3-904c-a091467520e2",
                  "fullPath" : "MomNotes"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momNotes",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : true,
              "selectable" : null,
              "showCheckbox" : true,
              "showAllCheckbox" : false,
              "checkOnSelect" : false,
              "selectOnCheck" : false,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupTotalText" : "",
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "onSelectionChange" : "LoadSubList1",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "fitColumns" : true,
              "autoFitColumns" : false,
              "pageChange" : "ChangePage1",
              "pageSizeChanged" : "ChangePage1",
              "styler" : null,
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
              "pagination" : true,
              "lockPagination" : false,
              "showPageSize" : false,
              "editable" : null,
              "fixedColumns" : [ ],
              "enableCommandColumn" : "custom",
              "onEditClicked" : null,
              "onDeleteClicked" : null,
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
              "pageSize" : 20,
              "draggable" : false,
              "customCommandColumnTempl" : "<div class=\"f-btn-group \">\r\n    <div class=\"btn-group-sm btn-group f-btn-group-links\"><button (click)=\"this.viewModel.leftdatagridcomponentviewmodeltoolBarItemClick41()\" class=\"btn-link btn ng-star-inserted\">烘焙撤回</button></div>\r\n</div>",
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false,
              "__parentId__" : "left-data-grid-section"
            } ],
            "visible" : true,
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            },
            "__parentId__" : "left-data-grid-component"
          } ],
          "visible" : true,
          "afterViewInit" : null,
          "__parentId__" : null
        }, {
          "id" : "right-data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "right-data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "",
          "contents" : [ {
            "id" : "right-data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-main"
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
              "id" : "right-data-grid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dgmomglhqyhbjhmxs",
              "fields" : [ {
                "id" : "momProductionOrderId_MomProductionOrderId_momJobNumber_cef10866_g8si",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
                  "field" : "cef10866-d166-415f-8484-b89501ce3fcf",
                  "fullPath" : "MomProductionOrderId.MomProductionOrderId_momJobNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProductionOrderId.momProductionOrderId_momJobNumber",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_22065a43_50ua",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
                  "field" : "22065a43-4aa0-477c-b337-6990c6401251",
                  "fullPath" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momProductionOrderId.momProductionOrderId_momPartsDrawingNumber",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momMaterialID_MomMaterialID_MomMark_2e03a651_g9jr",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialID_MomMaterialID_MomMark",
                  "field" : "2e03a651-5c43-4d94-8208-7a3bb82cf1cc",
                  "fullPath" : "MomMaterialID.MomMaterialID_MomMark"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialID.momMaterialID_MomMark",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momMaterialID_MomMaterialID_MomSpecifications_f9e8c692_30sk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialID_MomMaterialID_MomSpecifications",
                  "field" : "f9e8c692-3274-4ee8-8cfc-937aed2888b5",
                  "fullPath" : "MomMaterialID.MomMaterialID_MomSpecifications"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialID.momMaterialID_MomSpecifications",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momMaterialID_MomMaterialID_MomMaterialName_61e01e1b_vtkm",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialID_MomMaterialID_MomMaterialName",
                  "field" : "61e01e1b-196d-42d0-92d0-0c4cec59457f",
                  "fullPath" : "MomMaterialID.MomMaterialID_MomMaterialName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialID.momMaterialID_MomMaterialName",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momMaterialID_MomMaterialID_MomMaterialCode_bc790af8_c7wp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialID_MomMaterialID_MomMaterialCode",
                  "field" : "bc790af8-ccb4-404b-a414-458fa21a1bd4",
                  "fullPath" : "MomMaterialID.MomMaterialID_MomMaterialCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialID.momMaterialID_MomMaterialCode",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momMaterialID_MomMaterialID_MomUnit_3b750eea_9t2h",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialID_MomMaterialID_MomUnit",
                  "field" : "3b750eea-de84-403a-b912-94d69dd86f89",
                  "fullPath" : "MomMaterialID.MomMaterialID_MomUnit"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momMaterialID.momMaterialID_MomUnit",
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momNumber_ea82bf2e_8ip2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "ea82bf2e-16d1-44fb-be77-401bfab9f0fb",
                  "fullPath" : "MomNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momNumber",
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
                  "decimal" : ".",
                  "prefix" : "",
                  "suffix" : ""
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
                "colTemplate" : null,
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momNetRequirement_0f6668c3_kp6y",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "净需求量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNetRequirement",
                  "field" : "0f6668c3-ba93-4166-abec-d58e59c7e29c",
                  "fullPath" : "MomNetRequirement"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momNetRequirement",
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momNotes_abcfe1de_pkyf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "captionTemplate" : null,
                "dataField" : "momNotes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "abcfe1de-f560-4d2c-b5d4-e1f91e2e6830",
                  "fullPath" : "MomNotes"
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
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
              "fitColumns" : true,
              "autoFitColumns" : false,
              "onSelectionChange" : "",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "styler" : null,
              "multiSort" : false,
              "showBorder" : true,
              "striped" : true,
              "showLineNumber" : true,
              "pageChange" : null,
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
              "pagination" : false,
              "lockPagination" : false,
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
              "draggable" : false,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false,
              "__parentId__" : "right-data-grid-section"
            } ],
            "visible" : true,
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            },
            "__parentId__" : "right-data-grid-component"
          } ],
          "visible" : true,
          "afterViewInit" : null,
          "__parentId__" : null
        } ],
        "webcmds" : [ {
          "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "ListListController.webcmd",
          "refedHandlers" : [ {
            "host" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
            "handler" : "LoadNavList"
          }, {
            "host" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
            "handler" : "LoadSubList"
          }, {
            "host" : "fd993ac1-8772-4048-a997-083e2fe400b4",
            "handler" : "Remove"
          }, {
            "host" : "0bff6d80-33f5-46a5-8e42-3c2631bdfcef",
            "handler" : "RouteToAdd"
          }, {
            "host" : "1a666047-59ec-461d-ac44-bbf067865ac5",
            "handler" : "RouteToEdit"
          }, {
            "host" : "c383dcc6-1270-473a-9b71-78d695788231",
            "handler" : "RouteToView"
          }, {
            "host" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
            "handler" : "ChangePage"
          } ],
          "code" : "ListListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/webcmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "37c4b704-9213-42ec-be24-6d992a79a49a",
            "handler" : "Filter"
          }, {
            "host" : "28165f25-4b33-42d6-8c28-99b498d1fe5e",
            "handler" : "RemoveRows"
          }, {
            "host" : "0b253787-c7ec-4422-894f-badb4f34bff3",
            "handler" : "Load"
          }, {
            "host" : "2b4807ef-4c6c-4a91-a4dc-679631d45e86",
            "handler" : "RemoveRows"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHBJH/bo-dgmomglhqyhbjh-front/metadata/components",
          "name" : "bakingPlan_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "5d47065a-16f4-4997-9f59-f99d60a045da",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "a1238f26-64e1-4d6c-8ff2-d7cbd11c21d9",
            "handler" : "myclick"
          }, {
            "host" : "875861c2-229f-4b5f-ac8d-445b9fa3308c",
            "handler" : "mymethod"
          }, {
            "host" : "07b58fcd-3aed-46db-8d4c-a9cfbd30aeff",
            "handler" : "mymethod"
          }, {
            "host" : "289c0a86-1ed3-4a84-8a7c-b0cf91ca36d2",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "9b47a08a-26fb-4104-b7e6-f1056e2a51e9",
            "handler" : "toolBarItemClick3"
          }, {
            "host" : "c5b37306-aa10-4949-96fa-08ce5044f979",
            "handler" : "toolBarItemClick4"
          }, {
            "host" : "849be33b-6cf9-41bd-b85e-6a21bd03fe32",
            "handler" : "toolBarItemClick4"
          } ],
          "code" : "bakingPlan_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHBJH/bo-dgmomglhqyhbjh-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "26dda993-b789-4c05-9ffe-911ec997c6bd",
            "handler" : "openDialog"
          }, {
            "host" : "4c7d9ee1-30c1-402c-a244-451eaac8e93a",
            "handler" : "openDialog"
          }, {
            "host" : "2696d2b9-4f2b-45cf-bc8d-50d17617c276",
            "handler" : "openDialog"
          }, {
            "host" : "016cca9c-4927-4aea-8e80-1123dc29f7c2",
            "handler" : "openDialog"
          }, {
            "host" : "6dcd4d45-5370-441d-8628-03e8e676f947",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
          "path" : "Gsp/WFWeb/WebApprove/bo-WebApprove/metadata/webcmd",
          "name" : "ApproveController.webcmd",
          "code" : "ApproveController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebApprove",
          "refedHandlers" : [ {
            "host" : "f500c19d-eea0-45a3-9d26-7c94a2aef5a3",
            "handler" : "submitWithBizDefKey"
          } ]
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqyhbjh-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ ],
          "commands" : [ {
            "code" : "load",
            "name" : "load",
            "command" : "leftdatagridcomponentviewmodelFilter1",
            "path" : "root-viewmodel.left-data-grid-component-viewmodel.leftdatagridcomponentviewmodelFilter1",
            "componentId" : "left-data-grid-component"
          } ],
          "states" : [ ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "bakingPlanWH-la23-component",
          "subscribeOn" : "SaveClick",
          "targetComponent" : "bakingPlan",
          "invoke" : "load",
          "invokeComponentId" : "left-data-grid-component",
          "paramMappings" : [ ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "7474bb20-739a-4c1f-bb55-30b0520d88d4",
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
                "id" : "26dda993-b789-4c05-9ffe-911ec997c6bd",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"cancelChanges\":true,\"width\":\"2000\",\"height\":\"1000\",\"title\":\"\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_2250",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"rootviewmodelhqyhelpAdd1\"}",
                  "defaultValue" : null
                } ],
                "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "label" : "DialogController",
                "name" : "弹窗控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-suej",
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
                "id" : "07b58fcd-3aed-46db-8d4c-a9cfbd30aeff",
                "label" : "rootviewmodelmymethod2",
                "name" : "自定义调用弹窗2",
                "handlerName" : "mymethod",
                "params" : [ {
                  "name" : "method",
                  "shownName" : "method",
                  "value" : "rootviewmodelopenDialog4",
                  "defaultValue" : null
                }, {
                  "name" : "state",
                  "shownName" : "state",
                  "value" : "{DATA~/#{left-data-grid-component}/momBakingStatus}",
                  "defaultValue" : null
                }, {
                  "name" : "component",
                  "shownName" : "component",
                  "value" : "left-data-grid-component",
                  "defaultValue" : null
                }, {
                  "name" : "grid",
                  "shownName" : "grid",
                  "value" : "left-data-grid",
                  "defaultValue" : null
                } ],
                "cmpId" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
                "label" : "bakingPlan_frm_Controller",
                "name" : "烘焙计划_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-awfv",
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
                "id" : "5d47065a-16f4-4997-9f59-f99d60a045da",
                "label" : "toolBarItemClick",
                "name" : "复制点击事件",
                "handlerName" : "toolBarItemClick",
                "params" : [ ],
                "cmpId" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "5ff458ea-aac2-478d-9f10-39a4480b0f67",
                "label" : "bakingPlan_frm_Controller",
                "name" : "烘焙计划_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-qi6n",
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
                "id" : "6dcd4d45-5370-441d-8628-03e8e676f947",
                "label" : "rootviewmodelopenDialog5",
                "name" : "弹出窗口5",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_4546",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"rootLoad1\"}",
                  "defaultValue" : null
                } ],
                "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "label" : "DialogController",
                "name" : "弹窗控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "list-filter-xszx",
            "viewModelId" : "left-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "query",
                "name" : "查询事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "37c4b704-9213-42ec-be24-6d992a79a49a",
                "label" : "leftdatagridcomponentviewmodelFilter1",
                "name" : "过滤列表数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "commandName",
                  "shownName" : "过滤回调方法",
                  "value" : "LoadNavList1",
                  "defaultValue" : null
                }, {
                  "name" : "frameId",
                  "shownName" : "目标组件",
                  "value" : "left-data-grid-component",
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
            "id" : "left-data-grid",
            "viewModelId" : "left-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onSelectionChange",
                "name" : "行切换事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "5fadb913-41e9-4bc0-ad61-1d25abcc1d36",
                "label" : "LoadSubList1",
                "name" : "加载子列表数据",
                "handlerName" : "LoadSubList",
                "params" : [ {
                  "name" : "fid",
                  "shownName" : "待加载列表数据的父对象标识",
                  "value" : "{DATA~/#{left-data-grid-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "frameId",
                  "shownName" : "子列表组件标识",
                  "value" : "right-data-grid-component",
                  "defaultValue" : null
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageChange",
                "name" : "切换页码事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "LoadNavList1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "left-data-grid-component",
                  "defaultValue" : null
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageSizeChanged",
                "name" : "分页条数变化事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "62872bd3-b0c8-4d1c-bbf1-1b0daf7be0ed",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "LoadNavList1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "left-data-grid-component",
                  "defaultValue" : null
                } ],
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "left-data-grid-component",
            "viewModelId" : "left-data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onInit",
                "name" : "初始化事件"
              },
              "targetComponent" : {
                "id" : "left-data-grid-component",
                "viewModelId" : "left-data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "27df6df8-6434-44d2-ba0d-e3a7ec5a706f",
                "label" : "LoadNavList1",
                "name" : "加载导航列表数据",
                "handlerName" : "LoadNavList",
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
                "cmpId" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "26436aa8-88a7-4aee-bf0b-9843c1e8afbf",
                "label" : "ListListController",
                "name" : "双列表控制器"
              }
            } ]
          }
        } ],
        "externalComponents" : [ {
          "id" : "bakingPlanWH-la23-component",
          "uri" : "97fd20e0-7561-44c0-8148-802942992f76",
          "name" : "烘焙计划新增",
          "code" : "bakingPlanWH",
          "fileName" : "bakingPlanWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHBJH/bo-dgmomglhqyhbjh-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front",
          "declarations" : {
            "events" : [ {
              "code" : "SaveClick",
              "name" : "保存加载刷新",
              "event" : "click",
              "path" : "root-component.root-layout.main-container.like-card-container.contentcontainer_1765.responselayout_1526.layout_9291.button_2088",
              "params" : [ ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_2250",
          "useIsolateJs" : true,
          "projectName" : "bo-dgmomglhqyhbjh-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        }, {
          "id" : "DGMOMGLHQYHBJHMBList-haqt-component",
          "uri" : "282c3a26-d399-440d-9716-87fe48f984d0",
          "name" : "烘焙计划模板列表",
          "code" : "DGMOMGLHQYHBJHMBList",
          "fileName" : "DGMOMGLHQYHBJHMBList.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHBJH/bo-dgmomglhqyhbjh-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front",
          "declarations" : {
            "events" : [ ],
            "commands" : [ {
              "code" : "load",
              "name" : "load",
              "command" : "LoadNavList1",
              "path" : "left-data-grid-component-viewmodel.LoadNavList1",
              "componentId" : "left-data-grid-component"
            } ],
            "states" : [ ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_4546",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqyhbjh-front",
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
        "enableServerSideChangeDetection" : false,
        "publishFormProcess" : true,
        "combineFormMode" : "custom"
      }
    },
    "CreationDate" : null
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHBJH/bo-dgmomglhqyhbjh-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}