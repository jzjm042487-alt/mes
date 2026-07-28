{
  "Header" : {
    "Code" : "bakingPlanWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front",
    "CertId" : null,
    "Name" : "烘焙计划新增",
    "FileName" : "bakingPlanWH.frm",
    "BizobjectID" : "729a2816-3d1f-6da3-8177-869f7b92cb05",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "97fd20e0-7561-44c0-8148-802942992f76",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "b64a6fa7-3588-4e06-be70-a741cb6d90a9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front",
      "Code" : "bakingPlanWH.frm",
      "Name" : "bakingPlanWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "729a2816-3d1f-6da3-8177-869f7b92cb05"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "97fd20e0-7561-44c0-8148-802942992f76",
    "Contents" : {
      "module" : {
        "id" : "bakingPlanWH",
        "code" : "bakingPlanWH",
        "name" : "烘焙计划新增",
        "caption" : "烘焙计划新增",
        "type" : "Module",
        "creator" : "hqy",
        "creationDate" : "2023-08-29T08:32:28.159Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "68657fc5-6980-421b-af54-758b60d37e0e",
          "eapiCode" : "bakingPlanWH_frm",
          "eapiName" : "烘焙计划新增_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHBJH/bo-dgmomglhqyhbjh-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front",
          "sourceType" : "vo",
          "code" : "bakingPlanWH_frm",
          "entities" : [ {
            "type" : {
              "$type" : "EntityType",
              "primary" : "id",
              "fields" : [ {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : true,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "defaultValue" : "",
                "bindingField" : "id",
                "bindingPath" : "id",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "ID",
                "originalId" : "eaccbf19-6d95-4ce6-9ccf-4e7ff8d3432d",
                "path" : "ID",
                "label" : "id",
                "id" : "eaccbf19-6d95-4ce6-9ccf-4e7ff8d3432d",
                "name" : "主键"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "defaultValue" : "",
                "bindingField" : "version",
                "bindingPath" : "version",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "code" : "Version",
                "originalId" : "3eac5f35-6fde-46f0-bca3-3f30f477e782",
                "path" : "Version",
                "label" : "version",
                "id" : "3eac5f35-6fde-46f0-bca3-3f30f477e782",
                "name" : "版本"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "defaultValue" : "",
                "bindingField" : "momCode",
                "bindingPath" : "momCode",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "code" : "MomCode",
                "originalId" : "aeab7bcc-b46d-452c-9ecb-a1d885962d90",
                "path" : "MomCode",
                "label" : "momCode",
                "id" : "aeab7bcc-b46d-452c-9ecb-a1d885962d90",
                "name" : "单据编号"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momEmployeeID",
                "bindingPath" : "momEmployeeID",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momEmployeeID",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momEmployeeID",
                    "bindingPath" : "momEmployeeID.momEmployeeID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomEmployeeID",
                    "originalId" : "0c4fd3ee-97c1-4baf-8c87-6a5449e94785",
                    "path" : "MomEmployeeID.MomEmployeeID",
                    "label" : "momEmployeeID",
                    "id" : "0c4fd3ee-97c1-4baf-8c87-6a5449e94785",
                    "name" : "提报人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momEmployeeID_MomEmployeeID_ID",
                    "bindingPath" : "momEmployeeID.momEmployeeID_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "originalId" : "163bd87c-3835-4a8a-8e8f-5a20ab391891",
                    "path" : "MomEmployeeID.MomEmployeeID_ID",
                    "label" : "momEmployeeID_ID",
                    "id" : "163bd87c-3835-4a8a-8e8f-5a20ab391891",
                    "name" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momEmployeeID_MomEmployeeID_Name",
                    "bindingPath" : "momEmployeeID.momEmployeeID_Name",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "Name",
                    "originalId" : "55c2e024-32f5-4d88-bf09-a3b2af7e2b94",
                    "path" : "MomEmployeeID.MomEmployeeID_Name",
                    "label" : "momEmployeeID_Name",
                    "id" : "55c2e024-32f5-4d88-bf09-a3b2af7e2b94",
                    "name" : "名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momEmployeeID_MomEmployeeID_Code",
                    "bindingPath" : "momEmployeeID.momEmployeeID_Code",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "Code",
                    "originalId" : "a9124a06-cde3-4579-b118-2fa451d0224d",
                    "path" : "MomEmployeeID.MomEmployeeID_Code",
                    "label" : "momEmployeeID_Code",
                    "id" : "a9124a06-cde3-4579-b118-2fa451d0224d",
                    "name" : "编号"
                  } ],
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUser0c4f"
                },
                "code" : "MomEmployeeID",
                "originalId" : "76c484f4-5348-422e-95c0-aa33818140e9",
                "path" : "MomEmployeeID",
                "label" : "momEmployeeID",
                "id" : "76c484f4-5348-422e-95c0-aa33818140e9",
                "name" : "提报人"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momTeamGroup",
                "bindingPath" : "momTeamGroup",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momTeamGroup",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momTeamGroup",
                    "bindingPath" : "momTeamGroup.momTeamGroup",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomTeamGroup",
                    "originalId" : "927e4807-0568-46f6-a836-94925497bd99",
                    "path" : "MomTeamGroup.MomTeamGroup",
                    "label" : "momTeamGroup",
                    "id" : "927e4807-0568-46f6-a836-94925497bd99",
                    "name" : "提报班组"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momTeamGroup_MomTeamGroup_ID",
                    "bindingPath" : "momTeamGroup.momTeamGroup_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "originalId" : "ff8055e3-3623-48ab-807c-dcad65a36a30",
                    "path" : "MomTeamGroup.MomTeamGroup_ID",
                    "label" : "momTeamGroup_ID",
                    "id" : "ff8055e3-3623-48ab-807c-dcad65a36a30",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momTeamGroup_MomTeamGroup_MomTeamName",
                    "bindingPath" : "momTeamGroup.momTeamGroup_MomTeamName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomTeamName",
                    "originalId" : "1e0cd6f0-b28c-420d-bb41-504bb87ca4cc",
                    "path" : "MomTeamGroup.MomTeamGroup_MomTeamName",
                    "label" : "momTeamGroup_MomTeamName",
                    "id" : "1e0cd6f0-b28c-420d-bb41-504bb87ca4cc",
                    "name" : "班组名称"
                  } ],
                  "entities" : [ ],
                  "displayName" : "班组管理",
                  "name" : "DGMOMGLHQYBZGL927e"
                },
                "code" : "MomTeamGroup",
                "originalId" : "870b2535-a242-4248-8623-d34c8a207a55",
                "path" : "MomTeamGroup",
                "label" : "momTeamGroup",
                "id" : "870b2535-a242-4248-8623-d34c8a207a55",
                "name" : "提报班组"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momWareHouse",
                "bindingPath" : "momWareHouse",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momWareHouse",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momWareHouse",
                    "bindingPath" : "momWareHouse.momWareHouse",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomWareHouse",
                    "originalId" : "b8c180d1-96f0-4208-b751-0f392447a068",
                    "path" : "MomWareHouse.MomWareHouse",
                    "label" : "momWareHouse",
                    "id" : "b8c180d1-96f0-4208-b751-0f392447a068",
                    "name" : "所属仓库"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momWareHouse_MomWareHouse_ID",
                    "bindingPath" : "momWareHouse.momWareHouse_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "originalId" : "5eec3401-004d-4b1f-9ed0-d9ab4dc3b1e2",
                    "path" : "MomWareHouse.MomWareHouse_ID",
                    "label" : "momWareHouse_ID",
                    "id" : "5eec3401-004d-4b1f-9ed0-d9ab4dc3b1e2",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momWareHouse_MomWareHouse_MomWarehouseName",
                    "bindingPath" : "momWareHouse.momWareHouse_MomWarehouseName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "code" : "MomWarehouseName",
                    "originalId" : "4669f41f-1d5f-4f19-a4ee-3cb0bb4cc118",
                    "path" : "MomWareHouse.MomWareHouse_MomWarehouseName",
                    "label" : "momWareHouse_MomWarehouseName",
                    "id" : "4669f41f-1d5f-4f19-a4ee-3cb0bb4cc118",
                    "name" : "仓库名称"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momWareHouse_MomWareHouse_MomWarehouseCode",
                    "bindingPath" : "momWareHouse.momWareHouse_MomWarehouseCode",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 30,
                      "name" : "String"
                    },
                    "code" : "MomWarehouseCode",
                    "originalId" : "17e133b5-b3ea-4067-911b-a766ade79f8b",
                    "path" : "MomWareHouse.MomWareHouse_MomWarehouseCode",
                    "label" : "momWareHouse_MomWarehouseCode",
                    "id" : "17e133b5-b3ea-4067-911b-a766ade79f8b",
                    "name" : "仓库编码"
                  } ],
                  "entities" : [ ],
                  "displayName" : "仓库信息",
                  "name" : "DGMOMGLLJJCKGLCKXXB8c1"
                },
                "code" : "MomWareHouse",
                "originalId" : "a71a2573-605b-4a9a-a5a4-f81c295c963a",
                "path" : "MomWareHouse",
                "label" : "momWareHouse",
                "id" : "a71a2573-605b-4a9a-a5a4-f81c295c963a",
                "name" : "所属仓库"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "defaultValue" : "",
                "bindingField" : "momTime",
                "bindingPath" : "momTime",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "code" : "MomTime",
                "originalId" : "762361fe-003f-4f9c-98ea-6e0c4aba5c02",
                "path" : "MomTime",
                "label" : "momTime",
                "id" : "762361fe-003f-4f9c-98ea-6e0c4aba5c02",
                "name" : "单据时间"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momProductionManagement",
                "bindingPath" : "momProductionManagement",
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "momProductionManagement",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momProductionManagement",
                    "bindingPath" : "momProductionManagement.momProductionManagement",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "MomProductionManagement",
                    "originalId" : "51d625e1-128d-49f8-afdd-033e3d4b4cf0",
                    "path" : "MomProductionManagement.MomProductionManagement",
                    "label" : "momProductionManagement",
                    "id" : "51d625e1-128d-49f8-afdd-033e3d4b4cf0",
                    "name" : "生产管理"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momProductionManagement_Mom_ID",
                    "bindingPath" : "momProductionManagement.mom_ID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "originalId" : "c96d3af5-4703-406a-85a8-4d4141fc4f63",
                    "path" : "MomProductionManagement.Mom_ID",
                    "label" : "mom_ID",
                    "id" : "c96d3af5-4703-406a-85a8-4d4141fc4f63",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momProductionManagement_Mom_momJobNumber",
                    "bindingPath" : "momProductionManagement.mom_momJobNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "momJobNumber",
                    "originalId" : "a4f3872e-a8ec-4cc7-8086-630a8f2ba31d",
                    "path" : "MomProductionManagement.Mom_momJobNumber",
                    "label" : "mom_momJobNumber",
                    "id" : "a4f3872e-a8ec-4cc7-8086-630a8f2ba31d",
                    "name" : "工号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momProductionManagement_Mom_momPartsDrawingNumber",
                    "bindingPath" : "momProductionManagement.mom_momPartsDrawingNumber",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "momPartsDrawingNumber",
                    "originalId" : "68120466-a135-4763-bd5b-6320f6e5e766",
                    "path" : "MomProductionManagement.Mom_momPartsDrawingNumber",
                    "label" : "mom_momPartsDrawingNumber",
                    "id" : "68120466-a135-4763-bd5b-6320f6e5e766",
                    "name" : "部件图号"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momProductionManagement_Mom_momPartsDrawingName",
                    "bindingPath" : "momProductionManagement.mom_momPartsDrawingName",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "code" : "momPartsDrawingName",
                    "originalId" : "9135ea97-f9e5-48ee-9c93-25029d653dbb",
                    "path" : "MomProductionManagement.Mom_momPartsDrawingName",
                    "label" : "mom_momPartsDrawingName",
                    "id" : "9135ea97-f9e5-48ee-9c93-25029d653dbb",
                    "name" : "部件名称"
                  } ],
                  "entities" : [ ],
                  "displayName" : "生产管理",
                  "name" : "DGMOMGLCLFSCGL51d6"
                },
                "code" : "MomProductionManagement",
                "originalId" : "40aef4ed-9422-45f2-9180-d80694f146ea",
                "path" : "MomProductionManagement",
                "label" : "momProductionManagement",
                "id" : "40aef4ed-9422-45f2-9180-d80694f146ea",
                "name" : "生产管理"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "MultiTextBox"
                },
                "defaultValue" : "",
                "bindingField" : "momNotes",
                "bindingPath" : "momNotes",
                "type" : {
                  "$type" : "TextType",
                  "displayName" : "文本",
                  "length" : 0,
                  "name" : "Text"
                },
                "code" : "MomNotes",
                "originalId" : "0d03ab8c-5cdd-4a5e-bedd-5fd094819851",
                "path" : "MomNotes",
                "label" : "momNotes",
                "id" : "0d03ab8c-5cdd-4a5e-bedd-5fd094819851",
                "name" : "单据备注"
              }, {
                "$type" : "ComplexField",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "type" : {
                  "$type" : "ObjectType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "id" : "f700e385-cbd0-415b-b9b5-2dd85c02e3d8",
                    "name" : "创建人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "id" : "f700e385-1961-459e-8e08-c613ea144d1c",
                    "name" : "创建时间"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "id" : "f700e385-db7d-4441-a911-2d11ca7e8a44",
                    "name" : "最后修改人"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "id" : "f700e385-495b-4f29-a8fa-30644dd72fe6",
                    "name" : "最后修改时间"
                  } ],
                  "name" : "AdministrativeInfoF700",
                  "displayName" : "更新信息"
                },
                "code" : "MomCreateEdit",
                "originalId" : "f700e385-758d-4af8-9e31-791e71c7a4fd",
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "id" : "f700e385-758d-4af8-9e31-791e71c7a4fd",
                "name" : "数据新增和更新的人和时间"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "defaultValue" : "",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "code" : "MomDataState",
                "originalId" : "3c5a7f81-2d2b-43f2-a6a8-0c7771c985d4",
                "path" : "MomDataState",
                "label" : "momDataState",
                "id" : "3c5a7f81-2d2b-43f2-a6a8-0c7771c985d4",
                "name" : "数据状态(0:有效，1:无效)"
              }, {
                "$type" : "SimpleField",
                "multiLanguage" : false,
                "require" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "defaultValue" : "",
                "bindingField" : "momBakingStatus",
                "bindingPath" : "momBakingStatus",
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
                  "name" : "Enum"
                },
                "code" : "MomBakingStatus",
                "originalId" : "75b1c2ea-ed99-4ec2-bd87-524ac9bd8def",
                "path" : "MomBakingStatus",
                "label" : "momBakingStatus",
                "id" : "75b1c2ea-ed99-4ec2-bd87-524ac9bd8def",
                "name" : "烘焙状态"
              }, {
                "$type" : "ComplexField",
                "name" : "班次",
                "id" : "90ab525e-ee8d-4788-92a7-d96eea672df9",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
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
                    "originalId" : "e8964b76-2b1e-4189-a6bd-06d5dd3a1530",
                    "label" : "momClassesId",
                    "code" : "MomClassesId",
                    "bindingField" : "momClassesId",
                    "bindingPath" : "momClassesId.momClassesId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "6e76c77e-b18e-419b-8c06-007b6dd5e779",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId_ID",
                    "originalId" : "6e76c77e-b18e-419b-8c06-007b6dd5e779",
                    "label" : "momClassesId_ID",
                    "code" : "ID",
                    "bindingField" : "momClassesId_MomClassesId_ID",
                    "bindingPath" : "momClassesId.momClassesId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "班次名称",
                    "id" : "7311d3b0-3d3d-4ead-b4cd-db89353ca8e1",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 255,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomClassesId.MomClassesId_MomClassesName",
                    "originalId" : "7311d3b0-3d3d-4ead-b4cd-db89353ca8e1",
                    "label" : "momClassesId_MomClassesName",
                    "code" : "MomClassesName",
                    "bindingField" : "momClassesId_MomClassesId_MomClassesName",
                    "bindingPath" : "momClassesId.momClassesId_MomClassesName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momClassesId",
                  "name" : "DgYjyClassesManageE896",
                  "displayName" : "班次管理"
                },
                "path" : "MomClassesId",
                "originalId" : "90ab525e-ee8d-4788-92a7-d96eea672df9",
                "label" : "momClassesId",
                "code" : "MomClassesId",
                "bindingField" : "momClassesId",
                "bindingPath" : "momClassesId"
              }, {
                "$type" : "ComplexField",
                "name" : "模板id",
                "id" : "2c271987-4028-4933-96a7-22bb62a1fb76",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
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
                    "originalId" : "31444d65-a6b2-4cfc-a69b-b47b2c535140",
                    "label" : "momTemplateId",
                    "code" : "MomTemplateId",
                    "bindingField" : "momTemplateId",
                    "bindingPath" : "momTemplateId.momTemplateId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "主键",
                    "id" : "a1f0211e-f6b4-40b8-94be-dbaef883b505",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTemplateId.MomTemplateId_ID",
                    "originalId" : "a1f0211e-f6b4-40b8-94be-dbaef883b505",
                    "label" : "momTemplateId_ID",
                    "code" : "ID",
                    "bindingField" : "momTemplateId_MomTemplateId_ID",
                    "bindingPath" : "momTemplateId.momTemplateId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "模板名称",
                    "id" : "c1fb29f9-50d2-414a-b463-1aa56f0c29a8",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomTemplateId.MomTemplateId_MomTemplateName",
                    "originalId" : "c1fb29f9-50d2-414a-b463-1aa56f0c29a8",
                    "label" : "momTemplateId_MomTemplateName",
                    "code" : "MomTemplateName",
                    "bindingField" : "momTemplateId_MomTemplateId_MomTemplateName",
                    "bindingPath" : "momTemplateId.momTemplateId_MomTemplateName"
                  } ],
                  "entities" : [ ],
                  "primary" : "momTemplateId",
                  "name" : "DGMOMGLHQYHBJHMB3144",
                  "displayName" : "烘焙计划模板"
                },
                "path" : "MomTemplateId",
                "originalId" : "2c271987-4028-4933-96a7-22bb62a1fb76",
                "label" : "momTemplateId",
                "code" : "MomTemplateId",
                "bindingField" : "momTemplateId",
                "bindingPath" : "momTemplateId"
              } ],
              "entities" : [ {
                "type" : {
                  "$type" : "EntityType",
                  "primary" : "id",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : true,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "id",
                    "bindingPath" : "id",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ID",
                    "originalId" : "656d639c-21c5-4557-940c-e5a8e848fa51",
                    "path" : "ID",
                    "label" : "id",
                    "id" : "656d639c-21c5-4557-940c-e5a8e848fa51",
                    "name" : "主键"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : true,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "code" : "ParentID",
                    "originalId" : "17124719-3a40-4d81-95c8-fdf9c183f542",
                    "path" : "ParentID",
                    "label" : "parentID",
                    "id" : "17124719-3a40-4d81-95c8-fdf9c183f542",
                    "name" : "上级对象主键"
                  }, {
                    "$type" : "ComplexField",
                    "bindingField" : "momInventory",
                    "bindingPath" : "momInventory",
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
                        "name" : "库存明细"
                      }, {
                        "$type" : "SimpleField",
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "require" : false,
                        "readonly" : false,
                        "id" : "401d8a0b-c08c-4d22-a798-87243793787f",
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
                        "originalId" : "401d8a0b-c08c-4d22-a798-87243793787f",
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
                        "id" : "21ddb72e-d53f-4061-9250-c0401ce3a365",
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
                        "originalId" : "21ddb72e-d53f-4061-9250-c0401ce3a365",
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
                        "id" : "ce9d7282-3ff1-4c6c-bdd0-6001cc71f6c5",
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
                        "originalId" : "ce9d7282-3ff1-4c6c-bdd0-6001cc71f6c5",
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
                        "id" : "bd95150d-95ff-41a4-95d1-0d67165c75df",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundId",
                        "label" : "momInventory_MomlnOrOutBoundId",
                        "code" : "MomlnOrOutBoundId",
                        "originalId" : "bd95150d-95ff-41a4-95d1-0d67165c75df",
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
                        "id" : "4ffc69c2-d95c-4136-8230-2fb340ef4247",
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
                        "originalId" : "4ffc69c2-d95c-4136-8230-2fb340ef4247",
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
                        "id" : "c77259ae-1250-4fe3-a6e8-ca30efb6c269",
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
                        "originalId" : "c77259ae-1250-4fe3-a6e8-ca30efb6c269",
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
                        "id" : "67e3e0a5-ed6c-4663-ac9c-5490a7a65801",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                        "label" : "momInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
                        "code" : "MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "67e3e0a5-ed6c-4663-ac9c-5490a7a65801",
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
                        "id" : "c5f3ddcc-d0d4-490b-8da8-7cf64cb70044",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                        "label" : "momInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
                        "code" : "MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "c5f3ddcc-d0d4-490b-8da8-7cf64cb70044",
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
                        "id" : "aa82ac7b-986b-4174-84bf-60f808abbc28",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMark",
                        "label" : "momInventory_MomlnOrOutBoundld_MomMaterialId_MomMark",
                        "code" : "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "aa82ac7b-986b-4174-84bf-60f808abbc28",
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
                        "id" : "61b8ebae-106b-4cb9-9684-ec25a8a6f18c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                        "label" : "momInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
                        "code" : "MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "61b8ebae-106b-4cb9-9684-ec25a8a6f18c",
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
                        "id" : "d576dc4b-a06d-4454-aa67-eb38cd92ba93",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                        "label" : "momInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit",
                        "code" : "MomUnit(MomMaterialId)(MomlnOrOutBoundId)",
                        "originalId" : "d576dc4b-a06d-4454-aa67-eb38cd92ba93",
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
                        "id" : "0a5bb1cb-8cad-43bb-9f72-dd4295b06a82",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId",
                        "label" : "momInventory_MomMaterialId",
                        "code" : "MomMaterialId",
                        "originalId" : "0a5bb1cb-8cad-43bb-9f72-dd4295b06a82",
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
                        "id" : "6fee3bbf-e6b2-4e7e-9d27-6c576a0c1a8e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomMaterialCode",
                        "label" : "momInventory_MomMaterialId_MomMaterialCode",
                        "code" : "MomMaterialCode(MomMaterialId)",
                        "originalId" : "6fee3bbf-e6b2-4e7e-9d27-6c576a0c1a8e",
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
                        "id" : "a53fe9b0-fb2a-4149-8825-ceea3a73fbcd",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomMaterialName",
                        "label" : "momInventory_MomMaterialId_MomMaterialName",
                        "code" : "MomMaterialName(MomMaterialId)",
                        "originalId" : "a53fe9b0-fb2a-4149-8825-ceea3a73fbcd",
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
                        "id" : "ccb38724-283e-462a-ae24-bd7e2684425b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomSpecifications",
                        "label" : "momInventory_MomMaterialId_MomSpecifications",
                        "code" : "MomSpecifications(MomMaterialId)",
                        "originalId" : "ccb38724-283e-462a-ae24-bd7e2684425b",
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
                        "id" : "f43b2815-f6a8-4580-84ee-65a8d738ad70",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomMark",
                        "label" : "momInventory_MomMaterialId_MomMark",
                        "code" : "MomMark(MomMaterialId)",
                        "originalId" : "f43b2815-f6a8-4580-84ee-65a8d738ad70",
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
                        "id" : "ef8ab23b-4ac9-4f7f-8969-6a027e46117f",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomPeriodValidity",
                        "label" : "momInventory_MomMaterialId_MomPeriodValidity",
                        "code" : "MomPeriodValidity(MomMaterialId)",
                        "originalId" : "ef8ab23b-4ac9-4f7f-8969-6a027e46117f",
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
                        "id" : "28ccea2d-9161-484c-a035-a0f7b57ccf73",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomUnit",
                        "label" : "momInventory_MomMaterialId_MomUnit",
                        "code" : "MomUnit(MomMaterialId)",
                        "originalId" : "28ccea2d-9161-484c-a035-a0f7b57ccf73",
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
                        "id" : "0d1437b9-456b-4bc5-8447-4ebffcb51dc6",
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
                        "originalId" : "0d1437b9-456b-4bc5-8447-4ebffcb51dc6",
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
                        "id" : "c4bf341f-d3ca-4bdf-9ed3-c025c49c237b",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomOverdueTime",
                        "label" : "momInventory_MomMaterialId_MomOverdueTime",
                        "code" : "MomOverdueTime(MomMaterialId)",
                        "originalId" : "c4bf341f-d3ca-4bdf-9ed3-c025c49c237b",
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
                        "id" : "37688258-2c01-4a1e-b11d-c3843237645e",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomJobNumber",
                        "label" : "momInventory_MomMaterialId_MomJobNumber",
                        "code" : "MomJobNumber(MomMaterialId)",
                        "originalId" : "37688258-2c01-4a1e-b11d-c3843237645e",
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
                        "id" : "0af075bc-bd72-4f9a-aa5a-8fa05a2694c7",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomInspectionCode",
                        "label" : "momInventory_MomMaterialId_MomInspectionCode",
                        "code" : "MomInspectionCode(MomMaterialId)",
                        "originalId" : "0af075bc-bd72-4f9a-aa5a-8fa05a2694c7",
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
                        "id" : "022f3e43-d4f6-421e-b232-a2e8df375106",
                        "type" : {
                          "$type" : "DateTimeType",
                          "name" : "DateTime",
                          "displayName" : "日期时间"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomDistributionTime",
                        "label" : "momInventory_MomMaterialId_MomDistributionTime",
                        "code" : "MomDistributionTime(MomMaterialId)",
                        "originalId" : "022f3e43-d4f6-421e-b232-a2e8df375106",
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
                        "id" : "1bcdb2ff-249e-43b9-a18a-be809f41e0ed",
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
                        "originalId" : "1bcdb2ff-249e-43b9-a18a-be809f41e0ed",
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
                        "id" : "5e778d8a-3355-4e4d-a29e-ea865f7f978f",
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
                        "originalId" : "5e778d8a-3355-4e4d-a29e-ea865f7f978f",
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
                        "id" : "2fde85d9-8702-418a-83af-47ce77b9d996",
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
                        "originalId" : "2fde85d9-8702-418a-83af-47ce77b9d996",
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
                        "id" : "3716e57f-8128-4d01-9dd1-aa553e61f4c6",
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
                        "originalId" : "3716e57f-8128-4d01-9dd1-aa553e61f4c6",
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
                        "id" : "c370daa1-7e05-4f24-b6ce-161bc65538e0",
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
                        "originalId" : "c370daa1-7e05-4f24-b6ce-161bc65538e0",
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
                        "id" : "2226c693-89ca-446a-b896-23f9df1c09f6",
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
                        "originalId" : "2226c693-89ca-446a-b896-23f9df1c09f6",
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
                        "id" : "8661faf0-9617-4831-b01c-6fe86e4dbad4",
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
                        "originalId" : "8661faf0-9617-4831-b01c-6fe86e4dbad4",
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
                        "id" : "5c25fd3b-08a1-4b8c-99e4-66be6f9ebbf4",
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
                        "originalId" : "5c25fd3b-08a1-4b8c-99e4-66be6f9ebbf4",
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
                        "id" : "f1195df1-903a-4d12-9851-6d242bd2d43c",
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
                        "originalId" : "f1195df1-903a-4d12-9851-6d242bd2d43c",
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
                        "id" : "b55f6cfa-b7df-4e26-9320-125b93bc1019",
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
                        "originalId" : "b55f6cfa-b7df-4e26-9320-125b93bc1019",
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
                        "id" : "24b66858-f609-4f04-8b3e-06b30ac8cecc",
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
                        "originalId" : "24b66858-f609-4f04-8b3e-06b30ac8cecc",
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
                        "id" : "3b8bf642-210f-4804-aedd-54f7a3873a1f",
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
                        "originalId" : "3b8bf642-210f-4804-aedd-54f7a3873a1f",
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
                        "id" : "72f6abb9-d930-4eb9-87fe-79e9904233f1",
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
                        "originalId" : "72f6abb9-d930-4eb9-87fe-79e9904233f1",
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
                        "id" : "16b5db89-0efe-49d3-a5e3-aa2dc582f7b8",
                        "type" : {
                          "$type" : "TextType",
                          "length" : 0,
                          "name" : "Text",
                          "displayName" : "文本"
                        },
                        "path" : "MomInventory.MomInventory_MomMaterialId_MomNotes",
                        "label" : "momInventory_MomMaterialId_MomNotes",
                        "code" : "MomNotes(MomMaterialId)",
                        "originalId" : "16b5db89-0efe-49d3-a5e3-aa2dc582f7b8",
                        "bindingPath" : "momInventory.momInventory_MomMaterialId_MomNotes",
                        "bindingField" : "momInventory_MomInventory_MomMaterialId_MomNotes"
                      } ],
                      "entities" : [ ],
                      "displayName" : "库存明细",
                      "name" : "DGMOMGLLJJCKGLKCMX7cb9"
                    },
                    "code" : "MomInventory",
                    "originalId" : "87045c00-0a10-41ba-976e-a0dc42a4cb03",
                    "path" : "MomInventory",
                    "label" : "momInventory",
                    "id" : "87045c00-0a10-41ba-976e-a0dc42a4cb03",
                    "name" : "库存明细"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "MultiTextBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momNotes",
                    "bindingPath" : "momNotes",
                    "type" : {
                      "$type" : "TextType",
                      "displayName" : "文本",
                      "length" : 0,
                      "name" : "Text"
                    },
                    "code" : "MomNotes",
                    "originalId" : "f74c7a92-7b53-45c8-8a90-619471fd1f5f",
                    "path" : "MomNotes",
                    "label" : "momNotes",
                    "id" : "f74c7a92-7b53-45c8-8a90-619471fd1f5f",
                    "name" : "备注"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "require" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "defaultValue" : "",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState",
                    "type" : {
                      "$type" : "BooleanType",
                      "displayName" : "布尔",
                      "name" : "Boolean"
                    },
                    "code" : "MomDataState",
                    "originalId" : "67fc5809-2362-42f8-8769-96335bbb0ebe",
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "id" : "67fc5809-2362-42f8-8769-96335bbb0ebe",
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
                    "originalId" : "bfbff178-52a5-4a70-9fc7-843b72e98d11",
                    "path" : "MomNumber",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "precision" : 2,
                      "length" : 18,
                      "name" : "Number"
                    },
                    "id" : "bfbff178-52a5-4a70-9fc7-843b72e98d11",
                    "bindingField" : "momNumber",
                    "bindingPath" : "momNumber",
                    "code" : "MomNumber",
                    "name" : "数量"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "物料ID",
                    "id" : "4e7037e3-48fd-4ac0-ab69-e775210aa1e5",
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
                        "id" : "d6f47329-6675-46c3-9370-b64cde2b0e9b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_ID",
                        "code" : "ID",
                        "originalId" : "d6f47329-6675-46c3-9370-b64cde2b0e9b",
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
                        "id" : "2a7f28c1-6533-42f5-99e4-261bac2a211c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_MomMaterialCode",
                        "code" : "MomMaterialCode",
                        "originalId" : "2a7f28c1-6533-42f5-99e4-261bac2a211c",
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
                        "id" : "064b5b46-6cda-41dd-9fbb-1a11355b4a20",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_MomMaterialName",
                        "code" : "MomMaterialName",
                        "originalId" : "064b5b46-6cda-41dd-9fbb-1a11355b4a20",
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
                        "id" : "270eebf1-ad66-42b7-b5f9-47374803569b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_MomMark",
                        "code" : "MomMark",
                        "originalId" : "270eebf1-ad66-42b7-b5f9-47374803569b",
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
                        "id" : "5fb6bcae-6f31-4c84-950b-9b6752a6586d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_MomSpecifications",
                        "code" : "MomSpecifications",
                        "originalId" : "5fb6bcae-6f31-4c84-950b-9b6752a6586d",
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
                        "id" : "23282024-cd8d-41d0-b1f1-29be20f9f73c",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomMaterialID.MomMaterialID_MomUnit",
                        "code" : "MomUnit",
                        "originalId" : "23282024-cd8d-41d0-b1f1-29be20f9f73c",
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
                    "originalId" : "4e7037e3-48fd-4ac0-ab69-e775210aa1e5",
                    "label" : "momMaterialID",
                    "bindingField" : "momMaterialID",
                    "bindingPath" : "momMaterialID"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "name" : "可用库存",
                    "id" : "5bfc32f1-c690-4c3c-94b9-b1a6530d3c93",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomAvailableStock",
                    "code" : "MomAvailableStock",
                    "originalId" : "5bfc32f1-c690-4c3c-94b9-b1a6530d3c93",
                    "label" : "momAvailableStock",
                    "bindingField" : "momAvailableStock",
                    "bindingPath" : "momAvailableStock"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "生产管理id",
                    "id" : "fe05595a-d525-4361-bb0b-74e133a58e89",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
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
                        "originalId" : "d2b0634d-3fa9-4891-a4f1-606bf0785379",
                        "label" : "momProductionOrderId",
                        "code" : "MomProductionOrderId",
                        "bindingField" : "momProductionOrderId",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "1a874bf5-69c4-48d9-a36e-b000cd7dc6ca",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_ID",
                        "originalId" : "1a874bf5-69c4-48d9-a36e-b000cd7dc6ca",
                        "label" : "momProductionOrderId_ID",
                        "code" : "ID",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_ID",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "工号",
                        "id" : "0dad3cc4-5d4b-4ce3-bbe9-17e3cadce92d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_momJobNumber",
                        "originalId" : "0dad3cc4-5d4b-4ce3-bbe9-17e3cadce92d",
                        "label" : "momProductionOrderId_momJobNumber",
                        "code" : "momJobNumber",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_momJobNumber"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "部件图号",
                        "id" : "b16fe1be-8f9f-410a-8798-ca865a6aed18",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber",
                        "originalId" : "b16fe1be-8f9f-410a-8798-ca865a6aed18",
                        "label" : "momProductionOrderId_momPartsDrawingNumber",
                        "code" : "momPartsDrawingNumber",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_momPartsDrawingNumber"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "multiLanguage" : false,
                        "require" : false,
                        "name" : "部件名称",
                        "id" : "c9b0d625-a801-44ae-b6e8-8ba396bf0bf8",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 255,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingName",
                        "originalId" : "c9b0d625-a801-44ae-b6e8-8ba396bf0bf8",
                        "label" : "momProductionOrderId_momPartsDrawingName",
                        "code" : "momPartsDrawingName",
                        "bindingField" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingName",
                        "bindingPath" : "momProductionOrderId.momProductionOrderId_momPartsDrawingName"
                      } ],
                      "entities" : [ ],
                      "primary" : "momProductionOrderId",
                      "name" : "DGMOMGLCLFSCGLD2b0",
                      "displayName" : "生产管理"
                    },
                    "path" : "MomProductionOrderId",
                    "originalId" : "fe05595a-d525-4361-bb0b-74e133a58e89",
                    "label" : "momProductionOrderId",
                    "code" : "MomProductionOrderId",
                    "bindingField" : "momProductionOrderId",
                    "bindingPath" : "momProductionOrderId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "已烘焙库存",
                    "id" : "3e2c8f6d-9610-4fdb-a4d1-e1e242f7ecfa",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBakedInventory",
                    "originalId" : "3e2c8f6d-9610-4fdb-a4d1-e1e242f7ecfa",
                    "label" : "momBakedInventory",
                    "code" : "MomBakedInventory",
                    "bindingField" : "momBakedInventory",
                    "bindingPath" : "momBakedInventory"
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
                    "id" : "72c1857f-5021-49f3-8dc2-242f1abf52e5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 200,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomBy",
                    "label" : "momBy",
                    "originalId" : "72c1857f-5021-49f3-8dc2-242f1abf52e5",
                    "bindingPath" : "momBy",
                    "bindingField" : "momBy",
                    "code" : "MomBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "净需求量",
                    "id" : "745cff48-efff-4d9f-957e-8a6e97b638c1",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomNetRequirement",
                    "bindingPath" : "momNetRequirement",
                    "bindingField" : "momNetRequirement",
                    "code" : "MomNetRequirement",
                    "label" : "momNetRequirement",
                    "originalId" : "745cff48-efff-4d9f-957e-8a6e97b638c1"
                  }, {
                    "$type" : "SimpleField",
                    "readonly" : false,
                    "defaultValue" : "",
                    "require" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "code" : "DedicatedQuantity",
                    "bindingField" : "dedicatedQuantity",
                    "bindingPath" : "dedicatedQuantity",
                    "name" : "专用料数量",
                    "id" : "ff00d37d-1de3-47e2-9738-dd3079abddf4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "DedicatedQuantity",
                    "label" : "dedicatedQuantity",
                    "originalId" : "ff00d37d-1de3-47e2-9738-dd3079abddf4"
                  } ],
                  "entities" : [ ],
                  "displayName" : "烘焙计划明细",
                  "name" : "DGMOMGLHQYHBJHMX"
                },
                "code" : "DGMOMGLHQYHBJHMX",
                "label" : "dgmomglhqyhbjhmxs",
                "id" : "6b06c7a9-1cf3-47f4-ba72-4cc943706981",
                "name" : "烘焙计划明细"
              } ],
              "displayName" : "烘焙计划",
              "name" : "DGMOMGLHQYHBJH"
            },
            "code" : "DGMOMGLHQYHBJH",
            "label" : "dgmomglhqyhbjhs",
            "id" : "3f15e609-e4ad-4b7c-a033-7f5292c4d0af",
            "name" : "烘焙计划"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "id" : "3deb1230-bf8d-40e2-82c2-149b7284ca3a",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/bakingPlanWH_frm",
          "variables" : [ {
            "$type" : "SimpleField",
            "multiLanguage" : false,
            "defaultValue" : "",
            "editor" : {
              "$type" : "TextBox"
            },
            "readonly" : false,
            "require" : false,
            "name" : "仓库id",
            "id" : "5f2087da-ce1c-44d3-b971-ec2cec4e4941",
            "type" : {
              "$type" : "StringType",
              "length" : 360,
              "name" : "String",
              "displayName" : "字符串"
            },
            "path" : "storid",
            "originalId" : "5f2087da-ce1c-44d3-b971-ec2cec4e4941",
            "code" : "storid",
            "label" : "storid",
            "bindingField" : "storid",
            "bindingPath" : "storid"
          }, {
            "$type" : "SimpleField",
            "multiLanguage" : false,
            "defaultValue" : "",
            "editor" : {
              "$type" : "TextBox"
            },
            "readonly" : false,
            "require" : false,
            "name" : "烘焙模板id",
            "id" : "5b8f8878-0585-4eb1-8b6d-ee363fd2e671",
            "type" : {
              "$type" : "StringType",
              "length" : 360,
              "name" : "String",
              "displayName" : "字符串"
            },
            "path" : "templateid",
            "originalId" : "5b8f8878-0585-4eb1-8b6d-ee363fd2e671",
            "code" : "templateid",
            "label" : "templateid",
            "bindingField" : "templateid",
            "bindingPath" : "templateid"
          }, {
            "$type" : "SimpleField",
            "multiLanguage" : false,
            "defaultValue" : "",
            "editor" : {
              "$type" : "TextBox"
            },
            "readonly" : false,
            "require" : false,
            "name" : "提报人id",
            "id" : "6efa3f3a-7180-4651-bd20-bf41f1c56634",
            "type" : {
              "$type" : "StringType",
              "length" : 360,
              "name" : "String",
              "displayName" : "字符串"
            },
            "path" : "userid",
            "originalId" : "6efa3f3a-7180-4651-bd20-bf41f1c56634",
            "code" : "userid",
            "label" : "userid",
            "bindingField" : "userid",
            "bindingPath" : "userid"
          } ],
          "name" : "烘焙计划新增_frm"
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
          "stateMachine" : "bakingPlanWH_state_machine",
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
            "id" : "dd2f5cb0-22a4-4303-8b85-7f0a295bb9bf",
            "code" : "buttonClick",
            "name" : "保存点击事件",
            "params" : [ ],
            "handlerName" : "buttonClick",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1ec133ca-dc89-4528-9e87-ad066e1e02a9",
            "code" : "LoadAndAddNew1",
            "name" : "自定义新增1",
            "params" : [ {
              "name" : "execute_命令名称",
              "shownName" : "execute_命令名称",
              "value" : "LoadAndAdd1",
              "defaultValue" : null
            }, {
              "name" : "execute_框架id",
              "shownName" : "execute_框架id",
              "value" : "root-component",
              "defaultValue" : null
            } ],
            "handlerName" : "LoadAndAddNew",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "1d3a26ea-eeaa-4864-bbae-bce2dd81cd1d",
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
            "id" : "b19ddc90-5756-4c0c-81d8-4334fb85525e",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "891d4da1-c89c-4ac6-a579-1c98dfb16e02",
            "code" : "AddBtnCmd1",
            "name" : "新增命令1",
            "params" : [ {
              "name" : "execute_命令名称",
              "shownName" : "execute_命令名称",
              "value" : "LoadAndAdd1",
              "defaultValue" : null
            }, {
              "name" : "execute_框架id",
              "shownName" : "execute_框架id",
              "value" : "root-component",
              "defaultValue" : null
            }, {
              "name" : "momTeamGroupMomTeamGroupMomTeamNameLookupPicking_returnValue",
              "shownName" : "momTeamGroupMomTeamGroupMomTeamNameLookupPicking_returnValue",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "AddBtnCmd",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "5bddc1e1-44dd-4e9e-a06d-c1026ed8b09f",
            "code" : "dgmomglhqyhbjhmxcomponentviewmodelRemoveRows1",
            "name" : "删除多行数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/dgmomglhqyhbjhmx-component/ids}",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandName",
              "shownName" : "删除后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{dgmomglhqyhbjhmx-component}",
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
            "id" : "69015894-2620-4b69-99ae-376629601352",
            "code" : "dgmomglhqyhbjhmxcomponentviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"1000\"}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_5530",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "",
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
            "id" : "eeb3b09d-4eef-45f4-be7e-a63ee92caf67",
            "code" : "rootviewmodelhqyhelpAdd1",
            "name" : "班组帮助前新增hqy1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "hqyhelpAdd",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "b66b42fb-1e09-413d-a65c-c7f1279f1580",
            "code" : "rootviewmodelmyedit1",
            "name" : "烘焙状态下不许编辑1",
            "params" : [ {
              "name" : "momBakingStatus",
              "shownName" : "momBakingStatus",
              "value" : "{DATA~/#{basic-form-component}/momBakingStatus}",
              "defaultValue" : null
            } ],
            "handlerName" : "myedit",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "d887d807-fea3-4269-b7c4-21db2ddf8d36",
            "code" : "rootviewmodelmyaddhqy1",
            "name" : "自定义新增hqy1",
            "params" : [ {
              "name" : "action",
              "shownName" : "迁移动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "myaddhqy",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "2a656279-89c5-43f0-8001-cc86a72c1fc1",
            "code" : "rootviewmodelmyloadstore1",
            "name" : "自定义初始化仓库1",
            "params" : [ ],
            "handlerName" : "myloadstore",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "0412bc61-8ac4-4fba-9c9e-d7065101554e",
            "code" : "rootviewmodeltoolBarItemClick1",
            "name" : "自定义保存点击事件1",
            "params" : [ {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "a",
              "shownName" : "a",
              "value" : "{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup}",
              "defaultValue" : null
            }, {
              "name" : "b",
              "shownName" : "b",
              "value" : "{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup_ID}",
              "defaultValue" : null
            }, {
              "name" : "c",
              "shownName" : "c",
              "value" : "{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup_MomTeamName}",
              "defaultValue" : null
            } ],
            "handlerName" : "toolBarItemClick",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "6255bc3e-e478-46dd-ad0b-ec128603c221",
            "code" : "rootviewmodelLoadDataInit1",
            "name" : "初始化加载数据1",
            "params" : [ ],
            "handlerName" : "LoadDataInit",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "f3c6c765-d129-443b-bc51-ec0207872e8d",
            "code" : "rootviewmodeljsseldata1",
            "name" : "接收数据1",
            "params" : [ ],
            "handlerName" : "jsseldata",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "dbf6100c-ad33-485d-9dbe-6599c1f1331e",
            "code" : "rootSubmitWithBizDefKey1",
            "name" : "提交审批1",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "action",
              "shownName" : "迁移动作（可选）",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "submitWithBizDefKey",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true
          }, {
            "id" : "efb5e64f-e923-402b-91df-a2e6cf27d7bf",
            "code" : "rootviewmodelsubmitWithBizDefKey1",
            "name" : "提交审批1",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "d5ae5107-5d21-4458-937e-f37c9707ab4b",
              "defaultValue" : null
            }, {
              "name" : "action",
              "shownName" : "迁移动作（可选）",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "submitWithBizDefKey",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "60881a7b-bf33-4b53-baf8-fb3891ef654b",
            "code" : "rootviewmodelcancelSubmitWithDataId1",
            "name" : "取消提交1",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "d5ae5107-5d21-4458-937e-f37c9707ab4b",
              "defaultValue" : null
            }, {
              "name" : "action",
              "shownName" : "迁移动作（可选）",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "cancelSubmitWithDataId",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "c2b1603a-7e02-420f-b31d-c14595c4ca14",
            "code" : "toolBarItemClick2",
            "name" : "按钮点击事件2",
            "params" : [ ],
            "handlerName" : "toolBarItemClick2",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "878192e8-664b-4fdb-9b7a-0c32de11e083",
            "code" : "rootComponentAfterViewInit1",
            "name" : "表格组件视图初始化后事件1",
            "params" : [ {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "{DATA~/#{root-component}/momWareHouse/momWareHouse}",
              "defaultValue" : null
            } ],
            "handlerName" : "componentAfterViewInit",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false
          }, {
            "id" : "f2ad9309-1970-4538-a21c-0e3f3856e2ff",
            "code" : "toolBarItemClick3",
            "name" : "按钮点击事件3",
            "params" : [ ],
            "handlerName" : "toolBarItemClick3",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : true
          } ],
          "states" : [ {
            "id" : "a801ff80-1fad-43ac-8762-2cd27d120f6d",
            "code" : "jsseldata",
            "name" : "接收数据",
            "type" : "Array",
            "category" : "locale"
          }, {
            "id" : "5f2087da-ce1c-44d3-b971-ec2cec4e4941",
            "code" : "storid",
            "name" : "仓库id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "5b8f8878-0585-4eb1-8b6d-ee363fd2e671",
            "code" : "templateid",
            "name" : "烘焙模板id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          }, {
            "id" : "6efa3f3a-7180-4651-bd20-bf41f1c56634",
            "code" : "userid",
            "name" : "提报人id",
            "defaultValue" : "",
            "type" : "String",
            "category" : "remote"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "烘焙计划",
          "fields" : [ {
            "type" : "Form",
            "id" : "aeab7bcc-b46d-452c-9ecb-a1d885962d90",
            "fieldName" : "momCode",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : false,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "1e0cd6f0-b28c-420d-bb41-504bb87ca4cc",
            "fieldName" : "momTeamGroup_MomTeamGroup_MomTeamName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJH.momTeamGroup_MomTeamGroup_MomTeamName",
                  "displayName" : "班组帮助hqy",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momTeamName",
                "displayType" : "List",
                "mapFields" : "{'id':'momTeamGroup.momTeamGroup,momTeamGroup.momTeamGroup_ID','momTeamName':'momTeamGroup.momTeamGroup_MomTeamName'}",
                "helpId" : "012e4902-252b-4b36-b273-b2958b514906"
              },
              "name" : "班组名称",
              "require" : false,
              "readonly" : false
            },
            "valueChanging" : null,
            "valueChanged" : null
          }, {
            "type" : "Form",
            "id" : "762361fe-003f-4f9c-98ea-6e0c4aba5c02",
            "fieldName" : "momTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "format" : "yyyy-MM-dd"
              }
            }
          }, {
            "type" : "Form",
            "id" : "0d03ab8c-5cdd-4a5e-bedd-5fd094819851",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "55c2e024-32f5-4d88-bf09-a3b2af7e2b94",
            "fieldName" : "momEmployeeID_MomEmployeeID_Name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJH.momEmployeeID_MomEmployeeID_Name",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "name",
                "displayType" : "List",
                "mapFields" : "{'id':'momEmployeeID.momEmployeeID,momEmployeeID.momEmployeeID_ID','name':'momEmployeeID.momEmployeeID_Name','code':'momEmployeeID.momEmployeeID_Code'}",
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009"
              },
              "name" : "提报人",
              "require" : true,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "4669f41f-1d5f-4f19-a4ee-3cb0bb4cc118",
            "fieldName" : "momWareHouse_MomWareHouse_MomWarehouseName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : "momWareHouseMomWareHouseMomWarehouseNameFieldValueChanged",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJH.momWareHouse_MomWareHouse_MomWarehouseName",
                  "displayName" : "仓库帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momWarehouseName",
                "displayType" : "List",
                "mapFields" : "{'id':'momWareHouse.momWareHouse,momWareHouse.momWareHouse_ID','momWarehouseName':'momWareHouse.momWareHouse_MomWarehouseName'}",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33"
              },
              "name" : "仓库名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "75b1c2ea-ed99-4ec2-bd87-524ac9bd8def",
            "fieldName" : "momBakingStatus",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : {
              "editor" : {
                "$type" : "RadioGroup"
              },
              "name" : "烘焙状态",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "7311d3b0-3d3d-4ead-b4cd-db89353ca8e1",
            "fieldName" : "momClassesId_MomClassesId_MomClassesName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJH.momClassesId_MomClassesId_MomClassesName",
                  "displayName" : "班次管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momClassesName",
                "displayType" : "List",
                "mapFields" : "{'id':'momClassesId.momClassesId','momClassesName':'momClassesId.momClassesId_MomClassesName'}",
                "helpId" : "3d80c117-d4aa-4258-960e-a0fb94c547dd"
              },
              "name" : "班次名称",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "c1fb29f9-50d2-414a-b463-1aa56f0c29a8",
            "fieldName" : "momTemplateId_MomTemplateId_MomTemplateName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : "momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJH.momTemplateId_MomTemplateId_MomTemplateName",
                  "displayName" : "烘焙模板名称",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momTemplateName",
                "displayType" : "List",
                "mapFields" : "{'id':'momTemplateId.momTemplateId','momTemplateName':'momTemplateId.momTemplateId_MomTemplateName'}",
                "helpId" : "4f37251d-4972-489f-a05e-5d1ba34388b2"
              },
              "name" : "模板名称",
              "require" : false,
              "readonly" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "5b3af65f-0382-4cc9-98d5-670864f858ee",
            "code" : "basicformviewmodelnewaddtime1",
            "name" : "单据时间默认值1",
            "params" : [ ],
            "handlerName" : "newaddtime",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "386bc930-da82-425c-8a60-388e68dbe04f",
            "code" : "momTeamGroupMomTeamGroupMomTeamNameLookupPicking",
            "name" : "班组名称帮助前事件",
            "params" : [ ],
            "handlerName" : "momTeamGroupMomTeamGroupMomTeamNameLookupPicking",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "405d9276-012f-411d-81cb-88abf993aeca",
            "code" : "momTemplateIdMomTemplateIdMomTemplateNameBeforeShow",
            "name" : "模板名称面板显示前事件",
            "params" : [ {
              "name" : "storid",
              "shownName" : "storid",
              "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}",
              "defaultValue" : null
            } ],
            "handlerName" : "momTemplateIdMomTemplateIdMomTemplateNameBeforeShow",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "482308d3-4e5f-4570-bfae-4326d7f67e1f",
            "code" : "momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged",
            "name" : "模板名称绑定字段值变化后事件",
            "params" : [ {
              "name" : "storid",
              "shownName" : "storid",
              "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}",
              "defaultValue" : null
            }, {
              "name" : "templatenameid",
              "shownName" : "templatenameid",
              "value" : "{DATA~/#{basic-form-component}/momTemplateId/momTemplateId}",
              "defaultValue" : null
            }, {
              "name" : "mainid",
              "shownName" : "mainid",
              "value" : "{DATA~/#{root-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "50446510-aeaf-4858-aabb-76762f7f63bc",
            "code" : "momWareHouseMomWareHouseMomWarehouseNameFieldValueChanged",
            "name" : "仓库名称绑定字段值变化后事件",
            "params" : [ ],
            "handlerName" : "momWareHouseMomWareHouseMomWarehouseNameFieldValueChanged",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          }, {
            "id" : "b5a5fd42-af35-4191-bc42-0d1da37c867e",
            "code" : "momWareHouseMomWareHouseMomWarehouseNameBeforeShow",
            "name" : "仓库名称面板显示前事件",
            "params" : [ {
              "name" : "loaduserid",
              "shownName" : "loaduserid",
              "value" : "{DATA~/#{basic-form-component}/momEmployeeID/momEmployeeID}"
            } ],
            "handlerName" : "momWareHouseMomWareHouseMomWarehouseNameBeforeShow",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "basic-form-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "dgmomglhqyhbjhmx-component-viewmodel",
          "code" : "dgmomglhqyhbjhmx-component-viewmodel",
          "name" : "烘焙计划明细",
          "fields" : [ {
            "type" : "Form",
            "id" : "f74c7a92-7b53-45c8-8a90-619471fd1f5f",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "type" : {
                "length" : 999
              }
            }
          }, {
            "type" : "Form",
            "id" : "bfbff178-52a5-4a70-9fc7-843b72e98d11",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : "momNumberFieldValueChanged",
            "updateOn" : "blur",
            "fieldSchema" : {
              "require" : true,
              "editor" : {
                "minValue" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "270eebf1-ad66-42b7-b5f9-47374803569b",
            "fieldName" : "momMaterialID_MomMaterialID_MomMark",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "5fb6bcae-6f31-4c84-950b-9b6752a6586d",
            "fieldName" : "momMaterialID_MomMaterialID_MomSpecifications",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "064b5b46-6cda-41dd-9fbb-1a11355b4a20",
            "fieldName" : "momMaterialID_MomMaterialID_MomMaterialName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "TextBox"
              },
              "name" : "物料名称",
              "require" : true,
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "2a7f28c1-6533-42f5-99e4-261bac2a211c",
            "fieldName" : "momMaterialID_MomMaterialID_MomMaterialCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : "dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJHMX.momMaterialID_MomMaterialID_MomMaterialCode",
                  "displayName" : "基础数据物料帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "momMark",
                "textField" : "momMaterialCode",
                "displayType" : "List",
                "mapFields" : "{'id':'momMaterialID.momMaterialID,momMaterialID.momMaterialID_ID','momMaterialCode':'momMaterialID.momMaterialID_MomMaterialCode','momMaterialName':'momMaterialID.momMaterialID_MomMaterialName','momMark':'momMaterialID.momMaterialID_MomMark','momSpecifications':'momMaterialID.momMaterialID_MomSpecifications','momUnit':'momMaterialID.momMaterialID_MomUnit','momPeriodValidity':'momInventory.momInventory_MomMaterialId_MomPeriodValidity'}",
                "helpId" : "9344c9b1-0703-46f2-819a-0a409c74415d"
              },
              "name" : "物料编码",
              "require" : true,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "23282024-cd8d-41d0-b1f1-29be20f9f73c",
            "fieldName" : "momMaterialID_MomMaterialID_MomUnit",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "5bfc32f1-c690-4c3c-94b9-b1a6530d3c93",
            "fieldName" : "momAvailableStock",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true,
              "type" : {
                "precision" : 0
              },
              "name" : "通用料数量"
            }
          }, {
            "type" : "Form",
            "id" : "0dad3cc4-5d4b-4ce3-bbe9-17e3cadce92d",
            "fieldName" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : null,
            "valueChanged" : "dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "$type" : "LookupEdit",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJHMX.momProductionOrderId_MomProductionOrderId_momJobNumber",
                  "displayName" : "生产管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "valueField" : "id",
                "textField" : "momJobNumber",
                "displayType" : "List",
                "mapFields" : "{'id':'momProductionOrderId.momProductionOrderId','momJobNumber':'momProductionOrderId.momProductionOrderId_momJobNumber','momPartsDrawingNumber':'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber'}",
                "helpId" : "60d8b3c4-b852-4de3-bdfc-c43a4001b8df"
              },
              "name" : "工号",
              "require" : false,
              "readonly" : false
            }
          }, {
            "type" : "Form",
            "id" : "b16fe1be-8f9f-410a-8798-ca865a6aed18",
            "fieldName" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "3e2c8f6d-9610-4fdb-a4d1-e1e242f7ecfa",
            "fieldName" : "momBakedInventory",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true,
              "name" : "已烘焙库存"
            }
          }, {
            "type" : "Form",
            "id" : "745cff48-efff-4d9f-957e-8a6e97b638c1",
            "fieldName" : "momNetRequirement",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "type" : {
                "length" : 18
              },
              "editor" : {
                "minValue" : 0
              },
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "ff00d37d-1de3-47e2-9738-dd3079abddf4",
            "fieldName" : "dedicatedQuantity",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomglhqyhbjhmxs",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "df826fdb-9932-4b71-b47e-ecedaf466257",
            "code" : "dgmomglhqyhbjhmxAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "76ea6e2b-c314-4937-b7b6-2ee01f3b5587",
            "code" : "dgmomglhqyhbjhmxRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "e667122c-144c-4eb5-aad1-a40c12e3a80f",
            "code" : "dgmomglhqyhbjhmxcomponentviewmodelbatchDelete1",
            "name" : "批量删除子表数据1",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除子表数据的标识集合",
              "value" : "{UISTATE~/#{dgmomglhqyhbjhmx-component}/ids}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "batchDelete",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "47a363bf-d26d-4b91-a6c0-024a9782e24a",
            "code" : "rootviewmodelRemoveItem1",
            "name" : "删除一条子表数据1",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/id}",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "删除成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "8261cc8a-2bc1-4f5b-9b37-7f47c5830c85",
            "code" : "momMaterialIDMomMaterialIDMomMaterialNameOnHidden",
            "name" : "物料名称面板关闭事件",
            "params" : [ {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "{DATA~/#{root-component}/momWareHouse/momWareHouse}",
              "defaultValue" : null
            }, {
              "name" : "wlid",
              "shownName" : "wlid",
              "value" : "{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momMaterialID/momMaterialID}",
              "defaultValue" : null
            }, {
              "name" : "childId",
              "shownName" : "childId",
              "value" : "{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "momMaterialIDMomMaterialIDMomMaterialNameOnHidden",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglhqyhbjhmx-component"
          }, {
            "id" : "c61f4d50-af40-4ed0-b81c-2e11629fbc0b",
            "code" : "componentAfterViewInit",
            "name" : "组件视图初始化后事件",
            "params" : [ {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "componentAfterViewInit",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglhqyhbjhmx-component"
          }, {
            "id" : "aa9159c9-3b84-4c93-860b-c2b1c350cd29",
            "code" : "dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit1",
            "name" : "表格组件视图初始化后事件1",
            "params" : [ {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}",
              "defaultValue" : null
            } ],
            "handlerName" : "componentAfterViewInit",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglhqyhbjhmx-component"
          }, {
            "id" : "47bdc039-2f78-44dd-b119-2f568fa15496",
            "code" : "dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2",
            "name" : "表格组件视图初始化后事件2",
            "params" : [ {
              "name" : "ckid",
              "shownName" : "ckid",
              "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}",
              "defaultValue" : null
            } ],
            "handlerName" : "componentAfterViewInit",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglhqyhbjhmx-component"
          }, {
            "id" : "6cd1962c-8a4a-4e03-81ed-7d9bc88d6bf3",
            "code" : "momNumberFieldValueChanged",
            "name" : "数量绑定字段值变化后事件",
            "params" : [ {
              "name" : "num",
              "shownName" : "num",
              "value" : "{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momNumber}",
              "defaultValue" : null
            }, {
              "name" : "hbkc",
              "shownName" : "hbkc",
              "value" : "{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momBakedInventory}",
              "defaultValue" : null
            } ],
            "handlerName" : "momNumberFieldValueChanged",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglhqyhbjhmx-component"
          }, {
            "id" : "633348ff-66ca-4da6-9576-cfe8f9321249",
            "code" : "dgmomglhqyhbjhmxcomponentviewmodelsontablenumclick1",
            "name" : "子表数量打开弹窗1",
            "params" : [ ],
            "handlerName" : "sontablenumclick",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "924efe42-60ab-42f5-964f-9f3e2175b79d",
            "code" : "dgmomglhqyhbjhmxcomponentviewmodelopenDialog2",
            "name" : "弹出窗口2",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"cancelChanges\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_7797",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"ckid\":\"{DATA~/#{root-component}/momWareHouse/momWareHouse}\",\"wlid\":\"{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momMaterialID/momMaterialID}\",\"action\":\"View1\",\"gh\":\"{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momProductionOrderId/momProductionOrderId_momJobNumber}\",\"bjth\":\"{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momProductionOrderId/momProductionOrderId_momPartsDrawingNumber}\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "45e67003-78dc-472f-b367-80a826002c68",
            "code" : "momProductionOrderIdMomProductionOrderIdmomJobNumberClear",
            "name" : "工号清除事件",
            "params" : [ ],
            "handlerName" : "momProductionOrderIdMomProductionOrderIdmomJobNumberClear",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglhqyhbjhmx-component"
          }, {
            "id" : "d8b12ab5-a36f-4d8c-93a1-4ff7b7ff2765",
            "code" : "momMaterialIDMomMaterialIDMomMaterialCodeFieldValueChanging",
            "name" : "物料编码绑定字段值变化前事件",
            "params" : [ {
              "name" : "ckId",
              "shownName" : "ckId",
              "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}"
            } ],
            "handlerName" : "momMaterialIDMomMaterialIDMomMaterialCodeFieldValueChanging",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "isInvalid" : true,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglhqyhbjhmx-component"
          }, {
            "id" : "315c1c21-7d3e-4ed4-a4de-eed9f66bd2e6",
            "code" : "momMaterialIDMomMaterialIDMomMaterialCodeOnShown",
            "name" : "物料编码面板打开事件",
            "params" : [ {
              "name" : "ckId",
              "shownName" : "ckId",
              "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}",
              "defaultValue" : null
            } ],
            "handlerName" : "momMaterialIDMomMaterialIDMomMaterialCodeOnShown",
            "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "dgmomglhqyhbjhmx-component"
          } ],
          "serviceRefs" : [ ],
          "enableValidation" : true,
          "allowEmpty" : false,
          "pagination" : {
            "enable" : false
          }
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "viewModel" : "root-viewmodel",
          "componentType" : "Frame",
          "onInit" : "rootviewmodelLoadDataInit1",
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
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'烘焙计划新增'}}</h4>"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "draggable" : false,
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
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "text" : "编辑",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "visible" : false,
                    "click" : "rootviewmodelmyedit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true,
                    "tipsEnable" : false
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : false,
                    "click" : "rootviewmodeltoolBarItemClick1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "text" : "取消",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : false,
                    "click" : "Cancel1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-3jgy",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "提交审批",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelsubmitWithBizDefKey1",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "toolBarItem-vmtt",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : false,
                    "text" : "取消审批",
                    "items" : [ ],
                    "visible" : true,
                    "click" : "rootviewmodelcancelSubmitWithDataId1",
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  } ],
                  "visible" : true,
                  "buttonSize" : "default",
                  "popDirection" : "default"
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "draggable" : false,
                "isLikeCardContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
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
                  "class" : "f-struct-like-card",
                  "style" : "height:100%;width:100%;"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "modalcontainer_7797",
                  "type" : "ModalContainer",
                  "appearance" : null,
                  "visible" : true,
                  "contentType" : "form",
                  "externalCmp" : "DedicatedQuantityList-wl7b-component",
                  "url" : null,
                  "useIsolateJs" : false,
                  "component" : "DedicatedQuantityList-wl7b-component-DedicatedQuantityList-root-component"
                }, {
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
                }, {
                  "id" : "detail-container",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-struct-wrapper"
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
                      "selected" : "dgmomglhqyhbjhmx-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "dgmomglhqyhbjhmx-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "烘焙计划明细",
                        "appearance" : {
                          "class" : "",
                          "style" : ""
                        },
                        "size" : null,
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomglhqyhbjhmx-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomglhqyhbjhmx-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomglhqyhbjhmx-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "dgmomglhqyhbjhmxAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglhqyhbjhmx-component-viewmodel.dgmomglhqyhbjhmxAddItem1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "dgmomglhqyhbjhmxRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "root-viewmodel.dgmomglhqyhbjhmx-component-viewmodel.dgmomglhqyhbjhmxcomponentviewmodelbatchDelete1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "tabToolbarItem-i9jb",
                            "type" : "TabToolbarItem",
                            "title" : "焊材代用查询",
                            "disable" : "viewModel.stateMachine['canCancel']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : true,
                            "click" : "dgmomglhqyhbjhmxcomponentviewmodelopenDialog1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          } ]
                        },
                        "visible" : true
                      } ],
                      "tabChange" : null,
                      "tabRemove" : null,
                      "contentFill" : false,
                      "autoTitleWidth" : false,
                      "titleWidth" : 0,
                      "visible" : true,
                      "beforeSelect" : null,
                      "titleLength" : 7,
                      "currentTabPageInDesignerView" : "dgmomglhqyhbjhmx-tab-page"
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
                  "draggable" : false,
                  "isLikeCardContainer" : false
                }, {
                  "id" : "contentcontainer_1765",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "",
                    "style" : ""
                  },
                  "visible" : true,
                  "contents" : [ {
                    "id" : "responselayout_1526",
                    "type" : "ResponseLayout",
                    "appearance" : {
                      "class" : "bg-white"
                    },
                    "visible" : true,
                    "contents" : [ {
                      "id" : "layout_9290",
                      "type" : "ResponseLayoutItem",
                      "appearance" : {
                        "class" : "h-100 col-5 px-0"
                      },
                      "visible" : true,
                      "contents" : [ ]
                    }, {
                      "id" : "layout_9291",
                      "type" : "ResponseLayoutItem",
                      "appearance" : {
                        "class" : "h-100 col-1 px-0"
                      },
                      "visible" : true,
                      "contents" : [ {
                        "id" : "button_2088",
                        "type" : "Button",
                        "dataSourceType" : "static",
                        "text" : "保存",
                        "appearance" : {
                          "class" : "btn btn-secondary",
                          "style" : "color:#fff;border-radius:5px;background:#07bad6;line-height:30px"
                        },
                        "usageMode" : "button",
                        "disable" : "!viewModel.stateMachine['canSave']",
                        "visible" : true,
                        "click" : "rootviewmodeltoolBarItemClick1",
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
                        },
                        "visibleControlledByRules" : true,
                        "disableControlledByRules" : true
                      } ]
                    }, {
                      "id" : "layout_9293",
                      "type" : "ResponseLayoutItem",
                      "appearance" : {
                        "class" : "h-100 col-1 px-0"
                      },
                      "visible" : true,
                      "contents" : [ {
                        "id" : "button_3939",
                        "type" : "Button",
                        "dataSourceType" : "static",
                        "text" : "取消",
                        "appearance" : {
                          "class" : "btn btn-secondary",
                          "style" : "color:#fff;border-radius:5px;background:#07bad6;line-height:30px"
                        },
                        "usageMode" : "button",
                        "disable" : false,
                        "visible" : true,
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
                        },
                        "click" : "rootviewmodelClose1",
                        "visibleControlledByRules" : true,
                        "disableControlledByRules" : true
                      } ]
                    }, {
                      "id" : "layout_1581",
                      "type" : "ResponseLayoutItem",
                      "appearance" : {
                        "class" : "h-100 col-5 px-0"
                      },
                      "visible" : true,
                      "contents" : [ ]
                    } ]
                  } ],
                  "isScrollspyContainer" : false,
                  "draggable" : false,
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "draggable" : false,
                "isLikeCardContainer" : true,
                "isScrollspyContainer" : false,
                "inlineStyle" : null
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "draggable" : false,
              "isLikeCardContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "draggable" : false,
            "isLikeCardContainer" : false
          } ],
          "appearance" : {
            "class" : "",
            "style" : ""
          },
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
          "onInit" : null,
          "contents" : [ {
            "id" : "basic-form-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-form f-section-in-mainsubcard"
            },
            "visible" : true,
            "mainTitle" : "烘焙计划",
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
                "id" : "momCode_aeab7bcc_ild5",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "单据编号",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momCode",
                  "field" : "aeab7bcc-b46d-452c-9ecb-a1d885962d90",
                  "fullPath" : "MomCode"
                },
                "readonly" : true,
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
                "path" : "momCode",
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momEmployeeID_MomEmployeeID_Name_55c2e024_fbva",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "提报人",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momEmployeeID_MomEmployeeID_Name",
                  "field" : "55c2e024-32f5-4d88-bf09-a3b2af7e2b94",
                  "fullPath" : "MomEmployeeID.MomEmployeeID_Name"
                },
                "readonly" : true,
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJH.momEmployeeID_MomEmployeeID_Name",
                  "displayName" : "系统用户帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "name",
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
                "mapFields" : "{'id':'momEmployeeID.momEmployeeID,momEmployeeID.momEmployeeID_ID','name':'momEmployeeID.momEmployeeID_Name','code':'momEmployeeID.momEmployeeID_Code'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 36,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : null,
                "lookupPicked" : "momTeamGroupMomTeamGroupMomTeamNameLookupPicking",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "enableExtendLoadMethod" : true,
                "editable" : true,
                "enableFullTree" : false,
                "enableClear" : false,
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
                "path" : "momEmployeeID.momEmployeeID_Name",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "helpId" : "915a0b20-975a-4df1-8cfd-888c3dda0009",
                "lookupPickingExpression" : null,
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momTeamGroup_MomTeamGroup_MomTeamName_1e0cd6f0_2gkz",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "班组名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTeamGroup_MomTeamGroup_MomTeamName",
                  "field" : "1e0cd6f0-b28c-420d-bb41-504bb87ca4cc",
                  "fullPath" : "MomTeamGroup.MomTeamGroup_MomTeamName"
                },
                "readonly" : false,
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJH.momTeamGroup_MomTeamGroup_MomTeamName",
                  "displayName" : "班组帮助hqy",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momTeamName",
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
                "mapFields" : "{'id':'momTeamGroup.momTeamGroup,momTeamGroup.momTeamGroup_ID','momTeamName':'momTeamGroup.momTeamGroup_MomTeamName'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 36,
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
                "path" : "momTeamGroup.momTeamGroup_MomTeamName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : null,
                "helpId" : "012e4902-252b-4b36-b273-b2958b514906",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "仓库名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momWareHouse_MomWareHouse_MomWarehouseName",
                  "field" : "4669f41f-1d5f-4f19-a4ee-3cb0bb4cc118",
                  "fullPath" : "MomWareHouse.MomWareHouse_MomWarehouseName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJH.momWareHouse_MomWareHouse_MomWarehouseName",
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
                "mapFields" : "{'id':'momWareHouse.momWareHouse,momWareHouse.momWareHouse_ID','momWarehouseName':'momWareHouse.momWareHouse_MomWarehouseName'}",
                "lookupStyle" : "popup",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 100,
                "enableToSelect" : true,
                "isRecordSize" : false,
                "lookupPicking" : "momWareHouseMomWareHouseMomWarehouseNameBeforeShow",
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
                "beforeShow" : "momWareHouseMomWareHouseMomWarehouseNameBeforeShow",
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
                "path" : "momWareHouse.momWareHouse_MomWarehouseName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : "momWareHouseMomWareHouseMomWarehouseNameFieldValueChanged",
                "helpId" : "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momTime_762361fe_dmg6",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "单据时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTime",
                  "field" : "762361fe-003f-4f9c-98ea-6e0c4aba5c02",
                  "fullPath" : "MomTime"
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
                "dateFormat" : "yyyy-MM-dd",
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
                "path" : "momTime",
                "localizationType" : "DateTime",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "hourStep" : 1,
                "minuteStep" : 1,
                "secondStep" : 1,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "firstDayOfWeek" : "mo",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momBakingStatus_75b1c2ea_qpbo",
                "type" : "RadioGroup",
                "titleSourceType" : "static",
                "title" : "烘焙状态",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakingStatus",
                  "field" : "75b1c2ea-ed99-4ec2-bd87-524ac9bd8def",
                  "fullPath" : "MomBakingStatus"
                },
                "placeHolder" : "",
                "enumData" : [ {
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
                "visible" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "dataSourceType" : "static",
                "textField" : "name",
                "valueField" : "value",
                "path" : "momBakingStatus",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "change",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momClassesId_MomClassesId_MomClassesName_7311d3b0_03zo",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "班次名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momClassesId_MomClassesId_MomClassesName",
                  "field" : "7311d3b0-3d3d-4ead-b4cd-db89353ca8e1",
                  "fullPath" : "MomClassesId.MomClassesId_MomClassesName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : true,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJH.momClassesId_MomClassesId_MomClassesName",
                  "displayName" : "班次管理帮助",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momClassesName",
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
                "mapFields" : "{'id':'momClassesId.momClassesId','momClassesName':'momClassesId.momClassesId_MomClassesName'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 255,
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
                "path" : "momClassesId.momClassesId_MomClassesName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : "",
                "fieldValueChanged" : "",
                "helpId" : "3d80c117-d4aa-4258-960e-a0fb94c547dd",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rm",
                "type" : "LookupEdit",
                "titleSourceType" : "static",
                "title" : "模板名称",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momTemplateId_MomTemplateId_MomTemplateName",
                  "field" : "c1fb29f9-50d2-414a-b463-1aa56f0c29a8",
                  "fullPath" : "MomTemplateId.MomTemplateId_MomTemplateName"
                },
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "dataSource" : {
                  "uri" : "DGMOMGLHQYHBJH.momTemplateId_MomTemplateId_MomTemplateName",
                  "displayName" : "烘焙模板名称",
                  "idField" : "id",
                  "type" : "ViewObject"
                },
                "textField" : "momTemplateName",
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
                "mapFields" : "{'id':'momTemplateId.momTemplateId','momTemplateName':'momTemplateId.momTemplateId_MomTemplateName'}",
                "lookupStyle" : "combolist",
                "holdPlace" : false,
                "isTextArea" : true,
                "useTip" : false,
                "useFavorite" : true,
                "noSearch" : false,
                "maxSearchLength" : 36,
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
                "beforeShow" : "momTemplateIdMomTemplateIdMomTemplateNameBeforeShow",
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
                "path" : "momTemplateId.momTemplateId_MomTemplateName",
                "isRTControl" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "fieldValueChanging" : null,
                "fieldValueChanged" : "momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged",
                "helpId" : "4f37251d-4972-489f-a05e-5d1ba34388b2",
                "showSelected" : false,
                "useNewLayout" : false,
                "enableMultiFieldSearch" : false,
                "separator" : ",",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momNotes_0d03ab8c_g18s",
                "type" : "MultiTextBox",
                "titleSourceType" : "static",
                "title" : "单据备注",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "0d03ab8c-5cdd-4a5e-bedd-5fd094819851",
                  "fullPath" : "MomNotes"
                },
                "placeHolder" : "",
                "appearance" : {
                  "class" : "col-12 col-md-6 col-xl-6 col-el-6"
                },
                "size" : null,
                "readonly" : "!viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 0,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "autoHeight" : false,
                "path" : "momNotes",
                "editType" : "default",
                "dialogWidth" : 500,
                "dialogHeight" : 400,
                "maxHeight" : 500,
                "enableWordCount" : false,
                "countType" : "surplus",
                "onlyShowInDialog" : false,
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "useComments" : false,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              } ],
              "controlsInline" : true,
              "formAutoIntl" : true,
              "visible" : true,
              "labelAutoOverflow" : false,
              "draggable" : false,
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
          "id" : "dgmomglhqyhbjhmx-component",
          "type" : "Component",
          "viewModel" : "dgmomglhqyhbjhmx-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomglhqyhbjhmx-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomglhqyhbjhmx",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgmomglhqyhbjhmxs",
              "fields" : [ {
                "id" : "momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_lquh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
                  "field" : "0dad3cc4-5d4b-4ce3-bbe9-17e3cadce92d",
                  "fullPath" : "MomProductionOrderId.MomProductionOrderId_momJobNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "readonly" : false,
                "dataField" : "momProductionOrderId.momProductionOrderId_momJobNumber",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_d8mu",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "工号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momProductionOrderId_MomProductionOrderId_momJobNumber",
                    "field" : "0dad3cc4-5d4b-4ce3-bbe9-17e3cadce92d",
                    "fullPath" : "MomProductionOrderId.MomProductionOrderId_momJobNumber"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLHQYHBJHMX.momProductionOrderId_MomProductionOrderId_momJobNumber",
                    "displayName" : "生产管理帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momJobNumber",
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
                  "mapFields" : "{'id':'momProductionOrderId.momProductionOrderId','momJobNumber':'momProductionOrderId.momProductionOrderId_momJobNumber','momPartsDrawingNumber':'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber'}",
                  "lookupStyle" : "combolist",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 255,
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
                  "clear" : "momProductionOrderIdMomProductionOrderIdmomJobNumberClear",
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
                  "path" : "momProductionOrderId.momProductionOrderId_momJobNumber",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : "dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2",
                  "helpId" : "60d8b3c4-b852-4de3-bdfc-c43a4001b8df",
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_b16fe1be_k29h",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
                  "field" : "b16fe1be-8f9f-410a-8798-ca865a6aed18",
                  "fullPath" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momProductionOrderId.momProductionOrderId_momPartsDrawingNumber",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_b16fe1be_6e4t",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "部件图号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber",
                    "field" : "b16fe1be-8f9f-410a-8798-ca865a6aed18",
                    "fullPath" : "MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber"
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
                  "path" : "momProductionOrderId.momProductionOrderId_momPartsDrawingNumber",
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
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "visible" : {
                  "type" : "Expression",
                  "expressionId" : "b16fe1be-8f9f-410a-8798-ca865a6aed18_visible"
                },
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
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_wefo",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialID_MomMaterialID_MomMaterialCode",
                  "field" : "2a7f28c1-6533-42f5-99e4-261bac2a211c",
                  "fullPath" : "MomMaterialID.MomMaterialID_MomMaterialCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 350
                },
                "readonly" : false,
                "dataField" : "momMaterialID.momMaterialID_MomMaterialCode",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_95gj",
                  "type" : "LookupEdit",
                  "titleSourceType" : "static",
                  "title" : "物料编码",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialID_MomMaterialID_MomMaterialCode",
                    "field" : "2a7f28c1-6533-42f5-99e4-261bac2a211c",
                    "fullPath" : "MomMaterialID.MomMaterialID_MomMaterialCode"
                  },
                  "require" : true,
                  "disable" : false,
                  "placeHolder" : "",
                  "dataSource" : {
                    "uri" : "DGMOMGLHQYHBJHMX.momMaterialID_MomMaterialID_MomMaterialCode",
                    "displayName" : "基础数据物料帮助",
                    "idField" : "id",
                    "type" : "ViewObject"
                  },
                  "textField" : "momMaterialCode",
                  "valueField" : "momMark",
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
                  "mapFields" : "{'id':'momMaterialID.momMaterialID,momMaterialID.momMaterialID_ID','momMaterialCode':'momMaterialID.momMaterialID_MomMaterialCode','momMaterialName':'momMaterialID.momMaterialID_MomMaterialName','momMark':'momMaterialID.momMaterialID_MomMark','momSpecifications':'momMaterialID.momMaterialID_MomSpecifications','momUnit':'momMaterialID.momMaterialID_MomUnit','momPeriodValidity':'momInventory.momInventory_MomMaterialId_MomPeriodValidity'}",
                  "lookupStyle" : "combolist",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "useTip" : false,
                  "useFavorite" : true,
                  "noSearch" : false,
                  "maxSearchLength" : 99,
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
                  "clear" : "momProductionOrderIdMomProductionOrderIdmomJobNumberClear",
                  "loadTreeDataType" : "default",
                  "expandLevel" : -1,
                  "enableCascade" : false,
                  "cascadeStatus" : "enable",
                  "onShown" : "momMaterialIDMomMaterialIDMomMaterialCodeOnShown",
                  "onHidden" : null,
                  "beforeShow" : "momMaterialIDMomMaterialIDMomMaterialCodeOnShown",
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
                  "path" : "momMaterialID.momMaterialID_MomMaterialCode",
                  "isRTControl" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : "dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2",
                  "helpId" : "9344c9b1-0703-46f2-819a-0a409c74415d",
                  "showSelected" : false,
                  "useNewLayout" : false,
                  "enableMultiFieldSearch" : false,
                  "separator" : ",",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momMaterialID_MomMaterialID_MomMaterialName_064b5b46_qpa5",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialID_MomMaterialID_MomMaterialName",
                  "field" : "064b5b46-6cda-41dd-9fbb-1a11355b4a20",
                  "fullPath" : "MomMaterialID.MomMaterialID_MomMaterialName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momMaterialID.momMaterialID_MomMaterialName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momMaterialID_MomMaterialID_MomMaterialName_064b5b46_6scj",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialID_MomMaterialID_MomMaterialName",
                    "field" : "064b5b46-6cda-41dd-9fbb-1a11355b4a20",
                    "fullPath" : "MomMaterialID.MomMaterialID_MomMaterialName"
                  },
                  "require" : true,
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
                  "path" : "momMaterialID.momMaterialID_MomMaterialName",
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
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : null,
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momMaterialID_MomMaterialID_MomMark_270eebf1_56xd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "牌号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialID_MomMaterialID_MomMark",
                  "field" : "270eebf1-ad66-42b7-b5f9-47374803569b",
                  "fullPath" : "MomMaterialID.MomMaterialID_MomMark"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momMaterialID.momMaterialID_MomMark",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momMaterialID_MomMaterialID_MomMark_270eebf1_42ws",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "牌号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialID_MomMaterialID_MomMark",
                    "field" : "270eebf1-ad66-42b7-b5f9-47374803569b",
                    "fullPath" : "MomMaterialID.MomMaterialID_MomMark"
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
                  "path" : "momMaterialID.momMaterialID_MomMark",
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
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momMaterialID_MomMaterialID_MomSpecifications_5fb6bcae_y2lj",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialID_MomMaterialID_MomSpecifications",
                  "field" : "5fb6bcae-6f31-4c84-950b-9b6752a6586d",
                  "fullPath" : "MomMaterialID.MomMaterialID_MomSpecifications"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momMaterialID.momMaterialID_MomSpecifications",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momMaterialID_MomMaterialID_MomSpecifications_5fb6bcae_5z6g",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialID_MomMaterialID_MomSpecifications",
                    "field" : "5fb6bcae-6f31-4c84-950b-9b6752a6586d",
                    "fullPath" : "MomMaterialID.MomMaterialID_MomSpecifications"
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
                  "path" : "momMaterialID.momMaterialID_MomSpecifications",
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
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momMaterialID_MomMaterialID_MomUnit_23282024_9v80",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momMaterialID_MomMaterialID_MomUnit",
                  "field" : "23282024-cd8d-41d0-b1f1-29be20f9f73c",
                  "fullPath" : "MomMaterialID.MomMaterialID_MomUnit"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momMaterialID.momMaterialID_MomUnit",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momMaterialID_MomMaterialID_MomUnit_23282024_aigi",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "单位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momMaterialID_MomMaterialID_MomUnit",
                    "field" : "23282024-cd8d-41d0-b1f1-29be20f9f73c",
                    "fullPath" : "MomMaterialID.MomMaterialID_MomUnit"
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
                  "path" : "momMaterialID.momMaterialID_MomUnit",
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
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momAvailableStock_5bfc32f1_st7f",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "通用料数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAvailableStock",
                  "field" : "5bfc32f1-c690-4c3c-94b9-b1a6530d3c93",
                  "fullPath" : "MomAvailableStock"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momAvailableStock",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momAvailableStock_5bfc32f1_k6x3",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "通用料数量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momAvailableStock",
                    "field" : "5bfc32f1-c690-4c3c-94b9-b1a6530d3c93",
                    "fullPath" : "MomAvailableStock"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 0,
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momAvailableStock",
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "dedicatedQuantity_ff00d37d_3snv",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "专用料数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "dedicatedQuantity",
                  "field" : "ff00d37d-1de3-47e2-9738-dd3079abddf4",
                  "fullPath" : "DedicatedQuantity"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "dedicatedQuantity",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "dedicatedQuantity_ff00d37d_3n3u",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "专用料数量",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "dedicatedQuantity",
                    "field" : "ff00d37d-1de3-47e2-9738-dd3079abddf4",
                    "fullPath" : "DedicatedQuantity"
                  },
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
                  "path" : "dedicatedQuantity",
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
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momNumber_bfbff178_ssz6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "bfbff178-52a5-4a70-9fc7-843b72e98d11",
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
                "editor" : {
                  "id" : "momNumber_bfbff178_1s9u",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "数量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNumber",
                    "field" : "bfbff178-52a5-4a70-9fc7-843b72e98d11",
                    "fullPath" : "MomNumber"
                  },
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
                  "path" : "momNumber",
                  "updateOn" : "blur",
                  "fieldValueChanging" : null,
                  "fieldValueChanged" : "momNumberFieldValueChanged",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "sum",
                  "formatter" : {
                    "type" : "custom",
                    "customFormat" : "\r\n  (value, rowData) => {\r\n    return value;\r\n  }"
                  },
                  "align" : "left",
                  "styler" : null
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
                "colTemplate" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momBakedInventory_3e2c8f6d_phis",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "已烘焙库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "momBakedInventory",
                  "field" : "3e2c8f6d-9610-4fdb-a4d1-e1e242f7ecfa",
                  "fullPath" : "MomBakedInventory"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momBakedInventory",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momBakedInventory_3e2c8f6d_tns2",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "已烘焙库存",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momBakedInventory",
                    "field" : "3e2c8f6d-9610-4fdb-a4d1-e1e242f7ecfa",
                    "fullPath" : "MomBakedInventory"
                  },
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
                  "path" : "momBakedInventory",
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
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momNetRequirement_745cff48_4rlt",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "净需求量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNetRequirement",
                  "field" : "745cff48-efff-4d9f-957e-8a6e97b638c1",
                  "fullPath" : "MomNetRequirement"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momNetRequirement",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momNetRequirement_745cff48_cpgn",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "净需求量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNetRequirement",
                    "field" : "745cff48-efff-4d9f-957e-8a6e97b638c1",
                    "fullPath" : "MomNetRequirement"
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
                  "path" : "momNetRequirement",
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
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
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momNotes_f74c7a92_9wlg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "captionTemplate" : null,
                "dataField" : "momNotes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "f74c7a92-7b53-45c8-8a90-619471fd1f5f",
                  "fullPath" : "MomNotes"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momNotes_f74c7a92_5eqo",
                  "type" : "MultiTextBox",
                  "titleSourceType" : "static",
                  "title" : "备注",
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNotes",
                    "field" : "f74c7a92-7b53-45c8-8a90-619471fd1f5f"
                  },
                  "placeHolder" : "",
                  "appearance" : null,
                  "size" : null,
                  "require" : false,
                  "disable" : false,
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 999,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "autoHeight" : false,
                  "path" : "momNotes",
                  "editType" : "default",
                  "dialogWidth" : 500,
                  "dialogHeight" : 400,
                  "maxHeight" : 500,
                  "enableWordCount" : false,
                  "countType" : "surplus",
                  "onlyShowInDialog" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "useComments" : false,
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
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
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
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
              "fitColumns" : true,
              "autoFitColumns" : false,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "",
              "showLineNumber" : true,
              "appendRow" : "dgmomglhqyhbjhmxAddItem1",
              "pageChange" : null,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "virtualized" : false,
              "showFooter" : true,
              "footerTemplate" : null,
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
              "enableCommandColumn" : "custom",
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
              "footerStyler" : "() => {\r\n    return {\r\n        style: {\r\n            color: '#5A8129',\r\n            background: '#CCE7A4'\r\n        }\r\n    };\r\n}",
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
              "allowEmpty" : false,
              "draggable" : false,
              "customCommandColumnTempl" : "<div  class=\"f-btn-group \">\r\n    <div  class=\"btn-group-sm btn-group f-btn-group-links\"><button (click)=\"this.viewModel.dgmomglhqyhbjhmxcomponentviewmodelsontablenumclick1(ctx)\" class=\"btn-link btn ng-star-inserted\">查看专用料</button></div>\r\n</div>",
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "draggable" : false,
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
            "host" : "df826fdb-9932-4b71-b47e-ecedaf466257",
            "handler" : "AddItem"
          }, {
            "host" : "76ea6e2b-c314-4937-b7b6-2ee01f3b5587",
            "handler" : "RemoveItem"
          }, {
            "host" : "e667122c-144c-4eb5-aad1-a40c12e3a80f",
            "handler" : "batchDelete"
          }, {
            "host" : "1d3a26ea-eeaa-4864-bbae-bce2dd81cd1d",
            "handler" : "SaveAndClose"
          }, {
            "host" : "b19ddc90-5756-4c0c-81d8-4334fb85525e",
            "handler" : "Close"
          }, {
            "host" : "47a363bf-d26d-4b91-a6c0-024a9782e24a",
            "handler" : "RemoveItem"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHBJH/bo-dgmomglhqyhbjh-front/metadata/components",
          "name" : "bakingPlanWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "dd2f5cb0-22a4-4303-8b85-7f0a295bb9bf",
            "handler" : "buttonClick"
          }, {
            "host" : "1ec133ca-dc89-4528-9e87-ad066e1e02a9",
            "handler" : "LoadAndAddNew"
          }, {
            "host" : "5b3af65f-0382-4cc9-98d5-670864f858ee",
            "handler" : "newaddtime"
          }, {
            "host" : "386bc930-da82-425c-8a60-388e68dbe04f",
            "handler" : "momTeamGroupMomTeamGroupMomTeamNameLookupPicking"
          }, {
            "host" : "891d4da1-c89c-4ac6-a579-1c98dfb16e02",
            "handler" : "AddBtnCmd"
          }, {
            "host" : "e996ef55-abfc-43b6-9e61-be7583b35db7",
            "handler" : "componentOnInit"
          }, {
            "host" : "eeb3b09d-4eef-45f4-be7e-a63ee92caf67",
            "handler" : "hqyhelpAdd"
          }, {
            "host" : "b66b42fb-1e09-413d-a65c-c7f1279f1580",
            "handler" : "myedit"
          }, {
            "host" : "d887d807-fea3-4269-b7c4-21db2ddf8d36",
            "handler" : "myaddhqy"
          }, {
            "host" : "8261cc8a-2bc1-4f5b-9b37-7f47c5830c85",
            "handler" : "momMaterialIDMomMaterialIDMomMaterialNameOnHidden"
          }, {
            "host" : "405d9276-012f-411d-81cb-88abf993aeca",
            "handler" : "momTemplateIdMomTemplateIdMomTemplateNameBeforeShow"
          }, {
            "host" : "482308d3-4e5f-4570-bfae-4326d7f67e1f",
            "handler" : "momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged"
          }, {
            "host" : "50446510-aeaf-4858-aabb-76762f7f63bc",
            "handler" : "momWareHouseMomWareHouseMomWarehouseNameFieldValueChanged"
          }, {
            "host" : "b5a5fd42-af35-4191-bc42-0d1da37c867e",
            "handler" : "momWareHouseMomWareHouseMomWarehouseNameBeforeShow"
          }, {
            "host" : "2a656279-89c5-43f0-8001-cc86a72c1fc1",
            "handler" : "myloadstore"
          }, {
            "host" : "3ea50989-ed84-4c6f-9a16-2e2da54bab24",
            "handler" : "componentOnInit"
          }, {
            "host" : "c61f4d50-af40-4ed0-b81c-2e11629fbc0b",
            "handler" : "componentAfterViewInit"
          }, {
            "host" : "aa9159c9-3b84-4c93-860b-c2b1c350cd29",
            "handler" : "componentAfterViewInit"
          }, {
            "host" : "47bdc039-2f78-44dd-b119-2f568fa15496",
            "handler" : "componentAfterViewInit"
          }, {
            "host" : "6cd1962c-8a4a-4e03-81ed-7d9bc88d6bf3",
            "handler" : "momNumberFieldValueChanged"
          }, {
            "host" : "0412bc61-8ac4-4fba-9c9e-d7065101554e",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "a62be625-e86c-41f9-aaf8-849588da292a",
            "handler" : "toolBarItemClick"
          }, {
            "host" : "6255bc3e-e478-46dd-ad0b-ec128603c221",
            "handler" : "LoadDataInit"
          }, {
            "host" : "633348ff-66ca-4da6-9576-cfe8f9321249",
            "handler" : "sontablenumclick"
          }, {
            "host" : "f3c6c765-d129-443b-bc51-ec0207872e8d",
            "handler" : "jsseldata"
          }, {
            "host" : "45e67003-78dc-472f-b367-80a826002c68",
            "handler" : "momProductionOrderIdMomProductionOrderIdmomJobNumberClear"
          }, {
            "host" : "d8b12ab5-a36f-4d8c-93a1-4ff7b7ff2765",
            "handler" : "momMaterialIDMomMaterialIDMomMaterialCodeFieldValueChanging"
          }, {
            "host" : "315c1c21-7d3e-4ed4-a4de-eed9f66bd2e6",
            "handler" : "momMaterialIDMomMaterialIDMomMaterialCodeOnShown"
          }, {
            "host" : "c2b1603a-7e02-420f-b31d-c14595c4ca14",
            "handler" : "toolBarItemClick2"
          }, {
            "host" : "878192e8-664b-4fdb-9b7a-0c32de11e083",
            "handler" : "componentAfterViewInit"
          }, {
            "host" : "f2ad9309-1970-4538-a21c-0e3f3856e2ff",
            "handler" : "toolBarItemClick3"
          } ],
          "code" : "bakingPlanWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "5bddc1e1-44dd-4e9e-a06d-c1026ed8b09f",
            "handler" : "RemoveRows"
          } ]
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "69015894-2620-4b69-99ae-376629601352",
            "handler" : "openDialog"
          }, {
            "host" : "924efe42-60ab-42f5-964f-9f3e2175b79d",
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
            "host" : "dbf6100c-ad33-485d-9dbe-6599c1f1331e",
            "handler" : "submitWithBizDefKey"
          }, {
            "host" : "efb5e64f-e923-402b-91df-a2e6cf27d7bf",
            "handler" : "submitWithBizDefKey"
          }, {
            "host" : "60881a7b-bf33-4b53-baf8-fb3891ef654b",
            "handler" : "cancelSubmitWithDataId"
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
          "events" : [ {
            "code" : "SaveClick",
            "name" : "保存加载刷新",
            "event" : "click",
            "path" : "root-component.root-layout.main-container.like-card-container.contentcontainer_1765.responselayout_1526.layout_9291.button_2088",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ {
            "code" : "jsseldata",
            "name" : "jsseldata",
            "command" : "rootviewmodeljsseldata1",
            "path" : "root-viewmodel.rootviewmodeljsseldata1",
            "componentId" : "root-component"
          } ],
          "states" : [ {
            "code" : "jsseldatas",
            "name" : "jsseldatas",
            "state" : "jsseldata",
            "path" : "root-viewmodel.jsseldata"
          } ]
        },
        "subscriptions" : [ {
          "sourceComponent" : "DedicatedQuantityList-wl7b-component",
          "subscribeOn" : "saveclick",
          "targetComponent" : "bakingPlanWH",
          "invoke" : "jsseldata",
          "invokeComponentId" : "root-component",
          "paramMappings" : [ {
            "sourceCode" : "selectdata",
            "targetCode" : "jsseldatas",
            "targetType" : "State",
            "targetPath" : "root-viewmodel.jsseldata"
          } ]
        } ],
        "extraImports" : [ ],
        "expressions" : [ {
          "fieldId" : "bfbff178-52a5-4a70-9fc7-843b72e98d11",
          "expression" : [ {
            "id" : "bfbff178-52a5-4a70-9fc7-843b72e98d11_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"if(DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].momNumber< DefaultFunction.ToDouble(DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].momBakedInventory) ||DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].momNumber==0){\\r\\n    return false;\\r\\n}\\r\\nelse\\r\\n    return true;\",\"sexpr\":\"\"}",
            "message" : "注意:数量不能小于或等于0,且不能小于已烘焙库存!"
          } ]
        }, {
          "fieldId" : "745cff48-efff-4d9f-957e-8a6e97b638c1",
          "expression" : [ {
            "id" : "745cff48-efff-4d9f-957e-8a6e97b638c1_validate",
            "type" : "validate",
            "value" : "{\"expr\":\"\\r\\nif(DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].momNetRequirement==0 || DefaultFunction.ToDouble(DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].momNetRequirement<0) || !DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].momNetRequirement ){return false\\r\\n}else  if((!DefaultFunction.IsNullOrWhiteSpace(DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].momProductionOrderId.momProductionOrderId_momJobNumber) && DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].momNetRequirement>DefaultFunction.ToDouble(DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].dedicatedQuantity)) || ((DefaultFunction.IsNullOrWhiteSpace(DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].momProductionOrderId.momProductionOrderId_momJobNumber) && DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].momNetRequirement>DefaultFunction.ToDouble(DGMOMGLHQYHBJH.dgmomglhqyhbjhmxs[0].momAvailableStock)))){\\r\\n    // console.log(\\\"否2\\\")\\r\\nreturn false; \\r\\n\\r\\n}else {\\r\\n    // console.log(\\\"否3\\\")\\r\\n    return true\\r\\n}\",\"sexpr\":\"\"}",
            "message" : "注意:净需求量不能小于或等于0;当选择了工号时需求量不能大于专用料数量;当没有选择工号时,需求量不能大于通用料数量!"
          } ]
        }, {
          "fieldId" : "b16fe1be-8f9f-410a-8798-ca865a6aed18",
          "expression" : [ {
            "id" : "b16fe1be-8f9f-410a-8798-ca865a6aed18_visible",
            "type" : "visible",
            "value" : "{\"expr\":\"if(/104/.test(DGMOMGLHQYHBJH.momWareHouse.momWareHouse_MomWarehouseName))\\r\\n{\\r\\nreturn false\\r\\n}else{\\r\\n    return true\\r\\n}\",\"sexpr\":\"\"}"
          } ]
        } ],
        "metadataId" : "97fd20e0-7561-44c0-8148-802942992f76",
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
                "id" : "b66b42fb-1e09-413d-a65c-c7f1279f1580",
                "label" : "rootviewmodelmyedit1",
                "name" : "烘焙状态下不许编辑1",
                "handlerName" : "myedit",
                "params" : [ {
                  "name" : "momBakingStatus",
                  "shownName" : "momBakingStatus",
                  "value" : "{DATA~/#{basic-form-component}/momBakingStatus}",
                  "defaultValue" : null
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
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
                "id" : "0412bc61-8ac4-4fba-9c9e-d7065101554e",
                "label" : "rootviewmodeltoolBarItemClick1",
                "name" : "自定义保存点击事件1",
                "handlerName" : "toolBarItemClick",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "a",
                  "shownName" : "a",
                  "value" : "{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup}",
                  "defaultValue" : null
                }, {
                  "name" : "b",
                  "shownName" : "b",
                  "value" : "{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup_ID}",
                  "defaultValue" : null
                }, {
                  "name" : "c",
                  "shownName" : "c",
                  "value" : "{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup_MomTeamName}",
                  "defaultValue" : null
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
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
            "id" : "toolBarItem-3jgy",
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
                "id" : "efb5e64f-e923-402b-91df-a2e6cf27d7bf",
                "label" : "rootviewmodelsubmitWithBizDefKey1",
                "name" : "提交审批1",
                "handlerName" : "submitWithBizDefKey",
                "params" : [ {
                  "name" : "dataId",
                  "shownName" : "表单数据id",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "bizDefKey",
                  "shownName" : "流程分类id",
                  "value" : "d5ae5107-5d21-4458-937e-f37c9707ab4b",
                  "defaultValue" : null
                }, {
                  "name" : "action",
                  "shownName" : "迁移动作（可选）",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "label" : "ApproveController",
                "name" : "审批控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "toolBarItem-vmtt",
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
                "id" : "60881a7b-bf33-4b53-baf8-fb3891ef654b",
                "label" : "rootviewmodelcancelSubmitWithDataId1",
                "name" : "取消提交1",
                "handlerName" : "cancelSubmitWithDataId",
                "params" : [ {
                  "name" : "dataId",
                  "shownName" : "表单数据id",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "bizDefKey",
                  "shownName" : "流程分类id",
                  "value" : "d5ae5107-5d21-4458-937e-f37c9707ab4b",
                  "defaultValue" : null
                }, {
                  "name" : "action",
                  "shownName" : "迁移动作（可选）",
                  "value" : "",
                  "defaultValue" : null
                } ],
                "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "label" : "ApproveController",
                "name" : "审批控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dgmomglhqyhbjhmxAddButton",
            "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhqyhbjhmx-component",
                "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel"
              },
              "command" : {
                "id" : "df826fdb-9932-4b71-b47e-ecedaf466257",
                "label" : "dgmomglhqyhbjhmxAddItem1",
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
            "id" : "dgmomglhqyhbjhmxRemoveButton",
            "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhqyhbjhmx-component",
                "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel"
              },
              "command" : {
                "id" : "e667122c-144c-4eb5-aad1-a40c12e3a80f",
                "label" : "dgmomglhqyhbjhmxcomponentviewmodelbatchDelete1",
                "name" : "批量删除子表数据1",
                "handlerName" : "batchDelete",
                "params" : [ {
                  "name" : "ids",
                  "shownName" : "待删除子表数据的标识集合",
                  "value" : "{UISTATE~/#{dgmomglhqyhbjhmx-component}/ids}",
                  "defaultValue" : null
                }, {
                  "name" : "successMsg",
                  "shownName" : "删除成功提示信息",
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
            "id" : "tabToolbarItem-i9jb",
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
                "id" : "69015894-2620-4b69-99ae-376629601352",
                "label" : "dgmomglhqyhbjhmxcomponentviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"1000\"}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_5530",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "",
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
            "id" : "button_2088",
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
                "id" : "0412bc61-8ac4-4fba-9c9e-d7065101554e",
                "label" : "rootviewmodeltoolBarItemClick1",
                "name" : "自定义保存点击事件1",
                "handlerName" : "toolBarItemClick",
                "params" : [ {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "a",
                  "shownName" : "a",
                  "value" : "{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup}",
                  "defaultValue" : null
                }, {
                  "name" : "b",
                  "shownName" : "b",
                  "value" : "{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup_ID}",
                  "defaultValue" : null
                }, {
                  "name" : "c",
                  "shownName" : "c",
                  "value" : "{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup_MomTeamName}",
                  "defaultValue" : null
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button_3939",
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
                "id" : "b19ddc90-5756-4c0c-81d8-4334fb85525e",
                "label" : "rootviewmodelClose1",
                "name" : "关闭1",
                "handlerName" : "Close",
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
                "id" : "6255bc3e-e478-46dd-ad0b-ec128603c221",
                "label" : "rootviewmodelLoadDataInit1",
                "name" : "初始化加载数据1",
                "handlerName" : "LoadDataInit",
                "params" : [ ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momEmployeeID_MomEmployeeID_Name_55c2e024_fbva",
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
                "id" : "386bc930-da82-425c-8a60-388e68dbe04f",
                "label" : "momTeamGroupMomTeamGroupMomTeamNameLookupPicking",
                "name" : "班组名称帮助前事件",
                "handlerName" : "momTeamGroupMomTeamGroupMomTeamNameLookupPicking",
                "params" : [ ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4",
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
                "id" : "b5a5fd42-af35-4191-bc42-0d1da37c867e",
                "label" : "momWareHouseMomWareHouseMomWarehouseNameBeforeShow",
                "name" : "仓库名称面板显示前事件",
                "handlerName" : "momWareHouseMomWareHouseMomWarehouseNameBeforeShow",
                "params" : [ {
                  "name" : "loaduserid",
                  "shownName" : "loaduserid",
                  "value" : "{DATA~/#{basic-form-component}/momEmployeeID/momEmployeeID}"
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "b5a5fd42-af35-4191-bc42-0d1da37c867e",
                "label" : "momWareHouseMomWareHouseMomWarehouseNameBeforeShow",
                "name" : "仓库名称面板显示前事件",
                "handlerName" : "momWareHouseMomWareHouseMomWarehouseNameBeforeShow",
                "params" : [ {
                  "name" : "loaduserid",
                  "shownName" : "loaduserid",
                  "value" : "{DATA~/#{basic-form-component}/momEmployeeID/momEmployeeID}"
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "50446510-aeaf-4858-aabb-76762f7f63bc",
                "label" : "momWareHouseMomWareHouseMomWarehouseNameFieldValueChanged",
                "name" : "仓库名称绑定字段值变化后事件",
                "handlerName" : "momWareHouseMomWareHouseMomWarehouseNameFieldValueChanged",
                "params" : [ ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rm",
            "viewModelId" : "basic-form-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "405d9276-012f-411d-81cb-88abf993aeca",
                "label" : "momTemplateIdMomTemplateIdMomTemplateNameBeforeShow",
                "name" : "模板名称面板显示前事件",
                "handlerName" : "momTemplateIdMomTemplateIdMomTemplateNameBeforeShow",
                "params" : [ {
                  "name" : "storid",
                  "shownName" : "storid",
                  "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}",
                  "defaultValue" : null
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "basic-form-component",
                "viewModelId" : "basic-form-viewmodel"
              },
              "command" : {
                "id" : "482308d3-4e5f-4570-bfae-4326d7f67e1f",
                "label" : "momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged",
                "name" : "模板名称绑定字段值变化后事件",
                "handlerName" : "momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged",
                "params" : [ {
                  "name" : "storid",
                  "shownName" : "storid",
                  "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}",
                  "defaultValue" : null
                }, {
                  "name" : "templatenameid",
                  "shownName" : "templatenameid",
                  "value" : "{DATA~/#{basic-form-component}/momTemplateId/momTemplateId}",
                  "defaultValue" : null
                }, {
                  "name" : "mainid",
                  "shownName" : "mainid",
                  "value" : "{DATA~/#{root-component}/id}",
                  "defaultValue" : null
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momProductionOrderId_MomProductionOrderId_momJobNumber_0dad3cc4_d8mu",
            "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "clear",
                "name" : "清除事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhqyhbjhmx-component",
                "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel"
              },
              "command" : {
                "id" : "45e67003-78dc-472f-b367-80a826002c68",
                "label" : "momProductionOrderIdMomProductionOrderIdmomJobNumberClear",
                "name" : "工号清除事件",
                "handlerName" : "momProductionOrderIdMomProductionOrderIdmomJobNumberClear",
                "params" : [ ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhqyhbjhmx-component",
                "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel"
              },
              "command" : {
                "id" : "47bdc039-2f78-44dd-b119-2f568fa15496",
                "label" : "dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2",
                "name" : "表格组件视图初始化后事件2",
                "handlerName" : "componentAfterViewInit",
                "params" : [ {
                  "name" : "ckid",
                  "shownName" : "ckid",
                  "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}",
                  "defaultValue" : null
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momMaterialID_MomMaterialID_MomMaterialCode_2a7f28c1_95gj",
            "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "clear",
                "name" : "清除事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhqyhbjhmx-component",
                "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel"
              },
              "command" : {
                "id" : "45e67003-78dc-472f-b367-80a826002c68",
                "label" : "momProductionOrderIdMomProductionOrderIdmomJobNumberClear",
                "name" : "工号清除事件",
                "handlerName" : "momProductionOrderIdMomProductionOrderIdmomJobNumberClear",
                "params" : [ ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "onShown",
                "name" : "面板打开事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhqyhbjhmx-component",
                "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel"
              },
              "command" : {
                "id" : "315c1c21-7d3e-4ed4-a4de-eed9f66bd2e6",
                "label" : "momMaterialIDMomMaterialIDMomMaterialCodeOnShown",
                "name" : "物料编码面板打开事件",
                "handlerName" : "momMaterialIDMomMaterialIDMomMaterialCodeOnShown",
                "params" : [ {
                  "name" : "ckId",
                  "shownName" : "ckId",
                  "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}",
                  "defaultValue" : null
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "beforeShow",
                "name" : "面板显示前事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhqyhbjhmx-component",
                "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel"
              },
              "command" : {
                "id" : "315c1c21-7d3e-4ed4-a4de-eed9f66bd2e6",
                "label" : "momMaterialIDMomMaterialIDMomMaterialCodeOnShown",
                "name" : "物料编码面板打开事件",
                "handlerName" : "momMaterialIDMomMaterialIDMomMaterialCodeOnShown",
                "params" : [ {
                  "name" : "ckId",
                  "shownName" : "ckId",
                  "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}",
                  "defaultValue" : null
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            }, {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhqyhbjhmx-component",
                "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel"
              },
              "command" : {
                "id" : "47bdc039-2f78-44dd-b119-2f568fa15496",
                "label" : "dgmomglhqyhbjhmxcomponentviewmodelcomponentAfterViewInit2",
                "name" : "表格组件视图初始化后事件2",
                "handlerName" : "componentAfterViewInit",
                "params" : [ {
                  "name" : "ckid",
                  "shownName" : "ckid",
                  "value" : "{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}",
                  "defaultValue" : null
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "momNumber_bfbff178_1s9u",
            "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "fieldValueChanged",
                "name" : "绑定字段值变化后事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhqyhbjhmx-component",
                "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel"
              },
              "command" : {
                "id" : "6cd1962c-8a4a-4e03-81ed-7d9bc88d6bf3",
                "label" : "momNumberFieldValueChanged",
                "name" : "数量绑定字段值变化后事件",
                "handlerName" : "momNumberFieldValueChanged",
                "params" : [ {
                  "name" : "num",
                  "shownName" : "num",
                  "value" : "{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momNumber}",
                  "defaultValue" : null
                }, {
                  "name" : "hbkc",
                  "shownName" : "hbkc",
                  "value" : "{DATA~/#{dgmomglhqyhbjhmx-component}/dgmomglhqyhbjhmxs/momBakedInventory}",
                  "defaultValue" : null
                } ],
                "cmpId" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "445d10ad-a4d2-4b26-bf2f-7513228348b8",
                "label" : "bakingPlanWH_frm_Controller",
                "name" : "烘焙计划新增_frm_Controller"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid_dgmomglhqyhbjhmx",
            "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomglhqyhbjhmx-component",
                "viewModelId" : "dgmomglhqyhbjhmx-component-viewmodel"
              },
              "command" : {
                "id" : "df826fdb-9932-4b71-b47e-ecedaf466257",
                "label" : "dgmomglhqyhbjhmxAddItem1",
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
        } ],
        "externalComponents" : [ {
          "id" : "DedicatedQuantityList-wl7b-component",
          "uri" : "aab1dbc1-0a13-44ff-9476-ce79a4c2e324",
          "name" : "专用数量列表",
          "code" : "DedicatedQuantityList",
          "fileName" : "DedicatedQuantityList.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYHBJH/bo-dgmomglhqyhbjh-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYHBJH.DGMOMGLHQYHBJH.Front",
          "declarations" : {
            "events" : [ {
              "code" : "saveclick",
              "name" : "saveclick",
              "event" : "click",
              "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.toolBarItem-kel5",
              "params" : [ {
                "code" : "selectdata",
                "name" : "选中的数据",
                "value" : "{UISTATE~/#{root-component}/seldata}"
              } ],
              "type" : "controlEvent"
            } ],
            "commands" : [ ],
            "states" : [ {
              "code" : "selectdata",
              "name" : "selectdatas",
              "state" : "seldata",
              "path" : "root-viewmodel.seldata"
            } ]
          },
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_7797",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqyhbjh-front",
          "serviceUnitPath" : "DGMOMPT/DGMOMGL",
          "contentType" : "form"
        } ],
        "isComposedFrm" : true,
        "formrules" : [ ]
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