{
  "Header" : {
    "Code" : "DGMOMGLHQYGSPZB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back",
    "CertId" : null,
    "Name" : "工时配置表",
    "FileName" : "DGMOMGLHQYGSPZB.be",
    "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82",
    "Language" : null,
    "Extendable" : false,
    "ID" : "c7541e7b-bb72-4d8e-929b-c9a2a002cd22",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonUdt",
      "Code" : "UpdateInformation",
      "Name" : "更新信息",
      "Type" : "UnifiedDataType",
      "BizobjectID" : "CommonUdt"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "40f84b2e-8f64-4df3-a132-7bfffbd8bc83",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZPG.DGMOMGLHQYSCZXBZPG.Back",
      "Code" : "dispatchOrder",
      "Name" : "派工单",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "5234e043-c5a2-618c-96f7-9ca4ebc0ccae"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.Gsp.Sys.User",
      "Code" : "GspUser",
      "Name" : "用户",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "User"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "92b33341-8dda-4725-8227-d16eebd1fb0a",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back",
      "Code" : "DGMOMGLHQYSCZXBHBZ",
      "Name" : "编号编制",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "3dda0f7b-7855-4b26-810e-9a006b1ce3dc",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back",
      "Code" : "DGMOMGLHQYGSPZB.be",
      "Name" : "DGMOMGLHQYGSPZB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "ee632341-a8c6-d43d-8963-cf7fe9d53d82"
    }
  } ],
  "Content" : {
    "ID" : "c7541e7b-bb72-4d8e-929b-c9a2a002cd22",
    "Code" : "DGMOMGLHQYGSPZB",
    "Name" : "工时配置表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "67bc2750-9cd2-46dd-bfc4-3d3cbd64397e"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "80a24fe0-5208-4590-a0e7-7189a93109de",
      "Code" : "DGMOMGLHQYGSPZB",
      "Name" : "工时配置表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYGSPZB.DGMOMGLHQYGSPZB",
      "ContainElements" : [ {
        "ID" : "448beb62-5d7b-4c5a-9b9e-22138a4849b3",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "3a06ad47-619f-4dd3-8700-2b69ed1ef626",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "67bc2750-9cd2-46dd-bfc4-3d3cbd64397e",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "23c4f3fc-f490-47c8-9c5b-13a61c22a19f",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "8e9e0028-a6ea-4231-8462-45f89364e202",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "91a1d270-4ff5-4ffe-be43-82cdcb4c6243",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3e5ee36a-c0a3-4015-8300-29ededa6fdd1",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "fda1b8f0-d3db-4adc-b595-7b2bd4793652",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f784a969-3932-41db-b95b-95b53d3a4337",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "0c49c44d-3be1-4006-a289-b88eb6b70b64",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "f09fd576-ca0f-454f-b6fe-3bf25a2dac63",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "c5e8573e-3363-4934-8b8b-87cc89d07774",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "dd4c1340-f237-43f6-b564-be82be964e57",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "0c49c44d-3be1-4006-a289-b88eb6b70b64" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "91a1d270-4ff5-4ffe-be43-82cdcb4c6243" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "fda1b8f0-d3db-4adc-b595-7b2bd4793652" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "c5e8573e-3363-4934-8b8b-87cc89d07774" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "aaa8c195-5a6e-45e7-9bdf-e542d922fe69",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "95a7124b-908d-4dcc-895b-79c3a053a552",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "5182d8f3-19ca-4234-a08b-b18182dc8875",
        "LabelID" : "MomDispatcherOrderId",
        "ChildAssociations" : [ {
          "ID" : "3aa22b5b-f042-4db2-968f-10269976497f",
          "RefElementCollection" : [ {
            "ID" : "2416534b-731e-424b-861e-05e7b0a558fc",
            "LabelID" : "MomDispatcherOrderId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "8d9c8393-4e35-4388-bcd4-a19a6e7ea997",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "983c9814-bfb6-497a-ac06-9664af937569",
            "EnableRtrim" : true
          }, {
            "ID" : "d71f1caa-9125-4cff-8bcd-099674ca42ad",
            "LabelID" : "MomDispatcherOrderId_batchComponentOrderId",
            "ChildAssociations" : [ ],
            "ColumnID" : "6abc4edf-7139-4c13-9486-7605667e6ed5",
            "Code" : "batchComponentOrderId",
            "Name" : "零件订单分批ID",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "27f46562-1bbc-46f8-9885-5399e8c9e5b9",
            "EnableRtrim" : true
          }, {
            "ID" : "7af83a84-7918-4d24-8f42-d96207338b5f",
            "LabelID" : "MomDispatcherOrderId_partOrderPlanId",
            "ChildAssociations" : [ ],
            "ColumnID" : "f062a811-573f-4b06-8346-88c4ed9e0b23",
            "Code" : "partOrderPlanId",
            "Name" : "部件订单ID",
            "MDataType" : "String",
            "Length" : 1000,
            "IsRefElement" : true,
            "RefElementID" : "16094eec-8fdb-456e-889c-e6f025c395dd",
            "EnableRtrim" : true
          }, {
            "ID" : "61412ae4-89e8-4fe8-a221-263405fdcd24",
            "LabelID" : "MomDispatcherOrderId_materialId",
            "ChildAssociations" : [ ],
            "ColumnID" : "ca5bc6c6-db27-4bf8-ab83-62b54e7e6e03",
            "Code" : "materialId",
            "Name" : "物料ID",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "0005b37c-e90d-419b-9b76-e4bfae51850c",
            "EnableRtrim" : true
          }, {
            "ID" : "d51ce92e-71f4-4c04-8e54-d46832e0e2a0",
            "LabelID" : "MomDispatcherOrderId_componentGid",
            "ChildAssociations" : [ ],
            "ColumnID" : "c835a093-8c67-43d3-8061-e3908e72b693",
            "Code" : "componentGid",
            "Name" : "零件清单ID",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "eb8c3b4f-4e39-4e47-9c15-8264606e7a6e",
            "EnableRtrim" : true
          }, {
            "ID" : "6a766f3e-2215-412b-affb-cbf3c662c718",
            "LabelID" : "MomDispatcherOrderId_routingDetailId",
            "ChildAssociations" : [ ],
            "ColumnID" : "d179f18f-c500-4aaa-a1c6-c27ca3ac6e01",
            "Code" : "routingDetailId",
            "Name" : "工艺路线明细ID",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "469eabb8-cb1c-4598-8cb7-0023243a52ca",
            "EnableRtrim" : true
          }, {
            "ID" : "f9aca80a-1584-4394-ad4a-e9a64c094fc1",
            "LabelID" : "MomDispatcherOrderId_weldingTaskId",
            "ChildAssociations" : [ ],
            "ColumnID" : "e1e90d7d-a39b-4257-a701-7a639e436d91",
            "Code" : "weldingTaskId",
            "Name" : "焊接任务ID",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "86bbb727-cb65-425e-b812-99501ed6f5eb",
            "EnableRtrim" : true
          }, {
            "ID" : "5b105e9d-5207-4764-8616-dd7b395a7143",
            "LabelID" : "MomDispatcherOrderId_batchNo",
            "ChildAssociations" : [ ],
            "ColumnID" : "49ef5c3a-bfff-48e8-aa30-adfe40423519",
            "Code" : "batchNo",
            "Name" : "批次号",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "52fae804-c64a-4c21-b807-a4bebd663f45",
            "EnableRtrim" : true
          }, {
            "ID" : "8e5eb996-6718-42b7-b8c4-6580f578b7a0",
            "LabelID" : "MomDispatcherOrderId_qty",
            "ChildAssociations" : [ ],
            "ColumnID" : "ed210997-b4be-4f16-b7ca-06cd9b8c27ab",
            "Code" : "qty",
            "Name" : "计划数量",
            "MDataType" : "Integer",
            "IsRefElement" : true,
            "RefElementID" : "2b55fbd5-0f04-427e-98e9-072cebe57b78",
            "EnableRtrim" : true
          }, {
            "ID" : "f6058f99-8bf5-459b-9301-c19e04661429",
            "LabelID" : "MomDispatcherOrderId_finishedNum",
            "ChildAssociations" : [ ],
            "ColumnID" : "682a630d-8cb8-4f10-9b7d-36acfe08afec",
            "Code" : "finishedNum",
            "Name" : "已报数量",
            "MDataType" : "Decimal",
            "Length" : 18,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "1524d2f5-f2c7-4ed4-bd5f-77057fe6e56d",
            "EnableRtrim" : true
          }, {
            "ID" : "dff3afc9-c51e-43f9-8328-2430422db094",
            "LabelID" : "MomDispatcherOrderId_wasteQty",
            "ChildAssociations" : [ ],
            "ColumnID" : "b9afe50c-93d1-449f-987e-8d04f88c974a",
            "Code" : "wasteQty",
            "Name" : "报废数量",
            "MDataType" : "Integer",
            "IsRefElement" : true,
            "RefElementID" : "9e09e476-3d04-4606-8000-f346020586d5",
            "EnableRtrim" : true
          }, {
            "ID" : "47d64f66-5f87-4c74-ad62-f1c10f6d492c",
            "LabelID" : "MomDispatcherOrderId_jobNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "7ed101d1-0fb4-442a-9515-d435de98a585",
            "Code" : "jobNumber",
            "Name" : "工号",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "4de86d62-1a85-4894-af6f-84c13d3ff951",
            "EnableRtrim" : true
          }, {
            "ID" : "35a998c0-6f44-4e7b-ad76-0718890aa2f9",
            "LabelID" : "MomDispatcherOrderId_partsDrawingNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "a26eb088-f79c-46c9-ae4a-26e460cd4d0a",
            "Code" : "partsDrawingNumber",
            "Name" : "部件图号",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "b71db29c-78a2-4911-91dc-771a395514fb",
            "EnableRtrim" : true
          }, {
            "ID" : "ed0b4573-1ce1-4b7a-80aa-f35d0b3575e8",
            "LabelID" : "MomDispatcherOrderId_partsDrawingName",
            "ChildAssociations" : [ ],
            "ColumnID" : "82d7af40-c2fa-4f8d-881e-0517e2f25c25",
            "Code" : "partsDrawingName",
            "Name" : "部件名称",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "b01b87a9-4298-43f9-8a5b-c0fb9e9f67df",
            "EnableRtrim" : true
          }, {
            "ID" : "a6bb4190-b3a9-4ac4-92d7-8f63d5f09de5",
            "LabelID" : "MomDispatcherOrderId_componentDrawingNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "251f56e8-45d5-48c4-93c0-b4859cf528a6",
            "Code" : "componentDrawingNumber",
            "Name" : "零件图号",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "ca13f1e8-f9d7-4e8a-b5d1-9e89195e976d",
            "EnableRtrim" : true
          }, {
            "ID" : "a0104ca6-23ca-4614-881a-78c7f38f99d6",
            "LabelID" : "MomDispatcherOrderId_componentDrawingName",
            "ChildAssociations" : [ ],
            "ColumnID" : "9a160bae-0857-4167-a0e4-e7bea10b5b69",
            "Code" : "componentDrawingName",
            "Name" : "零件名称",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "44ced4ab-503e-4034-9ed4-61827a345017",
            "EnableRtrim" : true
          }, {
            "ID" : "b1a89891-6bcc-475e-903b-1b91c32f4cf7",
            "LabelID" : "MomDispatcherOrderId_processName",
            "ChildAssociations" : [ ],
            "ColumnID" : "1584159c-3cd0-4cc3-b21d-2f11ff88d453",
            "Code" : "processName",
            "Name" : "工序名称",
            "MDataType" : "String",
            "Length" : 2000,
            "IsRefElement" : true,
            "RefElementID" : "7869fd81-e1ed-47f6-852e-fda8f3673e34",
            "EnableRtrim" : true
          }, {
            "ID" : "6602bd70-a54e-4e33-8397-666c5da03cc3",
            "LabelID" : "MomDispatcherOrderId_processContent",
            "ChildAssociations" : [ ],
            "ColumnID" : "b61c3632-c952-4c40-aa3d-5ed79db78703",
            "Code" : "processContent",
            "Name" : "工序内容",
            "MDataType" : "String",
            "Length" : 2000,
            "IsRefElement" : true,
            "RefElementID" : "98dbbd7d-4236-45b2-a98d-cb9f3842c675",
            "EnableRtrim" : true
          }, {
            "ID" : "b8196e9d-a71f-4ceb-97b6-27643fe6c982",
            "LabelID" : "MomDispatcherOrderId_processNo",
            "ChildAssociations" : [ ],
            "ColumnID" : "13dc524e-c39d-4184-b463-52b545517e80",
            "Code" : "processNo",
            "Name" : "工序编码",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "998a1a4d-9556-43b9-bf66-ec11d0e242d5",
            "EnableRtrim" : true
          }, {
            "ID" : "6fcdaf75-4a53-45db-9f03-757f89e4abbf",
            "LabelID" : "MomDispatcherOrderId_processSerialNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "50c58741-8590-40dd-be9c-6d70fb15b0be",
            "Code" : "processSerialNumber",
            "Name" : "工序序号",
            "MDataType" : "String",
            "Length" : 10,
            "IsRefElement" : true,
            "RefElementID" : "734bcd1b-ef08-45b1-9f40-3da4082827c4",
            "EnableRtrim" : true
          }, {
            "ID" : "f0c56eca-fb07-49eb-8565-aacd5488a5d0",
            "LabelID" : "MomDispatcherOrderId_singleManHour",
            "ChildAssociations" : [ ],
            "ColumnID" : "ae8d71b4-25d0-4803-86d1-def038f89112",
            "Code" : "singleManHour",
            "Name" : "单件工时(分钟)",
            "MDataType" : "Decimal",
            "Length" : 10,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "1c978a47-ee00-47fe-8918-eea8890e5f82",
            "EnableRtrim" : true
          }, {
            "ID" : "250353e5-f353-4f2d-a3cb-d7d155b8b24c",
            "LabelID" : "MomDispatcherOrderId_quasiManHour",
            "ChildAssociations" : [ ],
            "ColumnID" : "7ad6a7ce-bbcb-4863-9961-8018972ab85e",
            "Code" : "quasiManHour",
            "Name" : "准结工时(分钟)",
            "MDataType" : "Decimal",
            "Length" : 10,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "a8ebd38d-1147-4a3a-9e98-6634d73d5180",
            "EnableRtrim" : true
          }, {
            "ID" : "72ac4c2a-0939-405d-b673-bd7737e28be2",
            "LabelID" : "MomDispatcherOrderId_baseTotalManHour",
            "ChildAssociations" : [ ],
            "ColumnID" : "63b5920d-ab77-4c17-b22f-bea7748a152a",
            "Code" : "baseTotalManHour",
            "Name" : "合计工时(分钟)",
            "MDataType" : "Decimal",
            "Length" : 10,
            "Precision" : 2,
            "IsRefElement" : true,
            "RefElementID" : "7651fe4b-cffc-4482-8934-bf0ef2d10f43",
            "EnableRtrim" : true
          }, {
            "ID" : "8c5e61a3-f139-424f-80bb-0d49799477b5",
            "LabelID" : "MomDispatcherOrderId_beginDate",
            "ChildAssociations" : [ ],
            "ColumnID" : "388068af-ae44-4028-9bd7-bb53b55b139a",
            "Code" : "beginDate",
            "Name" : "计划开始时间",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "4bf2ae7d-bc5a-4118-8183-752ff2ced8f0",
            "EnableRtrim" : true
          }, {
            "ID" : "bbcb6e16-ac4b-49af-8ae8-f9fb592990a7",
            "LabelID" : "MomDispatcherOrderId_endDate",
            "ChildAssociations" : [ ],
            "ColumnID" : "bfa59667-385a-4850-82b6-90bd8145ab21",
            "Code" : "endDate",
            "Name" : "计划结束时间",
            "MDataType" : "DateTime",
            "IsRefElement" : true,
            "RefElementID" : "8793d354-2fe2-40fb-a9a6-5e5e86cfd17f",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "40f84b2e-8f64-4df3-a132-7bfffbd8bc83",
          "RefModelName" : "派工单",
          "RefModelCode" : "dispatchOrder",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZPG.DGMOMGLHQYSCZXBZPG.Back",
          "RefObjectID" : "cdf5534b-a2e6-47be-8c08-4c7c1b55c60b",
          "RefObjectCode" : "dispatchOrder",
          "RefObjectName" : "班组派工单派工",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "983c9814-bfb6-497a-ac06-9664af937569",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "5182d8f3-19ca-4234-a08b-b18182dc8875",
            "TargetElementDisplay" : "派工单Id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "dispatchOrder",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZPG.DGMOMGLHQYSCZXBZPG.Back.dispatchOrder"
          }
        } ],
        "ColumnID" : "ab21a522-a153-452d-873a-d6b03913e1f0",
        "Code" : "MomDispatcherOrderId",
        "Name" : "派工单Id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3daca667-7d98-4fd3-a38a-a96fae6f1439",
        "LabelID" : "MomOriginalWorkHours",
        "ChildAssociations" : [ ],
        "ColumnID" : "12ac0d09-1436-424b-aafe-98ff13a5e3c4",
        "Code" : "MomOriginalWorkHours",
        "Name" : "原始工时",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "6aca45aa-43c9-4ab4-9e1a-15b4d953d3d1",
        "LabelID" : "MomActualHour",
        "ChildAssociations" : [ ],
        "ColumnID" : "7c6e4d6d-64d7-480f-9056-174a6a31fd05",
        "Code" : "MomActualHour",
        "Name" : "调整工时",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "d03facd0-040f-4b47-ae1a-b86a6fa02cb7",
        "LabelID" : "MomAuditStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "6fc60dc5-8371-4b59-83ae-53084bceac8a",
        "Code" : "MomAuditStatus",
        "Name" : "审核状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYGSPZB.DGMOMGLHQYGSPZB.MomAuditStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "Name" : "未审核",
          "StringIndex" : "0",
          "Value" : "0"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYGSPZB.DGMOMGLHQYGSPZB.MomAuditStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "Name" : "审核通过",
          "StringIndex" : "1",
          "Value" : "1"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYGSPZB.DGMOMGLHQYGSPZB.MomAuditStatus.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "Name" : "驳回",
          "StringIndex" : "2",
          "Value" : "2"
        } ]
      }, {
        "ID" : "8aa7b0d7-c013-45af-bdf4-0e229c8bf486",
        "LabelID" : "MomAuditUser",
        "ChildAssociations" : [ {
          "ID" : "76ec2074-48e7-45c9-80d5-cffc42cb66e9",
          "RefElementCollection" : [ {
            "ID" : "bde325af-4f67-4fd3-be28-19404fa08c92",
            "LabelID" : "MomAuditUser_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "634b6100-feab-41e0-be8f-6f30987ac7fd",
            "Code" : "ID",
            "Name" : "ID",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "EnableRtrim" : true
          }, {
            "ID" : "1dbb04c7-c1f1-4c8a-be1b-9d086b7ae08d",
            "LabelID" : "MomAuditUser_Code",
            "ChildAssociations" : [ ],
            "ColumnID" : "3c737876-3ae5-4018-960e-b9337a0afb94",
            "Code" : "Code",
            "Name" : "编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "9d25e0d7-0fb7-435f-a2de-438d371b97e4",
            "EnableRtrim" : true
          }, {
            "ID" : "272e368d-cc43-4c92-95e1-59a33a7aecde",
            "LabelID" : "MomAuditUser_Name",
            "ChildAssociations" : [ ],
            "ColumnID" : "55569631-de1d-46a5-bf27-2d9663989d58",
            "Code" : "Name",
            "Name" : "名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "94fd1572-613c-4973-bf79-12e33c16a9ec",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
          "RefModelName" : "用户",
          "RefModelCode" : "GspUser",
          "RefModelPkgName" : "Inspur.GS.Gsp.Sys.User",
          "RefObjectID" : "c8b9b61f-fc8b-4d5f-921b-4f56a3b00a08",
          "RefObjectCode" : "GspUser",
          "RefObjectName" : "用户",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "SourceElementDisplay" : "ID",
            "TargetElement" : "8aa7b0d7-c013-45af-bdf4-0e229c8bf486",
            "TargetElementDisplay" : "审核人"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "ef6fc4f6-b2d8-4684-98d0-7acaa9d8350f",
        "Code" : "MomAuditUser",
        "Name" : "审核人",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "7fc588ee-8650-48e8-9763-eba8d58dbf3d",
        "LabelID" : "MomAuditTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "ef8f3ba4-17c7-49cb-876f-903b4a4d9cac",
        "Code" : "MomAuditTime",
        "Name" : "审核时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "2b6bbb03-8a4c-47dd-abee-d0946e3b4901",
        "LabelID" : "MomAdjuster",
        "ChildAssociations" : [ {
          "ID" : "3c91fd35-5dd0-4fdd-82bd-46048a488156",
          "RefElementCollection" : [ {
            "ID" : "c158fe87-b36c-4fbc-a9f2-59bde8091cdc",
            "LabelID" : "MomAdjuster_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "634b6100-feab-41e0-be8f-6f30987ac7fd",
            "Code" : "ID",
            "Name" : "ID",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "EnableRtrim" : true
          }, {
            "ID" : "f148901b-d0c7-41b7-bd04-db3077b64bbd",
            "LabelID" : "MomAdjuster_Code",
            "ChildAssociations" : [ ],
            "ColumnID" : "3c737876-3ae5-4018-960e-b9337a0afb94",
            "Code" : "Code",
            "Name" : "编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "9d25e0d7-0fb7-435f-a2de-438d371b97e4",
            "EnableRtrim" : true
          }, {
            "ID" : "e032a63a-2753-41ff-be10-8082a4fcaebb",
            "LabelID" : "MomAdjuster_Name",
            "ChildAssociations" : [ ],
            "ColumnID" : "55569631-de1d-46a5-bf27-2d9663989d58",
            "Code" : "Name",
            "Name" : "名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "94fd1572-613c-4973-bf79-12e33c16a9ec",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
          "RefModelName" : "用户",
          "RefModelCode" : "GspUser",
          "RefModelPkgName" : "Inspur.GS.Gsp.Sys.User",
          "RefObjectID" : "c8b9b61f-fc8b-4d5f-921b-4f56a3b00a08",
          "RefObjectCode" : "GspUser",
          "RefObjectName" : "用户",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "SourceElementDisplay" : "ID",
            "TargetElement" : "2b6bbb03-8a4c-47dd-abee-d0946e3b4901",
            "TargetElementDisplay" : "调整人"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "8f0cd34c-f241-40a9-8057-8e69b2cdcc83",
        "Code" : "MomAdjuster",
        "Name" : "调整人",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a801237c-d450-4ddd-8194-72eb6119bf4b",
        "LabelID" : "MomAdjustTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "ba0740c3-84cd-45fc-8337-f6b7a8db6002",
        "Code" : "MomAdjustTime",
        "Name" : "调整时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "9a6838ac-ca42-411f-b1fc-4cb5e4669914",
        "LabelID" : "MomCodeNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "6ff0f620-9508-4d42-a190-f423b608875d",
        "Code" : "MomCodeNumber",
        "Name" : "流程号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "9b3dcd72-83ca-429e-8b79-bf640ee744ce",
        "LabelID" : "MomBhbzMxId",
        "ChildAssociations" : [ {
          "ID" : "91a6d843-4797-403e-9f47-3b1f5725437f",
          "RefElementCollection" : [ {
            "ID" : "8a3a9b4d-2720-4823-8678-833f80825e1b",
            "LabelID" : "MomBhbzMxId_MomCodeNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "88df8729-4885-4c0e-8897-b8bbfd8a006d",
            "Code" : "MomCodeNumber",
            "Name" : "编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "79dedc53-388e-4cf3-8659-f5b077b3a466",
            "EnableRtrim" : true
          }, {
            "ID" : "fa29307d-cfcc-463d-a6a5-c7fa8766451c",
            "LabelID" : "MomBhbzMxId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "38f39488-2bbf-4d5f-895d-794efd8a952f",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "910abc82-e012-4cae-a0ef-9a39d0c97ee4",
            "EnableRtrim" : true
          }, {
            "ID" : "ce1fe10a-e8f9-46e8-ae90-b275c92ca303",
            "LabelID" : "MomBhbzMxId_MomComponentBatchId",
            "ChildAssociations" : [ ],
            "ColumnID" : "bef760bb-2e4a-4ad7-908a-af10f5ac0380",
            "Code" : "MomComponentBatchId",
            "Name" : "零件分批订单id",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "e588114b-5d65-45bc-8dd8-568628cb5cfd",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "92b33341-8dda-4725-8227-d16eebd1fb0a",
          "RefModelName" : "编号编制",
          "RefModelCode" : "DGMOMGLHQYSCZXBHBZ",
          "RefObjectID" : "76a44b4f-e5df-40ad-9700-87f7fb42fa2d",
          "RefObjectCode" : "DGMOMGLHQYSCZXBHBZMX",
          "RefObjectName" : "编号编制明细",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "910abc82-e012-4cae-a0ef-9a39d0c97ee4",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "9b3dcd72-83ca-429e-8b79-bf640ee744ce",
            "TargetElementDisplay" : "编号编制明细Id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLHQYSCZXBHBZ",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back.DGMOMGLHQYSCZXBHBZ"
          }
        } ],
        "ColumnID" : "95082608-a92d-495f-a640-15b873e66ad9",
        "Code" : "MomBhbzMxId",
        "Name" : "编号编制明细Id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "3571ee0c-384b-4820-a169-cbfe066ea58a",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "aaa8c195-5a6e-45e7-9bdf-e542d922fe69"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "448beb62-5d7b-4c5a-9b9e-22138a4849b3",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "c7541e7b-bb72-4d8e-929b-c9a2a002cd22"
    },
    "Variables" : {
      "ID" : "b36b4be5-941a-4469-be04-6fb863a746bc",
      "Code" : "DGMOMGLHQYGSPZBVariable",
      "Name" : "工时配置表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSCZXBZBG.DGMOMGLHQYSCZXBZBG.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSCZXBZBG/bo-dgmomglhqysczxbzbg-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}