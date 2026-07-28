{
  "Header" : {
    "Code" : "DGMOMGLSYMYHGBHBGJL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "氩弧管板焊报工记录表",
    "FileName" : "DGMOMGLSYMYHGBHBGJL.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : {
      "zh-CHS" : "氩弧管板焊报工记录表",
      "en" : "",
      "zh-CHT" : ""
    },
    "ID" : "320efcf9-5633-413d-b376-0eaa50186b55",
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
      "ID" : "7799ed51-0ee7-435e-9442-82a09cc3508a",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMYHGBHBGJL.be",
      "Name" : "DGMOMGLSYMYHGBHBGJL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "320efcf9-5633-413d-b376-0eaa50186b55",
    "Code" : "DGMOMGLSYMYHGBHBGJL",
    "Name" : "氩弧管板焊报工记录表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "3b3a5f33-6365-4168-89bd-a8651bbc433a"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "a3d5958e-8e8a-414a-b6e0-7c30036c7b88",
      "Code" : "DGMOMGLSYMYHGBHBGJL",
      "Name" : "氩弧管板焊报工记录表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMYHGBHBGJL.DGMOMGLSYMYHGBHBGJL",
      "ContainElements" : [ {
        "ID" : "1d6a8d7b-5a2d-4b24-b0b5-c536e30a5f86",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "896bbc6d-5467-4833-85e3-79d3e3fcaddf",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "3b3a5f33-6365-4168-89bd-a8651bbc433a",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "45b5ee27-2c4b-4794-8001-3781aec8b786",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "9f605d2a-102b-48b1-a2ae-a47a5f809d01",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "941b9131-e66e-49ed-99eb-a8eb72a23dac",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "fae54a73-c468-4fed-b723-301c958a2e26",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "d24abcbc-3642-4147-93da-bde6062f583d",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "8d31c7af-3150-412c-a843-90457a46aee0",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "f46b736c-4b39-4242-b77d-82931e02dd63",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "abcceb60-11bf-449a-8807-37577ac01d04",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "1e2bdd20-d207-47f7-9df7-73188f3a574a",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0f073170-6373-4a5a-bbbe-d7a0bd858e73",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "9b52cfcb-b36b-4886-ab2e-de522f1bcf34",
          "LabelID" : "MomCreateEdit_CreatedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "297692bc-9e2a-41ac-900c-06e940d33e2f",
          "Code" : "MomCreateEdit_CreatedById",
          "Name" : "创建人ID",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "f32f80f1-f71c-4107-82b0-00ba9de13c0f",
          "LabelID" : "MomCreateEdit_LastChangedById",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "8e652002-37e9-4c98-8440-a766301c4315",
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
          "f46b736c-4b39-4242-b77d-82931e02dd63" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "d24abcbc-3642-4147-93da-bde6062f583d" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "f32f80f1-f71c-4107-82b0-00ba9de13c0f" : "5001a33f-bc80-478d-a669-a4728588686c"
        }, {
          "9b52cfcb-b36b-4886-ab2e-de522f1bcf34" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
        }, {
          "941b9131-e66e-49ed-99eb-a8eb72a23dac" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "1e2bdd20-d207-47f7-9df7-73188f3a574a" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "5c4f0d3d-0e8a-4943-a359-09a8bee63156",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "4c529d8d-7067-4fd9-95ce-be7e1c9788f3",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "bb74e231-2f05-4b88-8501-9d3da7420bed",
        "LabelID" : "workNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "eefb884a-3a09-4497-8384-c6c1143ab692",
        "Code" : "workNo",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "f6b7c473-3bfc-4bc2-810b-0ba511b7cfca",
        "LabelID" : "assemblyDrawingNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "7d387e21-602a-456a-9293-df6e4124109a",
        "Code" : "assemblyDrawingNo",
        "Name" : "部件图号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "7951bcb0-0834-424d-bd6a-cc1cf8e25a01",
        "LabelID" : "partDrawingNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "a82119f9-a486-4310-8c35-df8ccad1eeb7",
        "Code" : "partDrawingNo",
        "Name" : "零件图号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "16af1718-af2a-489c-b621-bf910cad0bd3",
        "LabelID" : "partName",
        "ChildAssociations" : [ ],
        "ColumnID" : "494ba202-9968-4586-bba3-e18a75d8c390",
        "Code" : "partName",
        "Name" : "零件名称",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "6bdc9ed0-b1d0-452d-ab4e-cf810858edba",
        "LabelID" : "equipmentName1",
        "ChildAssociations" : [ ],
        "ColumnID" : "c11a6d30-ba91-4bfc-82c1-9a904fc53379",
        "Code" : "equipmentName1",
        "Name" : "设备名称1",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "4ddda9f8-b6e3-4cc9-a5f5-73ce0daf89bf",
        "LabelID" : "equipmentName2",
        "ChildAssociations" : [ ],
        "ColumnID" : "f381f2c0-12d9-41d5-be7c-f68e830f7109",
        "Code" : "equipmentName2",
        "Name" : "设备名称2",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3d2020d9-42ce-459a-a3c9-f31bcea42b22",
        "LabelID" : "weldingStartTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "ba255c70-0e09-4d3f-9c68-5d6716be65ca",
        "Code" : "weldingStartTime",
        "Name" : "实际焊接开始时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "a9902dcf-bb0b-4d5d-9bd0-bbfec1b368d2",
        "LabelID" : "weldingEndTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "cc263ffb-f53e-4cca-bc0b-1017eae5e62f",
        "Code" : "weldingEndTime",
        "Name" : "实际焊接结束时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "75a370aa-3189-440b-8414-7d6048a77b6f",
        "LabelID" : "actualWeldCount",
        "ChildAssociations" : [ ],
        "ColumnID" : "08488b43-0509-4e80-985c-4c9cdc04c435",
        "Code" : "actualWeldCount",
        "Name" : "实际焊接头数",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "b4eefe4f-d505-4dff-8bfb-1c92f36d05e4",
        "LabelID" : "currentVoltage",
        "ChildAssociations" : [ ],
        "ColumnID" : "14d1e549-df2e-4b0c-9624-de67f2aa2f02",
        "Code" : "currentVoltage",
        "Name" : "电流电压",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "909d9ae5-8a36-4f6d-8c7d-73cc2af78552",
        "LabelID" : "weldingMaterial",
        "ChildAssociations" : [ ],
        "ColumnID" : "07467b50-5884-47c7-b994-93bdf1268900",
        "Code" : "weldingMaterial",
        "Name" : "焊材信息",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c27c163d-3710-4fb3-b241-706ad41c0c75",
        "LabelID" : "shift",
        "ChildAssociations" : [ ],
        "ColumnID" : "b3f4503b-5184-4183-adea-ced797804de0",
        "Code" : "shift",
        "Name" : "班次",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "6cb53ffe-769d-42d6-87ca-6cff4a71b59d",
        "LabelID" : "operator",
        "ChildAssociations" : [ ],
        "ColumnID" : "ca829ca3-886d-4c8b-b14c-fc10aa03386e",
        "Code" : "operator",
        "Name" : "报工人员",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "4059e2a0-af95-498d-820a-4862b9fcbc47",
        "LabelID" : "actualWeldingTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "70005a62-1a8b-4c8f-a766-d245d40944a2",
        "Code" : "actualWeldingTime",
        "Name" : "实际焊接时间",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "b786902d-9338-479a-92a9-caa6fb909e74",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "5c4f0d3d-0e8a-4943-a359-09a8bee63156"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "1d6a8d7b-5a2d-4b24-b0b5-c536e30a5f86",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "320efcf9-5633-413d-b376-0eaa50186b55"
    },
    "Variables" : {
      "ID" : "fb340183-ba33-4e73-b460-657960ec43c7",
      "Code" : "DGMOMGLSYMYHGBHBGJLVariable",
      "Name" : "氩弧管板焊报工记录表变量",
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