{
  "Header" : {
    "Code" : "DGMOMHQYCNXQBe",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
    "CertId" : null,
    "Name" : "设备产能详情",
    "FileName" : "DGMOMHQYCNXQBe.be",
    "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb",
    "Language" : null,
    "Extendable" : false,
    "ID" : "a16085a2-6927-4b66-97ab-ba9a8abbb3dc",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "fb5dffa9-a849-4a82-b17c-77f1943fe14d",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
      "Code" : "DGMOMHQYCNXQBe.be",
      "Name" : "DGMOMHQYCNXQBe.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb"
    }
  } ],
  "Content" : {
    "ID" : "a16085a2-6927-4b66-97ab-ba9a8abbb3dc",
    "Code" : "DGMOMHQYCNXQBe",
    "Name" : "设备产能详情",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
    "IsUseNamespaceConfig" : true,
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "758f8fc4-cdb2-4c75-b96d-b76b67e488f0",
      "Code" : "DGMOMHQYCNXQBe",
      "Name" : "设备产能详情",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMHQYCNXQBe.DGMOMHQYCNXQBe",
      "ContainElements" : [ {
        "ID" : "d9e85b1f-74ac-498e-bc9b-7ae0ac94e2b4",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "4825033a-facf-4d6a-b4d0-57f7a1bc2ba3",
        "Code" : "ID",
        "Name" : "ID",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "5d81706e-5ab9-49a8-bdb5-f2dabf9c1d31",
        "LabelID" : "ParentID",
        "ChildAssociations" : [ ],
        "ColumnID" : "7d099809-b32d-46d4-a2d6-dc746d8e2238",
        "Code" : "ParentID",
        "Name" : "上级对象主键",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "664a1be6-29df-4937-8d8b-2510300c988c",
        "LabelID" : "MominfoCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "07dee509-d878-4a9e-9e69-99d8fd21d9f0",
        "Code" : "MominfoCode",
        "Name" : "设备编号",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "4978f8d1-766a-4269-bd32-412d878bae3b",
        "LabelID" : "MomInfoName",
        "ChildAssociations" : [ ],
        "ColumnID" : "a7c833c0-c901-4cca-8eb6-68bb0771f869",
        "Code" : "MomInfoName",
        "Name" : "设备名字",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "632387da-bb21-4b32-9cc3-d256777487fe",
        "LabelID" : "MomInfoMaterial1",
        "ChildAssociations" : [ ],
        "ColumnID" : "a1b09cf3-7f95-499a-81b5-2a55caa41126",
        "Code" : "MomInfoMaterial1",
        "Name" : "材质1",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "618c8ff7-3aab-4b68-8fe4-8722943effcc",
        "LabelID" : "MomInfoMaterial12",
        "ChildAssociations" : [ ],
        "ColumnID" : "f7c203fc-d6a6-4794-ae3e-27038228ade3",
        "Code" : "MomInfoMaterial12",
        "Name" : "材质2",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "50a2b73d-7be9-44a6-9fdc-ceff12a17bc7",
        "LabelID" : "MomWalkThickness1",
        "ChildAssociations" : [ ],
        "ColumnID" : "05d751b3-6494-49ca-904e-4414eb930cbe",
        "Code" : "MomWalkThickness1",
        "Name" : "壁厚下限1",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "6555ae25-245d-436a-a3cd-b8b26aca134f",
        "LabelID" : "MomWalkThickness2",
        "ChildAssociations" : [ ],
        "ColumnID" : "0954cb45-827d-4ce5-bd81-e838bb42e35b",
        "Code" : "MomWalkThickness2",
        "Name" : "壁厚下限2",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "f81931b1-e327-4404-9acc-940db76528be",
        "LabelID" : "MomDiameter1",
        "ChildAssociations" : [ ],
        "ColumnID" : "a1ea24ba-af1c-4362-9e94-55af5fd900d9",
        "Code" : "MomDiameter1",
        "Name" : "直径上限1",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "6dba08bc-49a6-431e-8314-84dbef032a69",
        "LabelID" : "MomDiameter2",
        "ChildAssociations" : [ ],
        "ColumnID" : "33acf3e7-155c-4da3-b55f-f83e0b22963e",
        "Code" : "MomDiameter2",
        "Name" : "直径上限2",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "eebac2b5-a883-4294-845e-3b2d7f9133ba",
        "LabelID" : "MomBendingRa",
        "ChildAssociations" : [ ],
        "ColumnID" : "ddb0c2f9-5d1e-4b70-b523-56c7806059d4",
        "Code" : "MomBendingRa",
        "Name" : "弯曲半径",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "e5860473-5d9b-4e11-bbfa-e6ab5e30c06f",
        "LabelID" : "MomBendingAn",
        "ChildAssociations" : [ ],
        "ColumnID" : "ef96c23e-f509-4577-9e22-c0c0e659cc1c",
        "Code" : "MomBendingAn",
        "Name" : "弯曲角度",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "75ed5273-de92-4c78-97b8-d327eca701d2",
        "LabelID" : "MomStatisticalDi",
        "ChildAssociations" : [ ],
        "ColumnID" : "41092c55-f5ea-4172-b0c7-9523a81cf4f3",
        "Code" : "MomStatisticalDi",
        "Name" : "统计维度",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "200550e9-6e40-402c-83e5-d4633bee913a",
        "LabelID" : "MomTactTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "2ad35526-f329-48fa-a33d-6a4f2b1a321e",
        "Code" : "MomTactTime",
        "Name" : "生产节拍",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "55793065-f1f3-4055-b028-b0ea40c0e231",
        "LabelID" : "MomRemarks",
        "ChildAssociations" : [ ],
        "ColumnID" : "c8aba980-c966-47d1-b9e5-16f9822864ba",
        "Code" : "MomRemarks",
        "Name" : "备注",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "9c3f978a-df4c-498f-88c4-9b15ac19a284",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "6580ce7a-2298-4142-b360-b15ae88f8191",
        "Code" : "MomBy1",
        "Name" : "备用字段1",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "be281390-e448-486b-89b5-fe51b458ab0f",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "6a518ce6-74b5-4f9c-9f1f-528b8bfd9526",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "063a284d-a9b3-46e6-a51e-84a322335975",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "7a6ef1b8-0ce4-44cc-a4fc-6daa69736ab1",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "08b37778-86d0-42da-8bc7-b77b62c9b8ec",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "d7b75bc0-cadd-4220-afbf-7ff0362984c7",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "9752a05d-5557-4f7a-b6a7-6c5159c6c962",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "b3ae4f1e-5299-4056-8160-7e4c4f6b48c5",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "3fc4a4cc-aef2-411c-a49f-f3f93d3278fe",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "f73d4bf3-37be-4838-af34-00147cb6f878",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "0fce7ec0-582c-4ebc-b8a0-6e6ddedaae67",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "d5470638-9029-43dd-82cf-8b38c1f74e43",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "d9503465-8f40-4558-8468-27047e23722f",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "2670f3ee-7af4-46f1-b970-e6b82bcb55be",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "4f255725-3e9e-4b83-877e-d251859fa0dd",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "cb9c0a39-6062-4078-89c4-26c7c9f13ea4",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "a1a1610e-c3dc-4aa8-b91b-1b572cd5b323",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "2d1e505f-73ae-40d1-b0de-1cd037de2da9",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "5aec386e-f079-4654-8fc6-55e33a548d21",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ColumnID" : "e789ff4d-c523-464a-8866-f3ca7d0f63fd",
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "cc96eb0c-d75d-4245-96ae-793d3eed9a63",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "fa950536-33b5-456d-b3cf-1854bca8eb1b",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "d9d82ff3-c8d8-4937-b080-8e97a96349d9",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "109a57e2-19b3-4229-bd1b-3b4aec7285c0",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "String",
        "DefaultValue" : "0",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3cace5aa-a4ff-47e5-9c4c-ddd97adec310",
        "LabelID" : "MomWorkOrder",
        "ChildAssociations" : [ ],
        "ColumnID" : "ae4ceb14-1767-4f34-9f55-3288b3d83997",
        "Code" : "MomWorkOrder",
        "Name" : "工序",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "e68fc68d-656e-4c2d-bf16-bd5319d725f3",
        "LabelID" : "MomWalkThickness1UP",
        "ChildAssociations" : [ ],
        "ColumnID" : "3f149c41-f439-4c3c-994f-1b8449bfdd17",
        "Code" : "MomWalkThickness1UP",
        "Name" : "壁厚上限1",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "69908925-fdf3-47e6-9ab4-d4cbf1773c01",
        "LabelID" : "MomWalkThickness2UP",
        "ChildAssociations" : [ ],
        "ColumnID" : "1d4fbfae-9322-43bc-8943-bd5d59c464c6",
        "Code" : "MomWalkThickness2UP",
        "Name" : "壁厚上限2",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "4c7c2e8d-b370-401e-8b83-a5ac109bcdeb",
        "LabelID" : "MomDiameter1UP",
        "ChildAssociations" : [ ],
        "ColumnID" : "7cf2a986-b1c6-48fb-b6fd-c13bae7400d9",
        "Code" : "MomDiameter1UP",
        "Name" : "直径下限1",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "bce974ce-f7a9-4157-8849-1abda806d308",
        "LabelID" : "MomDiameter2UP",
        "ChildAssociations" : [ ],
        "ColumnID" : "5f131330-1e12-43dc-9e8d-417fa55b2308",
        "Code" : "MomDiameter2UP",
        "Name" : "直径下限2",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "a363121d-af9c-4e19-92ce-373f7f799b7d",
        "LabelID" : "MomTactTimeUP",
        "ChildAssociations" : [ ],
        "ColumnID" : "a11741d9-2d13-4052-987c-32cc6211a89b",
        "Code" : "MomTactTimeUP",
        "Name" : "节拍上下限上限",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "214beb59-96c4-4d43-837c-4fad022695aa",
        "LabelID" : "MomBYY11",
        "ChildAssociations" : [ ],
        "ColumnID" : "10f311d8-a431-4a74-879b-d6a6007596d1",
        "Code" : "MomBYY11",
        "Name" : "批量删除",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "5d038a62-91ce-406e-8e61-d6251d67ba8c",
        "LabelID" : "MomMaximumlen1",
        "ChildAssociations" : [ ],
        "ColumnID" : "7c8bfaa3-a267-4bdf-95f4-07e319679ce8",
        "Code" : "MomMaximumlen1",
        "Name" : "长度上限1",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "12e8474f-1c20-426c-9501-c33711995452",
        "LabelID" : "MomMaximumlen2",
        "ChildAssociations" : [ ],
        "ColumnID" : "1c1ac10d-8051-4b03-af24-aa5512194d1b",
        "Code" : "MomMaximumlen2",
        "Name" : "长度上限2",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "57e9f819-43df-4c89-9005-90efe147cc13",
        "LabelID" : "MomMinimumlen1",
        "ChildAssociations" : [ ],
        "ColumnID" : "4d9d69dd-57bf-4e2e-b0ff-184f831ef398",
        "Code" : "MomMinimumlen1",
        "Name" : "长度下限1",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "663f5aec-9d4d-4f5b-acd6-eaa27888813b",
        "LabelID" : "MomMinimumlen2",
        "ChildAssociations" : [ ],
        "ColumnID" : "4abd3ee2-2fac-4d6b-b4be-2f4c7f7e9c5b",
        "Code" : "MomMinimumlen2",
        "Name" : "长度下限2",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "90b7261d-d04b-45ab-a002-1403fec5675e",
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "d9e85b1f-74ac-498e-bc9b-7ae0ac94e2b4",
        "GenerateType" : ""
      },
      "BelongModelID" : "a16085a2-6927-4b66-97ab-ba9a8abbb3dc"
    },
    "Variables" : {
      "ID" : "c72f9713-7182-4659-8a4a-dd6c3217bfcf",
      "Code" : "DGMOMHQYCNXQBeVariable",
      "Name" : "设备产能详情变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLSYMXTSJSBGL/bo-dgmomglsymxtsjsbgl-back/metadata/be",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}