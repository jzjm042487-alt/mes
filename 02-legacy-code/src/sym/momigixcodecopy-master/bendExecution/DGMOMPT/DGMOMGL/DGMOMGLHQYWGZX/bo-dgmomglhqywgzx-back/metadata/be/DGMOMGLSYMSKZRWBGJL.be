{
  "Header" : {
    "Code" : "DGMOMGLSYMSKZRWBGJL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "深孔钻任务报工记录",
    "FileName" : "DGMOMGLSYMSKZRWBGJL.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "深孔钻任务报工记录",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "d29a5729-67ff-4a60-85e8-d8dbb7015b86",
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
      "ID" : "0d5a0d48-0c68-4e27-8ccd-d19713d51bf1",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMSKZRWBGJL.be",
      "Name" : "DGMOMGLSYMSKZRWBGJL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "d29a5729-67ff-4a60-85e8-d8dbb7015b86",
    "Code" : "DGMOMGLSYMSKZRWBGJL",
    "Name" : "深孔钻任务报工记录",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "ea42309f-0619-483a-93a1-f0c6ab8599aa"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "8e206782-1016-42d4-b08c-1081bb2df531",
      "Code" : "DGMOMGLSYMSKZRWBGJL",
      "Name" : "深孔钻任务报工记录",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMSKZRWBGJL.DGMOMGLSYMSKZRWBGJL",
      "ContainElements" : [ {
        "ID" : "f0628f93-a44d-4ced-8d76-900d10a407b0",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "f5b7ebc5-2c28-4e39-8c97-8b6059974b8e",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "ea42309f-0619-483a-93a1-f0c6ab8599aa",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "3d3a8f81-b0d1-4d21-b9ea-59f6adc9bba9",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "00ec93d4-b427-4210-ae4a-8541acfa7dcb",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "95ed450b-757b-4df3-b1d7-4474d5d4f569",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "b40eb05e-2cbd-4103-8ba0-96dae7a8e1e4",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "4964d0aa-2d99-4357-8dcd-7ecb45c11dbe",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "49894435-c403-4a31-96ee-59ae7a2121ed",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "a2e6382f-1f89-4bf9-9393-b52550d8ea1a",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2fe0e9f9-a84c-495a-a9ae-59a7a81e0380",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "0a37e2f9-3985-4da1-98ba-e8abec31b421",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1b090278-9d13-4a24-98a3-3d9abf0b6ee8",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "751dc0bf-f6e7-46db-a67e-fb7e34bebcf9",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d3a573f4-7130-4205-b9ae-f4d3fc445a62",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "ece204e4-5480-4966-b6d1-750bbd6178af",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "fbe29e90-3d4f-4fc4-87c7-f0a45b36882e",
          "Code" : "MomCreateEdit_LastChangedById",
          "Name" : "最后修改人ID",
          "MDataType" : "String",
          "Length" : 36,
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
          "0a37e2f9-3985-4da1-98ba-e8abec31b421" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "751dc0bf-f6e7-46db-a67e-fb7e34bebcf9" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        }, {
          "a2e6382f-1f89-4bf9-9393-b52550d8ea1a" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "ece204e4-5480-4966-b6d1-750bbd6178af" : "5001a33f-bc80-478d-a669-a4728588686c"
        }, {
          "4964d0aa-2d99-4357-8dcd-7ecb45c11dbe" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "95ed450b-757b-4df3-b1d7-4474d5d4f569" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "cf85bae5-e4a8-4428-89c4-df8d9d99a82f",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "115d42bb-24a6-4562-be3c-3a47f5323b92",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "f95ac356-a688-4c8c-b001-b555efe51810",
        "LabelID" : "workNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "2765cf25-74f7-4ebe-98e0-72fa18c175be",
        "Code" : "workNo",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "26351c77-9e87-4bde-a013-954ab0c9d4a7",
        "LabelID" : "assemblyDrawingNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "070af789-fbe0-4c17-99a1-26616a1cf5ff",
        "Code" : "assemblyDrawingNo",
        "Name" : "部件图号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "0c8bf99a-3fc2-4176-9794-837bb2c50fdf",
        "LabelID" : "partDrawingNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "41be778e-b9d6-406f-a372-551352e72b8a",
        "Code" : "partDrawingNo",
        "Name" : "零件图号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "ffcf2919-aca9-41ca-8878-30cfa0200b37",
        "LabelID" : "partName",
        "ChildAssociations" : [ ],
        "ColumnID" : "3afbf557-9bfd-4b38-bd04-445a886d0ddc",
        "Code" : "partName",
        "Name" : "零件名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "a1c8657c-564c-4ebc-a216-fd3f877683a5",
        "LabelID" : "drillingStartTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "af57e7f9-496e-435f-bcc4-feacef430ea4",
        "Code" : "drillingStartTime",
        "Name" : "钻孔开始时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "d6e3c4eb-1531-4d30-a18e-d0cc88446652",
        "LabelID" : "drillingEndTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "3c2975b9-aeb0-4111-8608-edeb4f3bef9b",
        "Code" : "drillingEndTime",
        "Name" : "钻孔结束时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "17e68389-37c5-4a35-ad87-436b4f76c871",
        "LabelID" : "actualDrillQty",
        "ChildAssociations" : [ ],
        "ColumnID" : "fa5bf384-045b-426a-950e-92586cddba8c",
        "Code" : "actualDrillQty",
        "Name" : "实际钻孔数量",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "ee1744a4-ae35-482a-a41b-6b4af929ecfa",
        "LabelID" : "shift",
        "ChildAssociations" : [ ],
        "ColumnID" : "cc6f9c28-7257-48a1-adb0-a8cd757c94ea",
        "Code" : "shift",
        "Name" : "班次",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1593bd8d-fb70-43f8-987f-102a88a14261",
        "LabelID" : "operator",
        "ChildAssociations" : [ ],
        "ColumnID" : "b8068c89-b031-487a-a362-41e887cd1b9b",
        "Code" : "operator",
        "Name" : "报工人员",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "723cfb73-39dc-4fe6-a27a-827ed5ff9597",
        "LabelID" : "actualProcessTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "8a3826d0-4aa7-4d53-8e82-ef4ff58ed713",
        "Code" : "actualProcessTime",
        "Name" : "实际加工时间",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "555c8955-dff8-4ba8-a9b9-4c0a27d893a1",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "cf85bae5-e4a8-4428-89c4-df8d9d99a82f"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "f0628f93-a44d-4ced-8d76-900d10a407b0",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "d29a5729-67ff-4a60-85e8-d8dbb7015b86"
    },
    "Variables" : {
      "ID" : "bfef7bd9-333d-40fc-8762-ae0f6254908c",
      "Code" : "DGMOMGLSYMSKZRWBGJLVariable",
      "Name" : "深孔钻任务报工记录变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}