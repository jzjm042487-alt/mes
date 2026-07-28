{
  "Header" : {
    "Code" : "GSSHList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
    "CertId" : null,
    "Name" : "工时调整审核列表",
    "FileName" : "GSSHList.frm",
    "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82",
    "Language" : null,
    "Extendable" : false,
    "ID" : "632e807a-63da-4cc0-ad36-ba9d564461ea",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "d6fceedc-d516-485d-9b87-5dc450ad022b",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
      "Code" : "GSSHList.frm",
      "Name" : "GSSHList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "632e807a-63da-4cc0-ad36-ba9d564461ea",
    "Contents" : {
      "module" : {
        "id" : "GSSHList",
        "code" : "GSSHList",
        "name" : "工时调整审核列表",
        "caption" : "工时调整审核列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2024-10-18T01:27:05.199Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "dd049cb7-4cd1-4e73-9c80-04e87b14ea37",
          "eapiCode" : "GSSHList_frm",
          "eapiName" : "工时调整审核列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "voPath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
          "name" : "工时调整审核列表_frm",
          "id" : "43e41b92-5efb-4538-a8e6-ec6519fb5c04",
          "variables" : [ ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/GSSHList_frm",
          "sourceType" : "vo",
          "code" : "GSSHList_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "entities" : [ {
            "name" : "工时配置表",
            "id" : "9c12b088-0a17-46da-8938-b01eaf3299db",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : true,
                "multiLanguage" : false,
                "name" : "主键",
                "id" : "09fe87a6-b478-49cd-bb9a-2c8fa2cc6950",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "label" : "id",
                "originalId" : "09fe87a6-b478-49cd-bb9a-2c8fa2cc6950",
                "code" : "ID",
                "bindingPath" : "id",
                "bindingField" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "版本",
                "id" : "5f983ef5-a6dd-4bb8-b9cd-2f5090ba8d88",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "label" : "version",
                "originalId" : "5f983ef5-a6dd-4bb8-b9cd-2f5090ba8d88",
                "code" : "Version",
                "bindingPath" : "version",
                "bindingField" : "version"
              }, {
                "$type" : "ComplexField",
                "name" : "数据新增和更新的人和时间",
                "id" : "10aaa4ec-22a6-4206-b91c-c2bf11d35f37",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo10aa",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "创建人",
                    "id" : "10aaa4ec-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "code" : "CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy",
                    "bindingField" : "momCreateEdit_CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "创建时间",
                    "id" : "10aaa4ec-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "code" : "CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn",
                    "bindingField" : "momCreateEdit_CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "最后修改人",
                    "id" : "10aaa4ec-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "code" : "LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "最后修改时间",
                    "id" : "10aaa4ec-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "code" : "LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "10aaa4ec-22a6-4206-b91c-c2bf11d35f37",
                "code" : "MomCreateEdit",
                "bindingPath" : "momCreateEdit",
                "bindingField" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "CheckBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "711122c8-b72b-423a-9eeb-80fd05f40d87",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "711122c8-b72b-423a-9eeb-80fd05f40d87",
                "code" : "MomDataState",
                "bindingPath" : "momDataState",
                "bindingField" : "momDataState"
              }, {
                "$type" : "ComplexField",
                "name" : "派工单Id",
                "id" : "5fda66c2-71f1-4794-a37e-769e5946a685",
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
                    "name" : "派工单Id",
                    "id" : "3aa22b5b-f042-4db2-968f-10269976497f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId",
                    "label" : "momDispatcherOrderId",
                    "originalId" : "3aa22b5b-f042-4db2-968f-10269976497f",
                    "code" : "MomDispatcherOrderId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId",
                    "bindingField" : "momDispatcherOrderId"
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
                    "id" : "2fcfb8d7-65ec-4dbd-b435-e59c441836f5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_ID",
                    "label" : "momDispatcherOrderId_ID",
                    "originalId" : "2fcfb8d7-65ec-4dbd-b435-e59c441836f5",
                    "code" : "ID",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_ID",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "零件订单分批ID",
                    "id" : "a9ab8278-1f56-4191-89f2-7052c011587d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_batchComponentOrderId",
                    "label" : "momDispatcherOrderId_batchComponentOrderId",
                    "originalId" : "a9ab8278-1f56-4191-89f2-7052c011587d",
                    "code" : "batchComponentOrderId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_batchComponentOrderId",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_batchComponentOrderId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "部件订单ID",
                    "id" : "20b2ff4a-065f-47ab-adb9-7c8a759924d3",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_partOrderPlanId",
                    "label" : "momDispatcherOrderId_partOrderPlanId",
                    "originalId" : "20b2ff4a-065f-47ab-adb9-7c8a759924d3",
                    "code" : "partOrderPlanId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_partOrderPlanId",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_partOrderPlanId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "物料ID",
                    "id" : "937d707c-e04a-4788-9f92-7b28582f3f5d",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_materialId",
                    "label" : "momDispatcherOrderId_materialId",
                    "originalId" : "937d707c-e04a-4788-9f92-7b28582f3f5d",
                    "code" : "materialId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_materialId",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_materialId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "零件清单ID",
                    "id" : "356836a6-7138-4c1e-8c43-559df39190df",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_componentGid",
                    "label" : "momDispatcherOrderId_componentGid",
                    "originalId" : "356836a6-7138-4c1e-8c43-559df39190df",
                    "code" : "componentGid",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_componentGid",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_componentGid"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工艺路线明细ID",
                    "id" : "6819abd0-45bd-45e0-921e-7ab2b0dae9f4",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_routingDetailId",
                    "label" : "momDispatcherOrderId_routingDetailId",
                    "originalId" : "6819abd0-45bd-45e0-921e-7ab2b0dae9f4",
                    "code" : "routingDetailId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_routingDetailId",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_routingDetailId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "焊接任务ID",
                    "id" : "1e7c687f-f36e-406a-830e-6456de9059fb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_weldingTaskId",
                    "label" : "momDispatcherOrderId_weldingTaskId",
                    "originalId" : "1e7c687f-f36e-406a-830e-6456de9059fb",
                    "code" : "weldingTaskId",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_weldingTaskId",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_weldingTaskId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "批次号",
                    "id" : "19247bf8-3196-4dbb-89c6-1f9d156777df",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_batchNo",
                    "label" : "momDispatcherOrderId_batchNo",
                    "originalId" : "19247bf8-3196-4dbb-89c6-1f9d156777df",
                    "code" : "batchNo",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_batchNo",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_batchNo"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "计划数量",
                    "id" : "d9f44cb9-03db-4e19-a384-4f0f01ef8236",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_qty",
                    "label" : "momDispatcherOrderId_qty",
                    "originalId" : "d9f44cb9-03db-4e19-a384-4f0f01ef8236",
                    "code" : "qty",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_qty",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_qty"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "已报数量",
                    "id" : "c905fdd9-18be-4a04-8197-95b7b8d8d55e",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_finishedNum",
                    "label" : "momDispatcherOrderId_finishedNum",
                    "originalId" : "c905fdd9-18be-4a04-8197-95b7b8d8d55e",
                    "code" : "finishedNum",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_finishedNum",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_finishedNum"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "报废数量",
                    "id" : "163d544c-bc9b-403e-8c3a-e3238fa178fc",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 0,
                      "name" : "Number",
                      "precision" : 0
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_wasteQty",
                    "label" : "momDispatcherOrderId_wasteQty",
                    "originalId" : "163d544c-bc9b-403e-8c3a-e3238fa178fc",
                    "code" : "wasteQty",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_wasteQty",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_wasteQty"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工号",
                    "id" : "2679efc7-0a14-432e-87c0-97a952fe9f82",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
                    "label" : "momDispatcherOrderId_jobNumber",
                    "originalId" : "2679efc7-0a14-432e-87c0-97a952fe9f82",
                    "code" : "jobNumber",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_jobNumber",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_jobNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "部件图号",
                    "id" : "5940f75f-ed69-42b4-ad27-cda06e4353df",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
                    "label" : "momDispatcherOrderId_partsDrawingNumber",
                    "originalId" : "5940f75f-ed69-42b4-ad27-cda06e4353df",
                    "code" : "partsDrawingNumber",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_partsDrawingNumber",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "部件名称",
                    "id" : "a4fa5f6f-831f-4f7f-9b6e-6be98c4a273c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingName",
                    "label" : "momDispatcherOrderId_partsDrawingName",
                    "originalId" : "a4fa5f6f-831f-4f7f-9b6e-6be98c4a273c",
                    "code" : "partsDrawingName",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_partsDrawingName",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "零件图号",
                    "id" : "2c5a006e-642c-4a6e-969f-121684145278",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
                    "label" : "momDispatcherOrderId_componentDrawingNumber",
                    "originalId" : "2c5a006e-642c-4a6e-969f-121684145278",
                    "code" : "componentDrawingNumber",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_componentDrawingNumber",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "零件名称",
                    "id" : "eeb5fcd3-c52c-4589-b26e-4add9825d7d2",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingName",
                    "label" : "momDispatcherOrderId_componentDrawingName",
                    "originalId" : "eeb5fcd3-c52c-4589-b26e-4add9825d7d2",
                    "code" : "componentDrawingName",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_componentDrawingName",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工序名称",
                    "id" : "249b50fd-1265-439d-8556-85d6f2d305dc",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 2000,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_processName",
                    "label" : "momDispatcherOrderId_processName",
                    "originalId" : "249b50fd-1265-439d-8556-85d6f2d305dc",
                    "code" : "processName",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_processName",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_processName"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工序内容",
                    "id" : "c946cc67-3e94-475e-ab13-511ad28ccbcb",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 2000,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_processContent",
                    "label" : "momDispatcherOrderId_processContent",
                    "originalId" : "c946cc67-3e94-475e-ab13-511ad28ccbcb",
                    "code" : "processContent",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_processContent",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_processContent"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工序编码",
                    "id" : "795fc190-f00e-4023-8203-16692ee2a376",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 255,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
                    "label" : "momDispatcherOrderId_processNo",
                    "originalId" : "795fc190-f00e-4023-8203-16692ee2a376",
                    "code" : "processNo",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_processNo",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_processNo"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "工序序号",
                    "id" : "09d6ac7c-4536-4e77-ab38-b72a706e56c3",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 10,
                      "name" : "String"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_processSerialNumber",
                    "label" : "momDispatcherOrderId_processSerialNumber",
                    "originalId" : "09d6ac7c-4536-4e77-ab38-b72a706e56c3",
                    "code" : "processSerialNumber",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_processSerialNumber",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_processSerialNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "单件工时(分钟)",
                    "id" : "45580f37-ce8e-4d9a-b254-5bffc2ed164c",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 10,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_singleManHour",
                    "label" : "momDispatcherOrderId_singleManHour",
                    "originalId" : "45580f37-ce8e-4d9a-b254-5bffc2ed164c",
                    "code" : "singleManHour",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_singleManHour",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_singleManHour"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "准结工时(分钟)",
                    "id" : "aa68c083-271b-4f5c-aa76-0f25954451b3",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 10,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_quasiManHour",
                    "label" : "momDispatcherOrderId_quasiManHour",
                    "originalId" : "aa68c083-271b-4f5c-aa76-0f25954451b3",
                    "code" : "quasiManHour",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_quasiManHour",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_quasiManHour"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "合计工时(分钟)",
                    "id" : "4f6ba40f-12ec-4b26-a200-f20e8fc411f7",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 10,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_baseTotalManHour",
                    "label" : "momDispatcherOrderId_baseTotalManHour",
                    "originalId" : "4f6ba40f-12ec-4b26-a200-f20e8fc411f7",
                    "code" : "baseTotalManHour",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_baseTotalManHour",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_baseTotalManHour"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "计划开始时间",
                    "id" : "c4563a02-a721-4eb0-a869-0627208734bd",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_beginDate",
                    "label" : "momDispatcherOrderId_beginDate",
                    "originalId" : "c4563a02-a721-4eb0-a869-0627208734bd",
                    "code" : "beginDate",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_beginDate",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_beginDate"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "计划结束时间",
                    "id" : "5915d047-d637-438f-a3f7-99fecda18450",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomDispatcherOrderId.MomDispatcherOrderId_endDate",
                    "label" : "momDispatcherOrderId_endDate",
                    "originalId" : "5915d047-d637-438f-a3f7-99fecda18450",
                    "code" : "endDate",
                    "bindingPath" : "momDispatcherOrderId.momDispatcherOrderId_endDate",
                    "bindingField" : "momDispatcherOrderId_MomDispatcherOrderId_endDate"
                  } ],
                  "primary" : "momDispatcherOrderId",
                  "entities" : [ ],
                  "displayName" : "派工单",
                  "name" : "dispatchOrder3aa2"
                },
                "path" : "MomDispatcherOrderId",
                "label" : "momDispatcherOrderId",
                "originalId" : "5fda66c2-71f1-4794-a37e-769e5946a685",
                "code" : "MomDispatcherOrderId",
                "bindingPath" : "momDispatcherOrderId",
                "bindingField" : "momDispatcherOrderId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "原始工时",
                "id" : "1f768632-8992-4a63-8a41-cdae5271a6fd",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomOriginalWorkHours",
                "label" : "momOriginalWorkHours",
                "originalId" : "1f768632-8992-4a63-8a41-cdae5271a6fd",
                "code" : "MomOriginalWorkHours",
                "bindingPath" : "momOriginalWorkHours",
                "bindingField" : "momOriginalWorkHours"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "NumericBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "调整工时",
                "id" : "64228e68-03b5-4a49-b397-1b9c38a5cfc6",
                "type" : {
                  "$type" : "NumericType",
                  "displayName" : "数字",
                  "length" : 18,
                  "name" : "Number",
                  "precision" : 2
                },
                "path" : "MomActualHour",
                "label" : "momActualHour",
                "originalId" : "64228e68-03b5-4a49-b397-1b9c38a5cfc6",
                "code" : "MomActualHour",
                "bindingPath" : "momActualHour",
                "bindingField" : "momActualHour"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "EnumField"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "审核状态",
                "id" : "ada282aa-10fc-414b-9722-68c39300376f",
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
                    "name" : "未审核",
                    "value" : "0"
                  }, {
                    "name" : "审核通过",
                    "value" : "1"
                  }, {
                    "name" : "驳回",
                    "value" : "2"
                  } ]
                },
                "path" : "MomAuditStatus",
                "label" : "momAuditStatus",
                "originalId" : "ada282aa-10fc-414b-9722-68c39300376f",
                "code" : "MomAuditStatus",
                "bindingPath" : "momAuditStatus",
                "bindingField" : "momAuditStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "审核人",
                "id" : "86267b66-1534-4a1e-86df-6be13569c941",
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
                    "name" : "审核人",
                    "id" : "76ec2074-48e7-45c9-80d5-cffc42cb66e9",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAuditUser.MomAuditUser",
                    "label" : "momAuditUser",
                    "originalId" : "76ec2074-48e7-45c9-80d5-cffc42cb66e9",
                    "code" : "MomAuditUser",
                    "bindingPath" : "momAuditUser.momAuditUser",
                    "bindingField" : "momAuditUser"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "ID",
                    "id" : "f9fddb61-e5f4-4d69-9723-e4f35dd87717",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAuditUser.MomAuditUser_ID",
                    "label" : "momAuditUser_ID",
                    "originalId" : "f9fddb61-e5f4-4d69-9723-e4f35dd87717",
                    "code" : "ID",
                    "bindingPath" : "momAuditUser.momAuditUser_ID",
                    "bindingField" : "momAuditUser_MomAuditUser_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "编号",
                    "id" : "d9c75c0c-156f-48b7-9a5d-5391830c3e53",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAuditUser.MomAuditUser_Code",
                    "label" : "momAuditUser_Code",
                    "originalId" : "d9c75c0c-156f-48b7-9a5d-5391830c3e53",
                    "code" : "Code",
                    "bindingPath" : "momAuditUser.momAuditUser_Code",
                    "bindingField" : "momAuditUser_MomAuditUser_Code"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "名称",
                    "id" : "faea4135-60e8-4e32-bd2a-28a058d6d327",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAuditUser.MomAuditUser_Name",
                    "label" : "momAuditUser_Name",
                    "originalId" : "faea4135-60e8-4e32-bd2a-28a058d6d327",
                    "code" : "Name",
                    "bindingPath" : "momAuditUser.momAuditUser_Name",
                    "bindingField" : "momAuditUser_MomAuditUser_Name"
                  } ],
                  "primary" : "momAuditUser",
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUser76ec"
                },
                "path" : "MomAuditUser",
                "label" : "momAuditUser",
                "originalId" : "86267b66-1534-4a1e-86df-6be13569c941",
                "code" : "MomAuditUser",
                "bindingPath" : "momAuditUser",
                "bindingField" : "momAuditUser"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "审核时间",
                "id" : "0934551c-211a-4d70-9910-d48ba98dda8b",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomAuditTime",
                "label" : "momAuditTime",
                "originalId" : "0934551c-211a-4d70-9910-d48ba98dda8b",
                "code" : "MomAuditTime",
                "bindingPath" : "momAuditTime",
                "bindingField" : "momAuditTime"
              }, {
                "$type" : "ComplexField",
                "name" : "调整人",
                "id" : "2e054c29-f3ec-4ed5-83ba-6563fe7c7b01",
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
                    "name" : "调整人",
                    "id" : "3c91fd35-5dd0-4fdd-82bd-46048a488156",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAdjuster.MomAdjuster",
                    "label" : "momAdjuster",
                    "originalId" : "3c91fd35-5dd0-4fdd-82bd-46048a488156",
                    "code" : "MomAdjuster",
                    "bindingPath" : "momAdjuster.momAdjuster",
                    "bindingField" : "momAdjuster"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "ID",
                    "id" : "3ba6682d-5c2d-40e6-a0be-cc41045b995f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAdjuster.MomAdjuster_ID",
                    "label" : "momAdjuster_ID",
                    "originalId" : "3ba6682d-5c2d-40e6-a0be-cc41045b995f",
                    "code" : "ID",
                    "bindingPath" : "momAdjuster.momAdjuster_ID",
                    "bindingField" : "momAdjuster_MomAdjuster_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "编号",
                    "id" : "6821a0a0-cabd-4975-be40-e940ddbcdde8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAdjuster.MomAdjuster_Code",
                    "label" : "momAdjuster_Code",
                    "originalId" : "6821a0a0-cabd-4975-be40-e940ddbcdde8",
                    "code" : "Code",
                    "bindingPath" : "momAdjuster.momAdjuster_Code",
                    "bindingField" : "momAdjuster_MomAdjuster_Code"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "名称",
                    "id" : "907624cd-592a-464b-9e20-64f4d19badf5",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomAdjuster.MomAdjuster_Name",
                    "label" : "momAdjuster_Name",
                    "originalId" : "907624cd-592a-464b-9e20-64f4d19badf5",
                    "code" : "Name",
                    "bindingPath" : "momAdjuster.momAdjuster_Name",
                    "bindingField" : "momAdjuster_MomAdjuster_Name"
                  } ],
                  "primary" : "momAdjuster",
                  "entities" : [ ],
                  "displayName" : "用户",
                  "name" : "GspUser3c91"
                },
                "path" : "MomAdjuster",
                "label" : "momAdjuster",
                "originalId" : "2e054c29-f3ec-4ed5-83ba-6563fe7c7b01",
                "code" : "MomAdjuster",
                "bindingPath" : "momAdjuster",
                "bindingField" : "momAdjuster"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "调整时间",
                "id" : "61592c71-ef06-410a-b6a7-00b360ef2609",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomAdjustTime",
                "label" : "momAdjustTime",
                "originalId" : "61592c71-ef06-410a-b6a7-00b360ef2609",
                "code" : "MomAdjustTime",
                "bindingPath" : "momAdjustTime",
                "bindingField" : "momAdjustTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "editor" : {
                  "$type" : "TextBox"
                },
                "readonly" : false,
                "require" : false,
                "multiLanguage" : false,
                "name" : "流程号",
                "id" : "8fcf7df8-d078-4e0d-951d-bea6de2b01d0",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomCodeNumber",
                "label" : "momCodeNumber",
                "originalId" : "8fcf7df8-d078-4e0d-951d-bea6de2b01d0",
                "code" : "MomCodeNumber",
                "bindingPath" : "momCodeNumber",
                "bindingField" : "momCodeNumber"
              }, {
                "$type" : "ComplexField",
                "name" : "编号编制明细Id",
                "id" : "3eab5d01-0967-42a6-8bd0-f600ee353860",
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
                    "name" : "编号编制明细Id",
                    "id" : "91a6d843-4797-403e-9f47-3b1f5725437f",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBhbzMxId.MomBhbzMxId",
                    "label" : "momBhbzMxId",
                    "originalId" : "91a6d843-4797-403e-9f47-3b1f5725437f",
                    "code" : "MomBhbzMxId",
                    "bindingPath" : "momBhbzMxId.momBhbzMxId",
                    "bindingField" : "momBhbzMxId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "编号",
                    "id" : "619a46ee-a2db-4ffb-8c6f-b4625e6edc92",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBhbzMxId.MomBhbzMxId_MomCodeNumber",
                    "label" : "momBhbzMxId_MomCodeNumber",
                    "originalId" : "619a46ee-a2db-4ffb-8c6f-b4625e6edc92",
                    "code" : "MomCodeNumber",
                    "bindingPath" : "momBhbzMxId.momBhbzMxId_MomCodeNumber",
                    "bindingField" : "momBhbzMxId_MomBhbzMxId_MomCodeNumber"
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
                    "id" : "58ce6ab1-15ba-40ea-8804-71b93c8a01ef",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBhbzMxId.MomBhbzMxId_ID",
                    "label" : "momBhbzMxId_ID",
                    "originalId" : "58ce6ab1-15ba-40ea-8804-71b93c8a01ef",
                    "code" : "ID",
                    "bindingPath" : "momBhbzMxId.momBhbzMxId_ID",
                    "bindingField" : "momBhbzMxId_MomBhbzMxId_ID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "readonly" : false,
                    "require" : false,
                    "multiLanguage" : false,
                    "name" : "零件分批订单id",
                    "id" : "28dc45ef-31ad-431e-abee-14dfa114377b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "MomBhbzMxId.MomBhbzMxId_MomComponentBatchId",
                    "label" : "momBhbzMxId_MomComponentBatchId",
                    "originalId" : "28dc45ef-31ad-431e-abee-14dfa114377b",
                    "code" : "MomComponentBatchId",
                    "bindingPath" : "momBhbzMxId.momBhbzMxId_MomComponentBatchId",
                    "bindingField" : "momBhbzMxId_MomBhbzMxId_MomComponentBatchId"
                  } ],
                  "primary" : "momBhbzMxId",
                  "entities" : [ ],
                  "displayName" : "编号编制",
                  "name" : "DGMOMGLHQYSCZXBHBZ91a6"
                },
                "path" : "MomBhbzMxId",
                "label" : "momBhbzMxId",
                "originalId" : "3eab5d01-0967-42a6-8bd0-f600ee353860",
                "code" : "MomBhbzMxId",
                "bindingPath" : "momBhbzMxId",
                "bindingField" : "momBhbzMxId"
              } ],
              "primary" : "id",
              "entities" : [ ],
              "displayName" : "工时配置表",
              "name" : "DGMOMGLHQYGSPZB"
            },
            "label" : "dgmomglhqygspzbs",
            "code" : "DGMOMGLHQYGSPZB"
          } ]
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "GSSHList_state_machine",
          "name" : "工时调整审核列表_frm",
          "uri" : "b3b033bb-66c5-458c-9a20-88fcdf8d1800",
          "code" : "GSSHList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "工时配置表",
          "fields" : [ ],
          "stateMachine" : "GSSHList_state_machine",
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
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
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
            "id" : "212afb08-6817-45e1-9bd8-d75f4edf4f62",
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
            "id" : "6208c43e-9d41-448b-9526-8c2914d8a743",
            "code" : "rootviewmodelopenDialog1",
            "name" : "弹出窗口1",
            "params" : [ {
              "name" : "config",
              "shownName" : "模态框配置",
              "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"areaResponse\":true}",
              "defaultValue" : null
            }, {
              "name" : "modalId",
              "shownName" : "模态框内的组件",
              "value" : "modalcontainer_3945",
              "defaultValue" : null
            }, {
              "name" : "params",
              "shownName" : "传递给弹框的表单变量",
              "value" : "{\"action\":\"Add1\"}",
              "defaultValue" : null
            } ],
            "handlerName" : "openDialog",
            "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false,
            "isNewGenerated" : true,
            "targetComponent" : "root-component"
          }, {
            "id" : "7a3da1bd-4b7b-47e7-9a6f-280758459c86",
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
              "value" : "rootviewmodelFilter1",
              "defaultValue" : null
            }, {
              "name" : "refreshCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{data-grid-component}",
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
          } ],
          "states" : [ {
            "id" : "2dc40b7b-edfc-4cb2-8817-dc888fe915d3",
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
          "name" : "工时配置表",
          "fields" : [ {
            "type" : "Form",
            "id" : "2679efc7-0a14-432e-87c0-97a952fe9f82",
            "fieldName" : "momDispatcherOrderId_MomDispatcherOrderId_jobNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "5940f75f-ed69-42b4-ad27-cda06e4353df",
            "fieldName" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "249b50fd-1265-439d-8556-85d6f2d305dc",
            "fieldName" : "momDispatcherOrderId_MomDispatcherOrderId_processName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "795fc190-f00e-4023-8203-16692ee2a376",
            "fieldName" : "momDispatcherOrderId_MomDispatcherOrderId_processNo",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "8fcf7df8-d078-4e0d-951d-bea6de2b01d0",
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
            "id" : "2c5a006e-642c-4a6e-969f-121684145278",
            "fieldName" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber",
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
            "id" : "1f768632-8992-4a63-8a41-cdae5271a6fd",
            "fieldName" : "momOriginalWorkHours",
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
            "id" : "64228e68-03b5-4a49-b397-1b9c38a5cfc6",
            "fieldName" : "momActualHour",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : { }
          }, {
            "type" : "Form",
            "id" : "ada282aa-10fc-414b-9722-68c39300376f",
            "fieldName" : "momAuditStatus",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "change",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "907624cd-592a-464b-9e20-64f4d19badf5",
            "fieldName" : "momAdjuster_MomAdjuster_Name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "调整人",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "61592c71-ef06-410a-b6a7-00b360ef2609",
            "fieldName" : "momAdjustTime",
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
            "id" : "faea4135-60e8-4e32-bd2a-28a058d6d327",
            "fieldName" : "momAuditUser_MomAuditUser_Name",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "审核人",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "0934551c-211a-4d70-9910-d48ba98dda8b",
            "fieldName" : "momAuditTime",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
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
              "id" : "query-scheme-container-vf0i",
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
                "id" : "query-scheme-vf0i",
                "type" : "QueryScheme",
                "fieldConfigs" : [ {
                  "id" : "2679efc7-0a14-432e-87c0-97a952fe9f82",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
                  "code" : "jobNumber",
                  "name" : "工号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "2679efc7-0a14-432e-87c0-97a952fe9f82",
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
                  "id" : "5940f75f-ed69-42b4-ad27-cda06e4353df",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
                  "code" : "partsDrawingNumber",
                  "name" : "部件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "5940f75f-ed69-42b4-ad27-cda06e4353df",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "2c5a006e-642c-4a6e-969f-121684145278",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
                  "code" : "componentDrawingNumber",
                  "name" : "零件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "2c5a006e-642c-4a6e-969f-121684145278",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "249b50fd-1265-439d-8556-85d6f2d305dc",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_processName",
                  "code" : "processName",
                  "name" : "工序名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "249b50fd-1265-439d-8556-85d6f2d305dc",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "ada282aa-10fc-414b-9722-68c39300376f",
                  "labelCode" : "MomAuditStatus",
                  "code" : "MomAuditStatus",
                  "name" : "审核状态",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "ada282aa-10fc-414b-9722-68c39300376f",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未审核",
                      "value" : "0"
                    }, {
                      "name" : "审核通过",
                      "value" : "1"
                    }, {
                      "name" : "驳回",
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
                  "id" : "795fc190-f00e-4023-8203-16692ee2a376",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
                  "code" : "processNo",
                  "name" : "工序编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "795fc190-f00e-4023-8203-16692ee2a376",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "61592c71-ef06-410a-b6a7-00b360ef2609",
                  "labelCode" : "MomAdjustTime",
                  "code" : "MomAdjustTime",
                  "name" : "调整时间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "61592c71-ef06-410a-b6a7-00b360ef2609",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "8fcf7df8-d078-4e0d-951d-bea6de2b01d0",
                  "labelCode" : "MomCodeNumber",
                  "code" : "MomCodeNumber",
                  "name" : "流程号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "8fcf7df8-d078-4e0d-951d-bea6de2b01d0",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "2679efc7-0a14-432e-87c0-97a952fe9f82",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
                  "code" : "jobNumber",
                  "name" : "工号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "2679efc7-0a14-432e-87c0-97a952fe9f82",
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
                  "id" : "5940f75f-ed69-42b4-ad27-cda06e4353df",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
                  "code" : "partsDrawingNumber",
                  "name" : "部件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "5940f75f-ed69-42b4-ad27-cda06e4353df",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "8fcf7df8-d078-4e0d-951d-bea6de2b01d0",
                  "labelCode" : "MomCodeNumber",
                  "code" : "MomCodeNumber",
                  "name" : "流程号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "8fcf7df8-d078-4e0d-951d-bea6de2b01d0",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "2c5a006e-642c-4a6e-969f-121684145278",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
                  "code" : "componentDrawingNumber",
                  "name" : "零件图号",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "2c5a006e-642c-4a6e-969f-121684145278",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "ada282aa-10fc-414b-9722-68c39300376f",
                  "labelCode" : "MomAuditStatus",
                  "code" : "MomAuditStatus",
                  "name" : "审核状态",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "ada282aa-10fc-414b-9722-68c39300376f",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "未审核",
                      "value" : "0"
                    }, {
                      "name" : "审核通过",
                      "value" : "1"
                    }, {
                      "name" : "驳回",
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
                  "id" : "61592c71-ef06-410a-b6a7-00b360ef2609",
                  "labelCode" : "MomAdjustTime",
                  "code" : "MomAdjustTime",
                  "name" : "调整时间",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "61592c71-ef06-410a-b6a7-00b360ef2609",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "returnFormat" : "yyyy-MM-dd",
                    "weekSelect" : false
                  },
                  "beginPlaceHolder" : "",
                  "endPlaceHolder" : ""
                }, {
                  "id" : "795fc190-f00e-4023-8203-16692ee2a376",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
                  "code" : "processNo",
                  "name" : "工序编码",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "795fc190-f00e-4023-8203-16692ee2a376",
                    "controltype" : "text",
                    "require" : false
                  }
                }, {
                  "id" : "249b50fd-1265-439d-8556-85d6f2d305dc",
                  "labelCode" : "MomDispatcherOrderId.MomDispatcherOrderId_processName",
                  "code" : "processName",
                  "name" : "工序名称",
                  "placeHolder" : "",
                  "control" : {
                    "id" : "249b50fd-1265-439d-8556-85d6f2d305dc",
                    "controltype" : "text",
                    "require" : false
                  }
                } ],
                "formId" : "GSSHList",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "isControlInline" : true,
                "visible" : true,
                "onQuery" : "rootviewmodelFilter1",
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'工时调整列表'}}</h4>"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false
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
                    "click" : "rootviewmodelopenDialog1",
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
                    "click" : "Save1",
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
                    "click" : "Cancel1",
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
                    "click" : null,
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null
                  } ],
                  "visible" : true,
                  "buttonSize" : "default",
                  "popDirection" : "default"
                } ],
                "visible" : true,
                "isScrollspyContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false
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
              }, {
                "id" : "modalcontainer_3945",
                "type" : "ModalContainer",
                "appearance" : null,
                "visible" : true,
                "contentType" : "form",
                "externalCmp" : "GSTZWH-nf9k-component",
                "url" : null,
                "useIsolateJs" : false,
                "component" : "GSTZWH-nf9k-component-GSTZWH-root-component"
              } ],
              "visible" : true,
              "isScrollspyContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false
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
              "dataSource" : "dgmomglhqygspzbs",
              "fields" : [ {
                "id" : "momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_76pk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工号",
                "captionTemplate" : null,
                "dataField" : "momDispatcherOrderId.momDispatcherOrderId_jobNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherOrderId_MomDispatcherOrderId_jobNumber",
                  "field" : "2679efc7-0a14-432e-87c0-97a952fe9f82",
                  "fullPath" : "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_z1du",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "工号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momDispatcherOrderId_MomDispatcherOrderId_jobNumber",
                    "field" : "2679efc7-0a14-432e-87c0-97a952fe9f82"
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
                  "path" : "momDispatcherOrderId.momDispatcherOrderId_jobNumber",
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
                "id" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_5x7t",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "部件图号",
                "captionTemplate" : null,
                "dataField" : "momDispatcherOrderId.momDispatcherOrderId_partsDrawingNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber",
                  "field" : "5940f75f-ed69-42b4-ad27-cda06e4353df",
                  "fullPath" : "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 150
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_j6ig",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "部件图号",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber",
                    "field" : "5940f75f-ed69-42b4-ad27-cda06e4353df"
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
                  "path" : "momDispatcherOrderId.momDispatcherOrderId_partsDrawingNumber",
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
                "id" : "momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_qpcw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序名称",
                "captionTemplate" : null,
                "dataField" : "momDispatcherOrderId.momDispatcherOrderId_processName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherOrderId_MomDispatcherOrderId_processName",
                  "field" : "249b50fd-1265-439d-8556-85d6f2d305dc",
                  "fullPath" : "MomDispatcherOrderId.MomDispatcherOrderId_processName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_6nef",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "工序名称",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momDispatcherOrderId_MomDispatcherOrderId_processName",
                    "field" : "249b50fd-1265-439d-8556-85d6f2d305dc"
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
                  "path" : "momDispatcherOrderId.momDispatcherOrderId_processName",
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
                "id" : "momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_xfu0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序编码",
                "captionTemplate" : null,
                "dataField" : "momDispatcherOrderId.momDispatcherOrderId_processNo",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherOrderId_MomDispatcherOrderId_processNo",
                  "field" : "795fc190-f00e-4023-8203-16692ee2a376",
                  "fullPath" : "MomDispatcherOrderId.MomDispatcherOrderId_processNo"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_dcdg",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "工序编码",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momDispatcherOrderId_MomDispatcherOrderId_processNo",
                    "field" : "795fc190-f00e-4023-8203-16692ee2a376"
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
                  "path" : "momDispatcherOrderId.momDispatcherOrderId_processNo",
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
                "id" : "momCodeNumber_8fcf7df8_szyp",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "流程号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCodeNumber",
                  "field" : "8fcf7df8-d078-4e0d-951d-bea6de2b01d0",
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
                  "id" : "momCodeNumber_8fcf7df8_pa5r",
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
                    "field" : "8fcf7df8-d078-4e0d-951d-bea6de2b01d0",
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
                "id" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_mshz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "零件图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber",
                  "field" : "2c5a006e-642c-4a6e-969f-121684145278",
                  "fullPath" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momDispatcherOrderId.momDispatcherOrderId_componentDrawingNumber",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_x97y",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "零件图号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber",
                    "field" : "2c5a006e-642c-4a6e-969f-121684145278",
                    "fullPath" : "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber"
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
                  "path" : "momDispatcherOrderId.momDispatcherOrderId_componentDrawingNumber",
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
                "id" : "momOriginalWorkHours_1f768632_02ml",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "原始工时",
                "binding" : {
                  "type" : "Form",
                  "path" : "momOriginalWorkHours",
                  "field" : "1f768632-8992-4a63-8a41-cdae5271a6fd",
                  "fullPath" : "MomOriginalWorkHours"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momOriginalWorkHours",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momOriginalWorkHours_1f768632_2yup",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "原始工时",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momOriginalWorkHours",
                    "field" : "1f768632-8992-4a63-8a41-cdae5271a6fd",
                    "fullPath" : "MomOriginalWorkHours"
                  },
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
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momOriginalWorkHours",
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
              }, {
                "id" : "momActualHour_64228e68_uc47",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "调整工时",
                "binding" : {
                  "type" : "Form",
                  "path" : "momActualHour",
                  "field" : "64228e68-03b5-4a49-b397-1b9c38a5cfc6",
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
                  "id" : "momActualHour_64228e68_esru",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "调整工时",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momActualHour",
                    "field" : "64228e68-03b5-4a49-b397-1b9c38a5cfc6",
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
                  "path" : "momActualHour",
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
                "id" : "momAuditStatus_ada282aa_srkg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "审核状态",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAuditStatus",
                  "field" : "ada282aa-10fc-414b-9722-68c39300376f",
                  "fullPath" : "MomAuditStatus"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momAuditStatus",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momAuditStatus_ada282aa_xcbl",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "审核状态",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momAuditStatus",
                    "field" : "ada282aa-10fc-414b-9722-68c39300376f",
                    "fullPath" : "MomAuditStatus"
                  },
                  "placeHolder" : "",
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "未审核",
                    "value" : "0"
                  }, {
                    "name" : "审核通过",
                    "value" : "1"
                  }, {
                    "name" : "驳回",
                    "value" : "2"
                  } ],
                  "idField" : "value",
                  "textField" : "name",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "multiSelect" : false,
                  "uri" : "",
                  "autoWidth" : true,
                  "enableClear" : false,
                  "onClear" : null,
                  "valueChanged" : null,
                  "onShown" : null,
                  "onHidden" : null,
                  "editable" : false,
                  "enableCancelSelected" : false,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "dataSourceType" : "static",
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momAuditStatus",
                  "readonly" : false,
                  "updateOn" : "change",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : ""
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "未审核",
                  "value" : "0"
                }, {
                  "name" : "审核通过",
                  "value" : "1"
                }, {
                  "name" : "驳回",
                  "value" : "2"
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
                "id" : "momAdjuster_MomAdjuster_Name_907624cd_x8il",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "调整人",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAdjuster_MomAdjuster_Name",
                  "field" : "907624cd-592a-464b-9e20-64f4d19badf5",
                  "fullPath" : "MomAdjuster.MomAdjuster_Name"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momAdjuster.momAdjuster_Name",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momAdjuster_MomAdjuster_Name_907624cd_jdgn",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "调整人",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momAdjuster_MomAdjuster_Name",
                    "field" : "907624cd-592a-464b-9e20-64f4d19badf5",
                    "fullPath" : "MomAdjuster.MomAdjuster_Name"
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
                  "path" : "momAdjuster.momAdjuster_Name",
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
                "id" : "momAdjustTime_61592c71_6x6o",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "调整时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAdjustTime",
                  "field" : "61592c71-ef06-410a-b6a7-00b360ef2609",
                  "fullPath" : "MomAdjustTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : true,
                "dataField" : "momAdjustTime",
                "dataType" : "datetime",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momAdjustTime_61592c71_o2ya",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "调整时间",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momAdjustTime",
                    "field" : "61592c71-ef06-410a-b6a7-00b360ef2609",
                    "fullPath" : "MomAdjustTime"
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
                  "path" : "momAdjustTime",
                  "localizationType" : "DateTime",
                  "format" : "'yyyy-MM-dd'",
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
                "id" : "momAuditUser_MomAuditUser_Name_faea4135_fevw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "审核人",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAuditUser_MomAuditUser_Name",
                  "field" : "faea4135-60e8-4e32-bd2a-28a058d6d327",
                  "fullPath" : "MomAuditUser.MomAuditUser_Name"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momAuditUser.momAuditUser_Name",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momAuditUser_MomAuditUser_Name_faea4135_qsku",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "审核人",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momAuditUser_MomAuditUser_Name",
                    "field" : "faea4135-60e8-4e32-bd2a-28a058d6d327",
                    "fullPath" : "MomAuditUser.MomAuditUser_Name"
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
                  "path" : "momAuditUser.momAuditUser_Name",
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
                "id" : "momAuditTime_0934551c_hzzd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "审核时间",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAuditTime",
                  "field" : "0934551c-211a-4d70-9910-d48ba98dda8b",
                  "fullPath" : "MomAuditTime"
                },
                "appearance" : null,
                "size" : {
                  "width" : 200
                },
                "readonly" : true,
                "dataField" : "momAuditTime",
                "dataType" : "datetime",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momAuditTime_0934551c_j9r7",
                  "type" : "DateBox",
                  "titleSourceType" : "static",
                  "title" : "审核时间",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momAuditTime",
                    "field" : "0934551c-211a-4d70-9910-d48ba98dda8b",
                    "fullPath" : "MomAuditTime"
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
                  "path" : "momAuditTime",
                  "localizationType" : "DateTime",
                  "format" : "'yyyy-MM-dd'",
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
              "fitColumns" : false,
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
          } ],
          "code" : "EditableListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "212afb08-6817-45e1-9bd8-d75f4edf4f62",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "DialogController.webcmd",
          "refedHandlers" : [ {
            "host" : "6208c43e-9d41-448b-9526-8c2914d8a743",
            "handler" : "openDialog"
          } ],
          "code" : "DialogController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "Gsp/Web/WebCmp/bo-webcmp/metadata/webcmd",
          "name" : "ListController.webcmd",
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp",
          "refedHandlers" : [ {
            "host" : "7a3da1bd-4b7b-47e7-9a6f-280758459c86",
            "handler" : "RemoveRows"
          } ]
        }, {
          "id" : "a761f4e2-09cf-4c15-931b-02c35453957d",
          "path" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "name" : "GSSHList_frm_Controller.webcmd",
          "refedHandlers" : [ ],
          "code" : "GSSHList_frm_Controller",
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
          "events" : [ ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "632e807a-63da-4cc0-ad36-ba9d564461ea",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-vf0i",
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
                "id" : "212afb08-6817-45e1-9bd8-d75f4edf4f62",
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
                "id" : "6208c43e-9d41-448b-9526-8c2914d8a743",
                "label" : "rootviewmodelopenDialog1",
                "name" : "弹出窗口1",
                "handlerName" : "openDialog",
                "params" : [ {
                  "name" : "config",
                  "shownName" : "模态框配置",
                  "value" : "{\"width\":\"1200\",\"height\":\"800\",\"title\":\"\",\"areaResponse\":true}",
                  "defaultValue" : null
                }, {
                  "name" : "modalId",
                  "shownName" : "模态框内的组件",
                  "value" : "modalcontainer_3945",
                  "defaultValue" : null
                }, {
                  "name" : "params",
                  "shownName" : "传递给弹框的表单变量",
                  "value" : "{\"action\":\"Add1\"}",
                  "defaultValue" : null
                } ],
                "cmpId" : "622b5a66-ea4e-4b29-a9ba-7fa59622aafa",
                "isNewGenerated" : true,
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
                "id" : "05da19e1-247e-4d03-bad7-48ce024ef5c3",
                "label" : "Save1",
                "name" : "保存变更",
                "handlerName" : "Save",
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
                "id" : "c011b77d-5baf-49be-b35a-19e89d69134f",
                "label" : "Cancel1",
                "name" : "取消变更",
                "handlerName" : "Cancel",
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
        } ],
        "externalComponents" : [ {
          "id" : "GSTZWH-nf9k-component",
          "uri" : "bad445a0-e98f-442e-aa2f-ac24c666ff00",
          "name" : "工时调整维护",
          "code" : "GSTZWH",
          "fileName" : "GSTZWH.frm",
          "filePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Front",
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
          "type" : "ModalContainer",
          "containerId" : "modalcontainer_3945",
          "useIsolateJs" : false,
          "projectName" : "bo-dgmomglhqysczxbzbg-front",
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
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}