{
  "Header" : {
    "Code" : "DGMOMGLSYMDGBL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "短管备料",
    "FileName" : "DGMOMGLSYMDGBL.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "0b28490a-66d3-4e92-9d1c-7bdec364ba6f",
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
      "ID" : "9d2caf63-4593-4b3e-a1c5-a5cc45de4a10",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMDGBL.be",
      "Name" : "DGMOMGLSYMDGBL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "0b28490a-66d3-4e92-9d1c-7bdec364ba6f",
    "Code" : "DGMOMGLSYMDGBL",
    "Name" : "短管备料",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "1561e992-b5ce-41ed-819e-e757105fd996"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "c2e34b43-2550-479c-8aef-407ad95b7586",
      "Code" : "DGMOMGLSYMDGBL",
      "Name" : "短管备料",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMDGBL.DGMOMGLSYMDGBL",
      "ContainElements" : [ {
        "ID" : "f3ec959f-8850-454c-975d-350526baef9f",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "1112efbe-055b-4a3a-9d56-2b7d174d3652",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "1561e992-b5ce-41ed-819e-e757105fd996",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "2b9cf89c-da23-4a6b-9e83-e04689a791cf",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "ed51fea9-70e8-4484-bc4e-5f1774b42a98",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "58c92aa2-049e-4ea0-b6df-8f543453f3c6",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1dc675b6-8900-4a41-a6ac-ead83c8e2c63",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "0cecaca1-3c66-4186-a1e4-5ce51631965f",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "72fa4032-9392-43b4-a6dc-b4151027eab4",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "b7ba6373-eb50-4533-af9b-be360cbe152f",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "d4c6bd25-693c-4060-b043-745ca30f5909",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "5b79eb8e-3faa-4fc4-8203-d696c34511a6",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "2c341425-e631-4e99-b510-dceecd6fe956",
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
          "58c92aa2-049e-4ea0-b6df-8f543453f3c6" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "5b79eb8e-3faa-4fc4-8203-d696c34511a6" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "b7ba6373-eb50-4533-af9b-be360cbe152f" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "0cecaca1-3c66-4186-a1e4-5ce51631965f" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "a1fa44db-fced-4f0b-9e47-443273194edd",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "61bc74e8-d656-45b1-a70e-a72b54b09700",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "1989c6f2-424e-4eb6-823d-565da987180f",
        "LabelID" : "MomJobNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "a97a36c3-4cc3-4cc1-988b-67d2130d19b2",
        "Code" : "MomJobNumber",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3096a209-8bf4-4ce8-ba79-bbbf68f3bc0d",
        "LabelID" : "MomPartDrawingNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "0f483ebe-82ed-4269-b50b-511d065ed005",
        "Code" : "MomPartDrawingNumber",
        "Name" : "部件号",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      }, {
        "ID" : "c87739d2-ec80-45b4-b0b5-1a370e737607",
        "LabelID" : "MomLenth",
        "ChildAssociations" : [ ],
        "ColumnID" : "61f4d69a-baea-43d2-8427-c4c4475d3134",
        "Code" : "MomLenth",
        "Name" : "管段长度",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "bed57b80-2443-4eb7-93df-bb8dbc3cefc7",
        "LabelID" : "MomMaterial",
        "ChildAssociations" : [ ],
        "ColumnID" : "0aa13e79-9e0b-43d4-b837-2751e0fa705a",
        "Code" : "MomMaterial",
        "Name" : "材质",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "91fb6130-6ea2-46d1-bf1c-48b9c3e8bd89",
        "LabelID" : "MomSpecifications",
        "ChildAssociations" : [ ],
        "ColumnID" : "37068736-633c-4e21-b136-10480486f121",
        "Code" : "MomSpecifications",
        "Name" : "规格",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "279cb34d-28a6-476c-a58f-f4403049e1e0",
        "LabelID" : "MomLeftChamfer",
        "ChildAssociations" : [ ],
        "ColumnID" : "290056eb-58b4-4a11-946a-6e9842882c26",
        "Code" : "MomLeftChamfer",
        "Name" : "左倒角",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "bdac6a0f-0a18-43c0-b4cc-2820a8bcc549",
        "LabelID" : "MomRightChamfer",
        "ChildAssociations" : [ ],
        "ColumnID" : "006d4752-cc35-467e-baec-26fbe2940257",
        "Code" : "MomRightChamfer",
        "Name" : "右倒角",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "48bd565e-74ee-44f6-8163-a526373e0952",
        "LabelID" : "MomTaskState",
        "ChildAssociations" : [ ],
        "ColumnID" : "cb3a258a-4a43-41de-b388-83bd2825585b",
        "Code" : "MomTaskState",
        "Name" : "任务状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMDGBL.DGMOMGLSYMDGBL.MomTaskState.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未完成"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMDGBL.DGMOMGLSYMDGBL.MomTaskState.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "已完成"
        } ]
      }, {
        "ID" : "f8767a75-745c-4fdb-b98c-f99966c1f8f3",
        "LabelID" : "MomJCID",
        "ChildAssociations" : [ ],
        "ColumnID" : "6e438749-9499-472c-9e6a-2c45a1952619",
        "Code" : "MomJCID",
        "Name" : "接长计划ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1b16c93a-beb7-4c97-a4d8-338917e00fef",
        "LabelID" : "MomPipeSegNum",
        "ChildAssociations" : [ ],
        "ColumnID" : "279341d2-780e-48c5-ad87-d7fe9faa7da9",
        "Code" : "MomPipeSegNum",
        "Name" : "序号",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "1690b072-79f3-432c-93a0-dfa0fc182917",
        "LabelID" : "MomBLTaskId",
        "ChildAssociations" : [ ],
        "ColumnID" : "cd48a482-eca7-459f-8ba6-f1912d2fcf23",
        "Code" : "MomBLTaskId",
        "Name" : "备料任务ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "14f5fb99-4b7a-42a9-84a3-e244f188f256",
        "LabelID" : "MomPalletNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "44466a78-018a-4380-9ad9-e72a03906716",
        "Code" : "MomPalletNo",
        "Name" : "托号",
        "MDataType" : "Integer",
        "EnableRtrim" : true
      }, {
        "ID" : "6dbf0a1e-c3ab-4ef3-a3c7-4d0a51a4c3a2",
        "LabelID" : "MomProductionLineId",
        "ChildAssociations" : [ ],
        "ColumnID" : "b49c2c2a-baba-49c2-8281-de47de6908d4",
        "Code" : "MomProductionLineId",
        "Name" : "产线ID",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "05bbf471-993a-483a-918e-7fe91c533adf",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "f3ec959f-8850-454c-975d-350526baef9f",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "0b28490a-66d3-4e92-9d1c-7bdec364ba6f"
    },
    "Variables" : {
      "ID" : "4efebd71-a9fd-493a-a305-490c74dc9660",
      "Code" : "DGMOMGLSYMDGBLVariable",
      "Name" : "短管备料变量",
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