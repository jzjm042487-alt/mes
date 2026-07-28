{
  "Header" : {
    "Code" : "GSTZWH",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
    "CertId" : null,
    "Name" : "工时调整维护",
    "FileName" : "GSTZWH.frm",
    "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82",
    "Language" : null,
    "Extendable" : false,
    "ID" : "bad445a0-e98f-442e-aa2f-ac24c666ff00",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "6c5cdb16-fcad-451f-addc-47521a525384",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
      "Code" : "GSTZWH.frm",
      "Name" : "GSTZWH.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "bad445a0-e98f-442e-aa2f-ac24c666ff00",
    "Contents" : {
      "module" : {
        "id" : "GSTZWH",
        "code" : "GSTZWH",
        "name" : "工时调整维护",
        "caption" : "工时调整维护",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-10-15T07:29:17.077Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "887af368-15d1-4c23-ba9c-d30d141104b7",
          "eapiCode" : "GSTZWH_frm",
          "eapiName" : "工时调整维护_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "name" : "工时调整维护_frm",
          "id" : "15d2a636-2957-4d2d-a6c5-b18e2e464987",
          "variables" : [ ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/GSTZWH_frm",
          "sourceType" : "vo",
          "code" : "GSTZWH_frm",
          "entities" : [ {
            "name" : "班组派工单派工",
            "id" : "25113327-d2c1-4f34-bb43-ae7c3b859f75",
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
                "require" : true,
                "name" : "主键",
                "id" : "970141c3-b270-47ea-9ffb-83b674b3d1c8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "label" : "id",
                "bindingField" : "id",
                "bindingPath" : "id",
                "code" : "ID",
                "originalId" : "970141c3-b270-47ea-9ffb-83b674b3d1c8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "版本",
                "id" : "41286220-cce0-43f1-b921-d8ffbfc4aa82",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "label" : "version",
                "bindingField" : "version",
                "bindingPath" : "version",
                "code" : "Version",
                "originalId" : "41286220-cce0-43f1-b921-d8ffbfc4aa82"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "部件订单ID",
                "id" : "d6f9e5d7-eeb4-4909-957e-b9c195e6396f",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 1000,
                  "name" : "String"
                },
                "path" : "partOrderPlanId",
                "label" : "partOrderPlanId",
                "bindingField" : "partOrderPlanId",
                "bindingPath" : "partOrderPlanId",
                "code" : "partOrderPlanId",
                "originalId" : "d6f9e5d7-eeb4-4909-957e-b9c195e6396f"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "零件订单分批ID",
                "id" : "911906ad-32dc-4169-a168-ff43a77daa64",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "batchComponentOrderId",
                "label" : "batchComponentOrderId",
                "bindingField" : "batchComponentOrderId",
                "bindingPath" : "batchComponentOrderId",
                "code" : "batchComponentOrderId",
                "originalId" : "911906ad-32dc-4169-a168-ff43a77daa64"
              }, {
                "$type" : "ComplexField",
                "name" : "物料ID",
                "id" : "fcd2acfd-b0d5-4adb-9763-f431ae74660b",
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
                    "name" : "物料ID",
                    "id" : "4e8f83ec-f893-41f8-85c1-3ab45f5e5303",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "materialId.materialId",
                    "label" : "materialId",
                    "bindingField" : "materialId",
                    "bindingPath" : "materialId.materialId",
                    "code" : "materialId",
                    "originalId" : "4e8f83ec-f893-41f8-85c1-3ab45f5e5303"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "零件图号",
                    "id" : "175a3da5-7349-4690-a7a6-4c195e2c0d42",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "materialId.materialId_MomComponentDrawing",
                    "label" : "materialId_MomComponentDrawing",
                    "bindingField" : "materialId_materialId_MomComponentDrawing",
                    "bindingPath" : "materialId.materialId_MomComponentDrawing",
                    "code" : "MomComponentDrawing",
                    "originalId" : "175a3da5-7349-4690-a7a6-4c195e2c0d42"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "零件名称",
                    "id" : "59db90d8-ffca-482e-8425-05b6f8c6dc78",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "materialId.materialId_MomComponentName",
                    "label" : "materialId_MomComponentName",
                    "bindingField" : "materialId_materialId_MomComponentName",
                    "bindingPath" : "materialId.materialId_MomComponentName",
                    "code" : "MomComponentName",
                    "originalId" : "59db90d8-ffca-482e-8425-05b6f8c6dc78"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "材质",
                    "id" : "1142380a-7c94-4590-8754-d6495e198ca8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "materialId.materialId_MomMaterial",
                    "label" : "materialId_MomMaterial",
                    "bindingField" : "materialId_materialId_MomMaterial",
                    "bindingPath" : "materialId.materialId_MomMaterial",
                    "code" : "MomMaterial",
                    "originalId" : "1142380a-7c94-4590-8754-d6495e198ca8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "直径",
                    "id" : "20545033-fea9-452d-a445-f8e109db5846",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "materialId.materialId_MomDiameter",
                    "label" : "materialId_MomDiameter",
                    "bindingField" : "materialId_materialId_MomDiameter",
                    "bindingPath" : "materialId.materialId_MomDiameter",
                    "code" : "MomDiameter",
                    "originalId" : "20545033-fea9-452d-a445-f8e109db5846"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "壁厚",
                    "id" : "32af78a8-e7d3-410d-ba1b-8712cc17704e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "materialId.materialId_MomWallThickness",
                    "label" : "materialId_MomWallThickness",
                    "bindingField" : "materialId_materialId_MomWallThickness",
                    "bindingPath" : "materialId.materialId_MomWallThickness",
                    "code" : "MomWallThickness",
                    "originalId" : "32af78a8-e7d3-410d-ba1b-8712cc17704e"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "规格",
                    "id" : "70394597-dc11-4cac-9f02-ee82ec89ccfd",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "materialId.materialId_MomSpecification",
                    "label" : "materialId_MomSpecification",
                    "bindingField" : "materialId_materialId_MomSpecification",
                    "bindingPath" : "materialId.materialId_MomSpecification",
                    "code" : "MomSpecification",
                    "originalId" : "70394597-dc11-4cac-9f02-ee82ec89ccfd"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "长度",
                    "id" : "50d07f68-3d03-4a2a-9c72-fef200322fad",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "materialId.materialId_MomComponentLength",
                    "label" : "materialId_MomComponentLength",
                    "bindingField" : "materialId_materialId_MomComponentLength",
                    "bindingPath" : "materialId.materialId_MomComponentLength",
                    "code" : "MomComponentLength",
                    "originalId" : "50d07f68-3d03-4a2a-9c72-fef200322fad"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "宽度",
                    "id" : "6edeae5f-3737-4b9d-9e1a-b926c54cec53",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "materialId.materialId_MomComponentWidth",
                    "label" : "materialId_MomComponentWidth",
                    "bindingField" : "materialId_materialId_MomComponentWidth",
                    "bindingPath" : "materialId.materialId_MomComponentWidth",
                    "code" : "MomComponentWidth",
                    "originalId" : "6edeae5f-3737-4b9d-9e1a-b926c54cec53"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "高度",
                    "id" : "6566d599-b4be-4cc4-b276-6b5dc04f3f55",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "materialId.materialId_MomComponentHeight",
                    "label" : "materialId_MomComponentHeight",
                    "bindingField" : "materialId_materialId_MomComponentHeight",
                    "bindingPath" : "materialId.materialId_MomComponentHeight",
                    "code" : "MomComponentHeight",
                    "originalId" : "6566d599-b4be-4cc4-b276-6b5dc04f3f55"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "厚度",
                    "id" : "08236e1d-c00c-4979-b67f-e971fc61d1fa",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "materialId.materialId_MomThick",
                    "label" : "materialId_MomThick",
                    "bindingField" : "materialId_materialId_MomThick",
                    "bindingPath" : "materialId.materialId_MomThick",
                    "code" : "MomThick",
                    "originalId" : "08236e1d-c00c-4979-b67f-e971fc61d1fa"
                  } ],
                  "primary" : "materialId",
                  "entities" : [ ],
                  "displayName" : "物料管理实体",
                  "name" : "DgFgmBzComponent4e8f"
                },
                "path" : "materialId",
                "label" : "materialId",
                "bindingField" : "materialId",
                "bindingPath" : "materialId",
                "code" : "materialId",
                "originalId" : "fcd2acfd-b0d5-4adb-9763-f431ae74660b"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "零件清单ID",
                "id" : "5cf05843-3a3c-42a6-a58f-78bec80a343c",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "componentGid",
                "label" : "componentGid",
                "bindingField" : "componentGid",
                "bindingPath" : "componentGid",
                "code" : "componentGid",
                "originalId" : "5cf05843-3a3c-42a6-a58f-78bec80a343c"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "工艺路线明细ID",
                "id" : "00b79a5f-3cfa-4f7e-8c9e-71a79e57beb0",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "routingDetailId",
                "label" : "routingDetailId",
                "bindingField" : "routingDetailId",
                "bindingPath" : "routingDetailId",
                "code" : "routingDetailId",
                "originalId" : "00b79a5f-3cfa-4f7e-8c9e-71a79e57beb0"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "焊接任务ID",
                "id" : "4193ef28-f571-4672-b327-786740d8828c",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "weldingTaskId",
                "label" : "weldingTaskId",
                "bindingField" : "weldingTaskId",
                "bindingPath" : "weldingTaskId",
                "code" : "weldingTaskId",
                "originalId" : "4193ef28-f571-4672-b327-786740d8828c"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "WI文件ID",
                "id" : "6cca7f2d-1044-4037-9c18-432ae5081867",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "wiFileId",
                "label" : "wiFileId",
                "bindingField" : "wiFileId",
                "bindingPath" : "wiFileId",
                "code" : "wiFileId",
                "originalId" : "6cca7f2d-1044-4037-9c18-432ae5081867"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "热处理文件ID",
                "id" : "ae40ff7a-465c-42c7-806b-649b7ca0688c",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "heatTreatmentId",
                "label" : "heatTreatmentId",
                "bindingField" : "heatTreatmentId",
                "bindingPath" : "heatTreatmentId",
                "code" : "heatTreatmentId",
                "originalId" : "ae40ff7a-465c-42c7-806b-649b7ca0688c"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "工装ID",
                "id" : "ea4d0010-1865-4b3d-b3f9-19c7c78a270f",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "toolingId",
                "label" : "toolingId",
                "bindingField" : "toolingId",
                "bindingPath" : "toolingId",
                "code" : "toolingId",
                "originalId" : "ea4d0010-1865-4b3d-b3f9-19c7c78a270f"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "工种ID",
                "id" : "2543d859-5899-4415-8bc0-c531f5b85404",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "typeWorkId",
                "label" : "typeWorkId",
                "bindingField" : "typeWorkId",
                "bindingPath" : "typeWorkId",
                "code" : "typeWorkId",
                "originalId" : "2543d859-5899-4415-8bc0-c531f5b85404"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "设备类型ID",
                "id" : "e1dfe653-e348-4456-bb00-faf438c43cd9",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "deviceTypeId",
                "label" : "deviceTypeId",
                "bindingField" : "deviceTypeId",
                "bindingPath" : "deviceTypeId",
                "code" : "deviceTypeId",
                "originalId" : "e1dfe653-e348-4456-bb00-faf438c43cd9"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "质检表单ID",
                "id" : "b38d9b3e-a3bc-4a4f-8e6d-03adc783e175",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "qcFormId",
                "label" : "qcFormId",
                "bindingField" : "qcFormId",
                "bindingPath" : "qcFormId",
                "code" : "qcFormId",
                "originalId" : "b38d9b3e-a3bc-4a4f-8e6d-03adc783e175"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "检验标准ID",
                "id" : "4fa51c73-eedb-453d-b18f-3269b3596c47",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "inspectionStandardsId",
                "label" : "inspectionStandardsId",
                "bindingField" : "inspectionStandardsId",
                "bindingPath" : "inspectionStandardsId",
                "code" : "inspectionStandardsId",
                "originalId" : "4fa51c73-eedb-453d-b18f-3269b3596c47"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "批次号",
                "id" : "979315d4-5b83-4031-a969-7d80569884ee",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "batchNo",
                "label" : "batchNo",
                "bindingField" : "batchNo",
                "bindingPath" : "batchNo",
                "code" : "batchNo",
                "originalId" : "979315d4-5b83-4031-a969-7d80569884ee"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "计划数量",
                "id" : "b2151ede-4302-4edf-8115-bc903c13fe99",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 0,
                  "name" : "Number",
                  "precision" : 0
                },
                "path" : "qty",
                "label" : "qty",
                "bindingField" : "qty",
                "bindingPath" : "qty",
                "code" : "qty",
                "originalId" : "b2151ede-4302-4edf-8115-bc903c13fe99"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "已报数量",
                "id" : "6d88862f-52bc-4c25-89e3-3a8e9d3479bd",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "finishedNum",
                "label" : "finishedNum",
                "bindingField" : "finishedNum",
                "bindingPath" : "finishedNum",
                "code" : "finishedNum",
                "originalId" : "6d88862f-52bc-4c25-89e3-3a8e9d3479bd"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "报废数量",
                "id" : "f93ff084-911a-4a3f-964c-7b6d9227f49f",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 0,
                  "name" : "Number",
                  "precision" : 0
                },
                "path" : "wasteQty",
                "label" : "wasteQty",
                "bindingField" : "wasteQty",
                "bindingPath" : "wasteQty",
                "code" : "wasteQty",
                "originalId" : "f93ff084-911a-4a3f-964c-7b6d9227f49f"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "派工单生产类型(1手动派工（工艺工序）,2:APS，3:外协，4：外委,5:焊接)",
                "id" : "e66f6f45-acf2-4085-9ea0-2e87d83e3566",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "手动派工",
                    "value" : "SDPG"
                  }, {
                    "name" : "外协",
                    "value" : "WX"
                  }, {
                    "name" : "外委",
                    "value" : "WW"
                  }, {
                    "name" : "焊接",
                    "value" : "HJ"
                  }, {
                    "name" : "固定焊手动生成",
                    "value" : "GDH"
                  }, {
                    "name" : "工段计划自动生成",
                    "value" : "GDJH"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 5,
                    "name" : "String"
                  }
                },
                "path" : "dispatchType",
                "label" : "dispatchType",
                "bindingField" : "dispatchType",
                "bindingPath" : "dispatchType",
                "code" : "dispatchType",
                "originalId" : "e66f6f45-acf2-4085-9ea0-2e87d83e3566"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "派工单生产状态(0:未开工,1:已开工,2:已完工,11:已暂停)",
                "id" : "bd7ea45b-caa8-4243-ab5e-109f239a8903",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "未开工",
                    "value" : "WKG"
                  }, {
                    "name" : "已开工",
                    "value" : "YKG"
                  }, {
                    "name" : "已完工",
                    "value" : "YWG"
                  }, {
                    "name" : "已暂停",
                    "value" : "YZT"
                  }, {
                    "name" : "关闭",
                    "value" : "GB"
                  }, {
                    "name" : "结束",
                    "value" : "JS"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 5,
                    "name" : "String"
                  }
                },
                "path" : "productionStatus",
                "label" : "productionStatus",
                "bindingField" : "productionStatus",
                "bindingPath" : "productionStatus",
                "code" : "productionStatus",
                "originalId" : "bd7ea45b-caa8-4243-ab5e-109f239a8903"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "平衡状态（1：已平衡，2：未平衡）",
                "id" : "3d9ae9e6-9869-41c0-9cf1-84c643fb97e1",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "已平衡",
                    "value" : "YPH"
                  }, {
                    "name" : "未平衡",
                    "value" : "WPH"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 5,
                    "name" : "String"
                  }
                },
                "path" : "balanceStatus",
                "label" : "balanceStatus",
                "bindingField" : "balanceStatus",
                "bindingPath" : "balanceStatus",
                "code" : "balanceStatus",
                "originalId" : "3d9ae9e6-9869-41c0-9cf1-84c643fb97e1"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "项目名称",
                "id" : "1c4c0025-bc25-492b-9a5d-68d2ded0ab06",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "projectName",
                "label" : "projectName",
                "bindingField" : "projectName",
                "bindingPath" : "projectName",
                "code" : "projectName",
                "originalId" : "1c4c0025-bc25-492b-9a5d-68d2ded0ab06"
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
                "id" : "875a0fda-074b-4ade-afcf-3882825a386f",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "jobNumber",
                "label" : "jobNumber",
                "bindingField" : "jobNumber",
                "bindingPath" : "jobNumber",
                "code" : "jobNumber",
                "originalId" : "875a0fda-074b-4ade-afcf-3882825a386f"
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
                "id" : "d8b46e3b-0f31-4e6e-8205-a84bf534fda1",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "partsDrawingNumber",
                "label" : "partsDrawingNumber",
                "bindingField" : "partsDrawingNumber",
                "bindingPath" : "partsDrawingNumber",
                "code" : "partsDrawingNumber",
                "originalId" : "d8b46e3b-0f31-4e6e-8205-a84bf534fda1"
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
                "id" : "2a613d52-33ea-49f4-bfd2-a7afc0aa8874",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "partsDrawingName",
                "label" : "partsDrawingName",
                "bindingField" : "partsDrawingName",
                "bindingPath" : "partsDrawingName",
                "code" : "partsDrawingName",
                "originalId" : "2a613d52-33ea-49f4-bfd2-a7afc0aa8874"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "零件图号",
                "id" : "df733ad2-03f3-44d3-8f92-c24ee22e3af8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "componentDrawingNumber",
                "label" : "componentDrawingNumber",
                "bindingField" : "componentDrawingNumber",
                "bindingPath" : "componentDrawingNumber",
                "code" : "componentDrawingNumber",
                "originalId" : "df733ad2-03f3-44d3-8f92-c24ee22e3af8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "零件名称",
                "id" : "4015e52a-aae0-46dd-9f5e-e072fb0b8818",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "componentDrawingName",
                "label" : "componentDrawingName",
                "bindingField" : "componentDrawingName",
                "bindingPath" : "componentDrawingName",
                "code" : "componentDrawingName",
                "originalId" : "4015e52a-aae0-46dd-9f5e-e072fb0b8818"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "工序名称",
                "id" : "0c73fd36-f01a-428f-b9bf-147eb661bf63",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 2000,
                  "name" : "String"
                },
                "path" : "processName",
                "label" : "processName",
                "bindingField" : "processName",
                "bindingPath" : "processName",
                "code" : "processName",
                "originalId" : "0c73fd36-f01a-428f-b9bf-147eb661bf63"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "工序内容",
                "id" : "8447a03f-831b-42b9-a4b0-49a66d69dab6",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 2000,
                  "name" : "String"
                },
                "path" : "processContent",
                "label" : "processContent",
                "bindingField" : "processContent",
                "bindingPath" : "processContent",
                "code" : "processContent",
                "originalId" : "8447a03f-831b-42b9-a4b0-49a66d69dab6"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "工序编码",
                "id" : "0d619d23-fe77-4f55-bc80-2f7aa6f050af",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "processNo",
                "label" : "processNo",
                "bindingField" : "processNo",
                "bindingPath" : "processNo",
                "code" : "processNo",
                "originalId" : "0d619d23-fe77-4f55-bc80-2f7aa6f050af"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "工序序号",
                "id" : "54356f3a-c951-41e8-bf6e-94cc61f7c747",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 10,
                  "name" : "String"
                },
                "path" : "processSerialNumber",
                "label" : "processSerialNumber",
                "bindingField" : "processSerialNumber",
                "bindingPath" : "processSerialNumber",
                "code" : "processSerialNumber",
                "originalId" : "54356f3a-c951-41e8-bf6e-94cc61f7c747"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "单件工时(分钟)",
                "id" : "4a0c9aa9-b65b-408b-a8af-89f0bc3d2a87",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 10,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "singleManHour",
                "label" : "singleManHour",
                "bindingField" : "singleManHour",
                "bindingPath" : "singleManHour",
                "code" : "singleManHour",
                "originalId" : "4a0c9aa9-b65b-408b-a8af-89f0bc3d2a87"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "准结工时(分钟)",
                "id" : "21c12f6a-3155-4a3d-acb1-5a5c3afb3552",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 10,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "quasiManHour",
                "label" : "quasiManHour",
                "bindingField" : "quasiManHour",
                "bindingPath" : "quasiManHour",
                "code" : "quasiManHour",
                "originalId" : "21c12f6a-3155-4a3d-acb1-5a5c3afb3552"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "合计工时(分钟)",
                "id" : "7491b9bf-07d6-4822-bf0b-58940db690ca",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 10,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "baseTotalManHour",
                "label" : "baseTotalManHour",
                "bindingField" : "baseTotalManHour",
                "bindingPath" : "baseTotalManHour",
                "code" : "baseTotalManHour",
                "originalId" : "7491b9bf-07d6-4822-bf0b-58940db690ca"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "计划开始时间",
                "id" : "24afd4bf-cb0a-433a-a090-a4d8fb6368a8",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "beginDate",
                "label" : "beginDate",
                "bindingField" : "beginDate",
                "bindingPath" : "beginDate",
                "code" : "beginDate",
                "originalId" : "24afd4bf-cb0a-433a-a090-a4d8fb6368a8"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "计划结束时间",
                "id" : "1991b7da-ffa4-460a-ad23-218bdf176715",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "endDate",
                "label" : "endDate",
                "bindingField" : "endDate",
                "bindingPath" : "endDate",
                "code" : "endDate",
                "originalId" : "1991b7da-ffa4-460a-ad23-218bdf176715"
              }, {
                "$type" : "ComplexField",
                "name" : "创建和信息",
                "id" : "3db46a03-4e5e-4f5d-a47a-5a0ee1b8d09c",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo3db4",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建人",
                    "id" : "3db46a03-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "3db46a03-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "3db46a03-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "multiLanguage" : false,
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "3db46a03-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "code" : "LastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "3db46a03-4e5e-4f5d-a47a-5a0ee1b8d09c"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "是否已删除",
                "id" : "cb3feea4-a6fc-4fc2-a7c1-9510fb366c24",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "hasDeleted",
                "label" : "hasDeleted",
                "bindingField" : "hasDeleted",
                "bindingPath" : "hasDeleted",
                "code" : "hasDeleted",
                "originalId" : "cb3feea4-a6fc-4fc2-a7c1-9510fb366c24"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : true,
                "name" : "所属车间",
                "id" : "49c9b7a7-625f-47f2-8639-a88d578cfd87",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomWorkshopld",
                "label" : "momWorkshopld",
                "bindingField" : "momWorkshopld",
                "bindingPath" : "momWorkshopld",
                "code" : "MomWorkshopld",
                "originalId" : "49c9b7a7-625f-47f2-8639-a88d578cfd87"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "班计划状态",
                "id" : "1ab42a5e-8215-4ec7-bc83-00162b3b7e89",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "未做计划",
                    "value" : "N"
                  }, {
                    "name" : "已做部分计划",
                    "value" : "PART"
                  }, {
                    "name" : "已完成计划",
                    "value" : "Y"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  }
                },
                "path" : "planStatus",
                "label" : "planStatus",
                "bindingField" : "planStatus",
                "bindingPath" : "planStatus",
                "code" : "planStatus",
                "originalId" : "1ab42a5e-8215-4ec7-bc83-00162b3b7e89"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "已完成班计划数量",
                "id" : "a3f588fd-e22b-4f33-84bb-4f5c9cc62c89",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 0,
                  "name" : "Number",
                  "precision" : 0
                },
                "path" : "teamPlanFinishQty",
                "label" : "teamPlanFinishQty",
                "bindingField" : "teamPlanFinishQty",
                "bindingPath" : "teamPlanFinishQty",
                "code" : "teamPlanFinishQty",
                "originalId" : "a3f588fd-e22b-4f33-84bb-4f5c9cc62c89"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "aps当前排产数量",
                "id" : "ce862cf0-0c4b-4f2d-9778-be3eeb039ffd",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 0,
                  "name" : "Number",
                  "precision" : 0
                },
                "path" : "apsCurrentNum",
                "label" : "apsCurrentNum",
                "bindingField" : "apsCurrentNum",
                "bindingPath" : "apsCurrentNum",
                "code" : "apsCurrentNum",
                "originalId" : "ce862cf0-0c4b-4f2d-9778-be3eeb039ffd"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "结算状态",
                "id" : "866cb397-181c-47f7-b7ac-da2ed2691387",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "未结算",
                    "value" : "0"
                  }, {
                    "name" : "已结算",
                    "value" : "1"
                  }, {
                    "name" : "已驳回",
                    "value" : "2"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 5,
                    "name" : "String"
                  }
                },
                "path" : "SettleAccountStatus",
                "label" : "settleAccountStatus",
                "bindingField" : "settleAccountStatus",
                "bindingPath" : "settleAccountStatus",
                "code" : "SettleAccountStatus",
                "originalId" : "866cb397-181c-47f7-b7ac-da2ed2691387"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "审批状态",
                "id" : "c6ca531b-3367-400f-bf80-290c9dd7d9ac",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "待审核",
                    "value" : "0"
                  }, {
                    "name" : "撤销",
                    "value" : "1"
                  }, {
                    "name" : "驳回",
                    "value" : "2"
                  }, {
                    "name" : "生产中",
                    "value" : "3"
                  }, {
                    "name" : "已完成",
                    "value" : "4"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 5,
                    "name" : "String"
                  }
                },
                "path" : "checkStatus",
                "label" : "checkStatus",
                "bindingField" : "checkStatus",
                "bindingPath" : "checkStatus",
                "code" : "checkStatus",
                "originalId" : "c6ca531b-3367-400f-bf80-290c9dd7d9ac"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "备注",
                "id" : "51829fa0-1c4f-486d-adc8-5643390c8176",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 500,
                  "name" : "String"
                },
                "path" : "remark",
                "label" : "remark",
                "bindingField" : "remark",
                "bindingPath" : "remark",
                "code" : "remark",
                "originalId" : "51829fa0-1c4f-486d-adc8-5643390c8176"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "驳回原因",
                "id" : "a5914651-5896-428a-9ff8-7d6c3a84f995",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 500,
                  "name" : "String"
                },
                "path" : "reason",
                "label" : "reason",
                "bindingField" : "reason",
                "bindingPath" : "reason",
                "code" : "reason",
                "originalId" : "a5914651-5896-428a-9ff8-7d6c3a84f995"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "弯管图号",
                "id" : "717f2d11-e41f-44c5-be42-dee2297513cc",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "elbowDrawingNumber",
                "label" : "elbowDrawingNumber",
                "bindingField" : "elbowDrawingNumber",
                "bindingPath" : "elbowDrawingNumber",
                "code" : "elbowDrawingNumber",
                "originalId" : "717f2d11-e41f-44c5-be42-dee2297513cc"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "零件订单类型",
                "id" : "5a0d581b-6fe4-4a63-963d-0e9de3929a0b",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "常规",
                    "value" : "0"
                  }, {
                    "name" : "次大屏",
                    "value" : "1"
                  }, {
                    "name" : "小屏",
                    "value" : "2"
                  }, {
                    "name" : "孔组件",
                    "value" : "3"
                  }, {
                    "name" : "挖孔",
                    "value" : "4"
                  }, {
                    "name" : "备料",
                    "value" : "5"
                  }, {
                    "name" : "拼法订单",
                    "value" : "6"
                  }, {
                    "name" : "备用-暂无",
                    "value" : "7"
                  }, {
                    "name" : "固定焊订单",
                    "value" : "8"
                  }, {
                    "name" : "对接焊任务",
                    "value" : "9"
                  }, {
                    "name" : "角焊缝任务",
                    "value" : "10"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  }
                },
                "path" : "componentType",
                "label" : "componentType",
                "bindingField" : "componentType",
                "bindingPath" : "componentType",
                "code" : "componentType",
                "originalId" : "5a0d581b-6fe4-4a63-963d-0e9de3929a0b"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "弯管ID",
                "id" : "73e92a54-d299-4a7d-99b5-c70723374253",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "elBowId",
                "label" : "elBowId",
                "bindingField" : "elBowId",
                "bindingPath" : "elBowId",
                "code" : "elBowId",
                "originalId" : "73e92a54-d299-4a7d-99b5-c70723374253"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "材质(人工设置)",
                "id" : "afef2856-7c66-48ca-b5cb-4689a73b9f43",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "mrl",
                "label" : "mrl",
                "bindingField" : "mrl",
                "bindingPath" : "mrl",
                "code" : "mrl",
                "originalId" : "afef2856-7c66-48ca-b5cb-4689a73b9f43"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "壁厚(人工设置)",
                "id" : "d651c99a-cd53-4c4d-a6e8-08ccedb67c15",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "wallthick",
                "label" : "wallthick",
                "bindingField" : "wallthick",
                "bindingPath" : "wallthick",
                "code" : "wallthick",
                "originalId" : "d651c99a-cd53-4c4d-a6e8-08ccedb67c15"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "直径(人工设置)",
                "id" : "eb57ebf2-44d0-478c-9cbb-fccd9c6255a2",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "diameter",
                "label" : "diameter",
                "bindingField" : "diameter",
                "bindingPath" : "diameter",
                "code" : "diameter",
                "originalId" : "eb57ebf2-44d0-478c-9cbb-fccd9c6255a2"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "质检点类型(H/W)",
                "id" : "af53e918-f875-42fd-88e8-39905987b572",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "H",
                    "value" : "0"
                  }, {
                    "name" : "W",
                    "value" : "1"
                  }, {
                    "name" : "未知",
                    "value" : "9"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 100,
                    "name" : "String"
                  }
                },
                "path" : "qcPointType",
                "label" : "qcPointType",
                "bindingField" : "qcPointType",
                "bindingPath" : "qcPointType",
                "code" : "qcPointType",
                "originalId" : "af53e918-f875-42fd-88e8-39905987b572"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "抽检质检表单id",
                "id" : "2d597faa-cca0-4298-9928-0b202698e61a",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "spotQcTemplateId",
                "label" : "spotQcTemplateId",
                "bindingField" : "spotQcTemplateId",
                "bindingPath" : "spotQcTemplateId",
                "code" : "spotQcTemplateId",
                "originalId" : "2d597faa-cca0-4298-9928-0b202698e61a"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "专检质检表单id",
                "id" : "299e9a86-69b2-4b00-9146-c3ae1cf5a353",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "specialQcTemplateId",
                "label" : "specialQcTemplateId",
                "bindingField" : "specialQcTemplateId",
                "bindingPath" : "specialQcTemplateId",
                "code" : "specialQcTemplateId",
                "originalId" : "299e9a86-69b2-4b00-9146-c3ae1cf5a353"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "自检质检表单id",
                "id" : "ee814ba0-0501-45de-b356-da43b994cb11",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "selfQcTemplateId",
                "label" : "selfQcTemplateId",
                "bindingField" : "selfQcTemplateId",
                "bindingPath" : "selfQcTemplateId",
                "code" : "selfQcTemplateId",
                "originalId" : "ee814ba0-0501-45de-b356-da43b994cb11"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "首检质检表单id",
                "id" : "5b9d9d85-b32a-4d41-a91f-2eaaaf4e43ed",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "firstQcTemplateId",
                "label" : "firstQcTemplateId",
                "bindingField" : "firstQcTemplateId",
                "bindingPath" : "firstQcTemplateId",
                "code" : "firstQcTemplateId",
                "originalId" : "5b9d9d85-b32a-4d41-a91f-2eaaaf4e43ed"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "互检质检表单id",
                "id" : "156e11a6-692b-4c81-81a9-7f40e911becc",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 100,
                  "name" : "String"
                },
                "path" : "mutualQcTemplateId",
                "label" : "mutualQcTemplateId",
                "bindingField" : "mutualQcTemplateId",
                "bindingPath" : "mutualQcTemplateId",
                "code" : "mutualQcTemplateId",
                "originalId" : "156e11a6-692b-4c81-81a9-7f40e911becc"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "下发集控",
                "id" : "d400c5f7-47b0-43f5-afa6-9e2c0d467975",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "不需要",
                    "value" : "0"
                  }, {
                    "name" : "需要",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 5,
                    "name" : "String"
                  }
                },
                "path" : "xfjk",
                "label" : "xfjk",
                "bindingField" : "xfjk",
                "bindingPath" : "xfjk",
                "code" : "xfjk",
                "originalId" : "d400c5f7-47b0-43f5-afa6-9e2c0d467975"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "是否余料",
                "id" : "16cdc407-98bc-463e-9479-557b88ef6780",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "否",
                    "value" : "0"
                  }, {
                    "name" : "是",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 5,
                    "name" : "String"
                  }
                },
                "path" : "momStockDemand",
                "label" : "momStockDemand",
                "bindingField" : "momStockDemand",
                "bindingPath" : "momStockDemand",
                "code" : "momStockDemand",
                "originalId" : "16cdc407-98bc-463e-9479-557b88ef6780"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "任务组",
                "id" : "db67424f-5569-4791-9973-de99b6cf9c0a",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 255,
                  "name" : "String"
                },
                "path" : "momTaskGroup",
                "label" : "momTaskGroup",
                "bindingField" : "momTaskGroup",
                "bindingPath" : "momTaskGroup",
                "code" : "momTaskGroup",
                "originalId" : "db67424f-5569-4791-9973-de99b6cf9c0a"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "撤回总数",
                "id" : "97f5911c-ad34-4786-a3f3-9e39caf35e8d",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 0,
                  "name" : "Number",
                  "precision" : 0
                },
                "path" : "chnumber",
                "label" : "chnumber",
                "bindingField" : "chnumber",
                "bindingPath" : "chnumber",
                "code" : "chnumber",
                "originalId" : "97f5911c-ad34-4786-a3f3-9e39caf35e8d"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "报工人员",
                "id" : "28d21ec2-6abd-47ca-b1c0-3328d9e92909",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 4000,
                  "name" : "String"
                },
                "path" : "reportingWorker",
                "label" : "reportingWorker",
                "bindingField" : "reportingWorker",
                "bindingPath" : "reportingWorker",
                "code" : "reportingWorker",
                "originalId" : "28d21ec2-6abd-47ca-b1c0-3328d9e92909"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "检查人员",
                "id" : "76cd696a-36c7-4796-a406-a402e8115d54",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 4000,
                  "name" : "String"
                },
                "path" : "qualityInspectors",
                "label" : "qualityInspectors",
                "bindingField" : "qualityInspectors",
                "bindingPath" : "qualityInspectors",
                "code" : "qualityInspectors",
                "originalId" : "76cd696a-36c7-4796-a406-a402e8115d54"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "流程号",
                "id" : "3b683989-3012-4b8f-bfd7-c2a58ebea042",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomCodeNumber",
                "label" : "momCodeNumber",
                "bindingField" : "momCodeNumber",
                "bindingPath" : "momCodeNumber",
                "code" : "MomCodeNumber",
                "originalId" : "3b683989-3012-4b8f-bfd7-c2a58ebea042"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "multiLanguage" : false,
                "require" : false,
                "name" : "调整工时",
                "id" : "c88e7e27-68e5-4eab-826e-2908c609053d",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomActualHour",
                "label" : "momActualHour",
                "bindingField" : "momActualHour",
                "bindingPath" : "momActualHour",
                "code" : "MomActualHour",
                "originalId" : "c88e7e27-68e5-4eab-826e-2908c609053d"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "流程号编制明细id",
                "id" : "dc18af17-2e08-4f35-9954-a7d33880ba87",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "Mombhbzmx",
                "label" : "mombhbzmx",
                "code" : "Mombhbzmx",
                "bindingField" : "mombhbzmx",
                "bindingPath" : "mombhbzmx",
                "originalId" : "dc18af17-2e08-4f35-9954-a7d33880ba87"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "displayName" : "班组派工单派工",
              "name" : "dispatchOrder"
            },
            "label" : "dispatchOrders",
            "code" : "dispatchOrder"
          } ]
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "GSTZWH_state_machine",
          "name" : "工时调整维护_frm",
          "uri" : "4e230ccb-a031-40f0-94a4-f79ca00587d1",
          "code" : "GSTZWH_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "班组派工单派工",
          "fields" : [ ],
          "stateMachine" : "GSTZWH_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "code" : "Load1",
            "name" : "加载列表数据",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create",
              "defaultValue" : null
            } ],
            "handlerName" : "Add",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Save",
              "defaultValue" : null
            }, {
              "name" : "commandName",
              "shownName" : "保存后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "frameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "successMsg",
              "shownName" : "保存成功提示信息",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Save",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel",
              "defaultValue" : null
            }, {
              "name" : "loadCmdName",
              "shownName" : "取消后回调方法",
              "value" : "",
              "defaultValue" : null
            }, {
              "name" : "loadCmdFrameId",
              "shownName" : "目标组件",
              "value" : "",
              "defaultValue" : null
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            }, {
              "name" : "ifSave",
              "shownName" : "是否保存",
              "value" : "{STATEMACHINE~/renderStates/canEdit}",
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
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "aaf3b532-d9a8-46fc-aaa1-a3384e9d364b",
            "code" : "rootviewmodelFilter1",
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
            "id" : "02858c82-f5cd-4631-bbf5-be0eb5694ab9",
            "code" : "rootviewmodelClose1",
            "name" : "关闭1",
            "params" : [ ],
            "handlerName" : "Close",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "d9cf01b2-a855-4ae9-8862-34fc20309daa",
            "code" : "rootviewmodelsave1",
            "name" : "保存1",
            "params" : [ ],
            "handlerName" : "save",
            "cmpId" : "e11a8720-aa44-4e99-b920-75628035dc28",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          } ],
          "states" : [ {
            "id" : "dea71e6b-3dbb-4751-809b-6a1202c56ec5",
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
          "name" : "班组派工单派工",
          "fields" : [ {
            "type" : "Form",
            "id" : "875a0fda-074b-4ade-afcf-3882825a386f",
            "fieldName" : "jobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "d8b46e3b-0f31-4e6e-8205-a84bf534fda1",
            "fieldName" : "partsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "df733ad2-03f3-44d3-8f92-c24ee22e3af8",
            "fieldName" : "componentDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "0c73fd36-f01a-428f-b9bf-147eb661bf63",
            "fieldName" : "processName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "0d619d23-fe77-4f55-bc80-2f7aa6f050af",
            "fieldName" : "processNo",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "7491b9bf-07d6-4822-bf0b-58940db690ca",
            "fieldName" : "baseTotalManHour",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "原工时（min）",
              "readonly" : true,
              "type" : {
                "precision" : 0
              }
            }
          }, {
            "type" : "Form",
            "id" : "3b683989-3012-4b8f-bfd7-c2a58ebea042",
            "fieldName" : "momCodeNumber",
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
            "id" : "c88e7e27-68e5-4eab-826e-2908c609053d",
            "fieldName" : "momActualHour",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "editor" : {
                "minValue" : 0
              },
              "name" : "调整工时(min)",
              "require" : false
            }
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "rootviewmodelFilter1",
              "defaultValue" : null
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}",
              "defaultValue" : null
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "data-grid-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : true,
            "pageSize" : 20,
            "pageList" : "10,20,30,50,100"
          },
          "enableValidation" : true,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "Load1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-container-ykat",
              "type" : "Section",
              "appearance" : {
                "class" : "f-section-scheme f-section-in-managelist"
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
              "showHeader" : false,
              "headerTemplate" : "",
              "titleTemplate" : "",
              "extendedHeaderAreaTemplate" : "",
              "toolbarTemplate" : "",
              "extendedAreaTemplate" : "",
              "contents" : [ {
                "id" : "query-scheme-ykat",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "875a0fda-074b-4ade-afcf-3882825a386f",
                  "labelCode" : "jobNumber",
                  "code" : "jobNumber",
                  "name" : "工号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "875a0fda-074b-4ade-afcf-3882825a386f",
                    "controltype" : "text",
                    "require" : false,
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
                  "id" : "d8b46e3b-0f31-4e6e-8205-a84bf534fda1",
                  "labelCode" : "partsDrawingNumber",
                  "code" : "partsDrawingNumber",
                  "name" : "部件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d8b46e3b-0f31-4e6e-8205-a84bf534fda1",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "0d619d23-fe77-4f55-bc80-2f7aa6f050af",
                  "labelCode" : "processNo",
                  "code" : "processNo",
                  "name" : "工序编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "0d619d23-fe77-4f55-bc80-2f7aa6f050af",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "3b683989-3012-4b8f-bfd7-c2a58ebea042",
                  "labelCode" : "MomCodeNumber",
                  "code" : "MomCodeNumber",
                  "name" : "流程号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "3b683989-3012-4b8f-bfd7-c2a58ebea042",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "0c73fd36-f01a-428f-b9bf-147eb661bf63",
                  "labelCode" : "processName",
                  "code" : "processName",
                  "name" : "工序名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "0c73fd36-f01a-428f-b9bf-147eb661bf63",
                    "controltype" : "text",
                    "require" : false,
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
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "875a0fda-074b-4ade-afcf-3882825a386f",
                  "labelCode" : "jobNumber",
                  "code" : "jobNumber",
                  "name" : "工号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "875a0fda-074b-4ade-afcf-3882825a386f",
                    "controltype" : "text",
                    "require" : false,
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
                  "id" : "d8b46e3b-0f31-4e6e-8205-a84bf534fda1",
                  "labelCode" : "partsDrawingNumber",
                  "code" : "partsDrawingNumber",
                  "name" : "部件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "d8b46e3b-0f31-4e6e-8205-a84bf534fda1",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "0d619d23-fe77-4f55-bc80-2f7aa6f050af",
                  "labelCode" : "processNo",
                  "code" : "processNo",
                  "name" : "工序编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "0d619d23-fe77-4f55-bc80-2f7aa6f050af",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "0c73fd36-f01a-428f-b9bf-147eb661bf63",
                  "labelCode" : "processName",
                  "code" : "processName",
                  "name" : "工序名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "0c73fd36-f01a-428f-b9bf-147eb661bf63",
                    "controltype" : "text",
                    "require" : false,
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
                  "id" : "3b683989-3012-4b8f-bfd7-c2a58ebea042",
                  "labelCode" : "MomCodeNumber",
                  "code" : "MomCodeNumber",
                  "name" : "流程号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "3b683989-3012-4b8f-bfd7-c2a58ebea042",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "formId" : "GSTZWH",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "isControlInline" : true,
                "visible" : true,
                "onQuery" : "rootviewmodelFilter1",
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选"
              } ],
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'工时调整维护'}}</h4>"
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
                    "visible" : true,
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "text" : "保存",
                    "visible" : true,
                    "click" : "rootviewmodelsave1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "text" : "取消",
                    "visible" : true,
                    "click" : "rootviewmodelClose1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : false,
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
            "enableAccordion" : "true",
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
              "dataSource" : "dispatchOrders",
              "fields" : [ {
                "id" : "jobNumber_875a0fda_q4lc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "captionTemplate" : null,
                "dataField" : "jobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "jobNumber",
                  "field" : "875a0fda-074b-4ade-afcf-3882825a386f",
                  "fullPath" : "jobNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "jobNumber_875a0fda_py5z",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "工号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "jobNumber",
                    "field" : "875a0fda-074b-4ade-afcf-3882825a386f"
                  },
                  "readonly" : false,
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
                  "path" : "jobNumber",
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
                "id" : "partsDrawingNumber_d8b46e3b_qmeu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "captionTemplate" : null,
                "dataField" : "partsDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "partsDrawingNumber",
                  "field" : "d8b46e3b-0f31-4e6e-8205-a84bf534fda1",
                  "fullPath" : "partsDrawingNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "partsDrawingNumber_d8b46e3b_9nu9",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "部件图号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "partsDrawingNumber",
                    "field" : "d8b46e3b-0f31-4e6e-8205-a84bf534fda1"
                  },
                  "readonly" : false,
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
                  "path" : "partsDrawingNumber",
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
                "id" : "componentDrawingNumber_df733ad2_tc2n",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "captionTemplate" : null,
                "dataField" : "componentDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "componentDrawingNumber",
                  "field" : "df733ad2-03f3-44d3-8f92-c24ee22e3af8",
                  "fullPath" : "componentDrawingNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "componentDrawingNumber_df733ad2_ebqt",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件图号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "componentDrawingNumber",
                    "field" : "df733ad2-03f3-44d3-8f92-c24ee22e3af8"
                  },
                  "readonly" : false,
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
                  "path" : "componentDrawingNumber",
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
                "id" : "momCodeNumber_3b683989_0gcd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "流程号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCodeNumber",
                  "field" : "3b683989-3012-4b8f-bfd7-c2a58ebea042",
                  "fullPath" : "MomCodeNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momCodeNumber",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momCodeNumber_3b683989_fl3k",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "流程号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momCodeNumber",
                    "field" : "3b683989-3012-4b8f-bfd7-c2a58ebea042",
                    "fullPath" : "MomCodeNumber"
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
                  "path" : "momCodeNumber",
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
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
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
                "id" : "processNo_0d619d23_pcu7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序编码",
                "captionTemplate" : null,
                "dataField" : "processNo",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "processNo",
                  "field" : "0d619d23-fe77-4f55-bc80-2f7aa6f050af",
                  "fullPath" : "processNo"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "processNo_0d619d23_itty",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "工序编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "processNo",
                    "field" : "0d619d23-fe77-4f55-bc80-2f7aa6f050af"
                  },
                  "readonly" : false,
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
                  "path" : "processNo",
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
                "id" : "processName_0c73fd36_zzyw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序名称",
                "captionTemplate" : null,
                "dataField" : "processName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "processName",
                  "field" : "0c73fd36-f01a-428f-b9bf-147eb661bf63",
                  "fullPath" : "processName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "processName_0c73fd36_ge90",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "工序名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "processName",
                    "field" : "0c73fd36-f01a-428f-b9bf-147eb661bf63"
                  },
                  "readonly" : false,
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 2000,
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
                  "path" : "processName",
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
                "id" : "baseTotalManHour_7491b9bf_j26j",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "原工时（min）",
                "captionTemplate" : null,
                "dataField" : "baseTotalManHour",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "baseTotalManHour",
                  "field" : "7491b9bf-07d6-4822-bf0b-58940db690ca",
                  "fullPath" : "baseTotalManHour"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "baseTotalManHour_7491b9bf_benc",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "原工时（min）",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "baseTotalManHour",
                    "field" : "7491b9bf-07d6-4822-bf0b-58940db690ca"
                  },
                  "readonly" : false,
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
                  "maxLength" : 10,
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
                  "path" : "baseTotalManHour",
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
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : ""
              }, {
                "id" : "momActualHour_c88e7e27_g51i",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "调整工时(min)",
                "binding" : {
                  "type" : "Form",
                  "path" : "momActualHour",
                  "field" : "c88e7e27-68e5-4eab-826e-2908c609053d",
                  "fullPath" : "MomActualHour"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : false,
                "dataField" : "momActualHour",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momActualHour_c88e7e27_rnxo",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "调整工时(min)",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momActualHour",
                    "field" : "c88e7e27-68e5-4eab-826e-2908c609053d",
                    "fullPath" : "MomActualHour"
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
                  "path" : "momActualHour",
                  "readonly" : false,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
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
                "captionTipStyler" : ""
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
              "onSelectionChange" : null,
              "fieldEditable" : true,
              "appendRow" : null,
              "disable" : false,
              "fitColumns" : true,
              "autoFitColumns" : false,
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
              "editable" : "viewModel.stateMachine['editable']",
              "pagination" : true,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : false,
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
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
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
          "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "EditableListController.webcmd",
          "refedHandlers" : [ {
            "host" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
            "handler" : "Load"
          }, {
            "host" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
            "handler" : "Add"
          }, {
            "host" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
            "handler" : "Edit"
          }, {
            "host" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
            "handler" : "Save"
          }, {
            "host" : "c011b77d-5baf-49be-b35a-19e89d69134f",
            "handler" : "Cancel"
          }, {
            "host" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
            "handler" : "Remove"
          }, {
            "host" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
            "handler" : "ChangePage"
          }, {
            "host" : "02858c82-f5cd-4631-bbf5-be0eb5694ab9",
            "handler" : "Close"
          } ],
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "aaf3b532-d9a8-46fc-aaa1-a3384e9d364b",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "e11a8720-aa44-4e99-b920-75628035dc28",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "GSTZWH_frm_Controller.webcmd",
          "refedHandlers" : [ {
            "host" : "d9cf01b2-a855-4ae9-8862-34fc20309daa",
            "handler" : "save"
          } ],
          "code" : "GSTZWH_frm_Controller",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-dgmomglhqysczxbzbg-front",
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
            "path" : "root-component.root-layout.page-header.header-nav.page-header-toolbar.button-save",
            "params" : [ ],
            "type" : "controlEvent"
          } ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "bad445a0-e98f-442e-aa2f-ac24c666ff00",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-ykat",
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
                "id" : "aaf3b532-d9a8-46fc-aaa1-a3384e9d364b",
                "label" : "rootviewmodelFilter1",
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
                "id" : "d61e870d-464e-4f68-9a70-2dd1da750c59",
                "label" : "Add1",
                "name" : "新增一条数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Create",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "dd1a68e5-f404-4c07-81ab-77e3cb545c4f",
                "label" : "Edit1",
                "name" : "编辑当前数据",
                "handlerName" : "Edit",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Edit",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "d9cf01b2-a855-4ae9-8862-34fc20309daa",
                "label" : "rootviewmodelsave1",
                "name" : "保存1",
                "handlerName" : "save",
                "params" : [ ],
                "cmpId" : "e11a8720-aa44-4e99-b920-75628035dc28",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "e11a8720-aa44-4e99-b920-75628035dc28",
                "label" : "GSTZWH_frm_Controller",
                "name" : "工时调整维护_frm_Controller"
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
                "id" : "02858c82-f5cd-4631-bbf5-be0eb5694ab9",
                "label" : "rootviewmodelClose1",
                "name" : "关闭1",
                "handlerName" : "Close",
                "params" : [ ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : true,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "9a011b2d-27e3-4e8f-b86d-46c58e5abffe",
                "label" : "Remove1",
                "name" : "删除当前数据",
                "handlerName" : "Remove",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}",
                  "defaultValue" : null
                }, {
                  "name" : "ifSave",
                  "shownName" : "是否保存",
                  "value" : "{STATEMACHINE~/renderStates/canEdit}",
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
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "279090c9-553d-4936-b1ab-c485ec7e92fc",
                "label" : "Load1",
                "name" : "加载列表数据",
                "handlerName" : "Load",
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
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "rootviewmodelFilter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
                "id" : "cc60a94a-68e9-43b2-9252-95e057e1279a",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "rootviewmodelFilter1",
                  "defaultValue" : null
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}",
                  "defaultValue" : null
                } ],
                "cmpId" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "d7ce1ba6-49c7-4a27-805f-f78f42e72725",
                "label" : "EditableListController",
                "name" : "可编辑列表控制器"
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}