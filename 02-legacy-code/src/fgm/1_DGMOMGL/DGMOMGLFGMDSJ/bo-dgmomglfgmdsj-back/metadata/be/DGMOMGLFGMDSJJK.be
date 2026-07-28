{
  "Header" : {
    "Code" : "DGMOMGLFGMDSJJK",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMDSJ.DGMOMGLFGMDSJ.Back",
    "CertId" : null,
    "Name" : "大数据接口",
    "FileName" : "DGMOMGLFGMDSJJK.be",
    "BizobjectID" : "0a47a645-52f3-9f9e-97ee-a9aff63a9c85",
    "Language" : null,
    "Extendable" : false,
    "ID" : "c6a37b5d-a0d0-44b6-9d99-e9dee8626777",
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
      "ID" : "98370225-5af6-4d24-9929-ab4fab62cb5e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMDSJ.DGMOMGLFGMDSJ.Back",
      "Code" : "DGMOMGLFGMDSJJKmethod1ActionController",
      "Name" : "DGMOMGLFGMDSJJKmethod1ActionController",
      "Type" : "BEComponent",
      "BizobjectID" : "0a47a645-52f3-9f9e-97ee-a9aff63a9c85"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "47ea931c-1aef-4296-8e35-53e77428acff",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMDSJ.DGMOMGLFGMDSJ.Back",
      "Code" : "DGMOMGLFGMDSJJK.be",
      "Name" : "DGMOMGLFGMDSJJK.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "0a47a645-52f3-9f9e-97ee-a9aff63a9c85"
    }
  } ],
  "Content" : {
    "ID" : "c6a37b5d-a0d0-44b6-9d99-e9dee8626777",
    "Code" : "DGMOMGLFGMDSJJK",
    "Name" : "大数据接口",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMDSJ.DGMOMGLFGMDSJ.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "fcf4d141-1dfa-49e5-b77c-d8f344937ba5"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "c2820ed3-c938-423f-9421-328298c7f813",
      "Code" : "DGMOMGLFGMDSJJK",
      "Name" : "大数据接口",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMDSJ.DGMOMGLFGMDSJ.Back.DGMOMGLFGMDSJJK.DGMOMGLFGMDSJJK",
      "ContainElements" : [ {
        "ID" : "98fc0d6c-eeb4-4081-ab60-e536d7841d06",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "4b139127-2e40-41a9-908d-e2e408909bb9",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "fcf4d141-1dfa-49e5-b77c-d8f344937ba5",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "cfb2311e-8c0a-40cc-afa6-7f94696818be",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "f6de6ecc-94f6-4c5b-bb26-d4c2b88b581a",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "00cf6be3-cacc-43b2-8efd-8722b7a391c0",
        "Code" : "MomBy1",
        "Name" : "备用字段1",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "03164b56-fec9-484f-9f42-d89ce84f464d",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "41cfc080-1bc6-4290-ab6d-a708975edeb0",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "87cc01c3-a372-4ecc-9e10-329f506f89a1",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "66a4d1ca-ac30-4bed-bb8f-d31158c74d77",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "6486682e-a194-43cd-8fde-165c86ba8796",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "51b4cf98-2b83-4e02-ba44-714c562f4df4",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "8f48c33a-0d57-4413-9841-e735b19a7bd5",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "9aa532ea-2bb6-4867-be48-75f27f69ebbc",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "89ec66d3-5001-4245-ab02-402926cce4f5",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "0d44556e-9eef-4056-b7c3-35486d4e5620",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "7ffd2679-904f-476a-a098-475596d975f2",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "3480192a-8474-4ec2-a4cd-95bacc7f2c5b",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "c3484d72-7612-4be4-9768-b1a3fa2e4ac6",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "18ddbb4c-e763-4663-b855-4fedbb8214ef",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "93be3c22-231b-48c5-a72a-ea1db0a5b8f6",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "a76db678-e23c-4228-a54e-781cc6a8af8e",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "f8dd468f-a4db-4f22-9068-2812949bc408",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "0f102c8c-a580-4ada-a2ff-8ac827b94b20",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "e33a7a65-e8fb-45e6-b941-a1788cad37fd",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "3ac0704b-d935-4933-9de5-20c3e02a4474",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "a6c62afd-8f5a-44a8-b1f5-e5f197396d6b",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "5b924de4-053b-4b5f-9798-09e1b6aff02c",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "33437aa0-f485-47a8-b2e9-9465bd771465",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "2926dbbc-5450-4d42-9121-c37644a77f5f",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "3c5bc117-7d86-4f98-961e-211d09953610",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "adf3cb4c-a34f-476c-98af-9f5f98ff2225",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "33c913a2-6750-475d-b1a8-5b2462a14ab6",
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
          "adf3cb4c-a34f-476c-98af-9f5f98ff2225" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "5b924de4-053b-4b5f-9798-09e1b6aff02c" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "2926dbbc-5450-4d42-9121-c37644a77f5f" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "3ac0704b-d935-4933-9de5-20c3e02a4474" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        } ]
      }, {
        "ID" : "4322d82b-5340-4088-9cbd-61303ab73128",
        "LabelID" : "MomlsAbandon",
        "ChildAssociations" : [ ],
        "ColumnID" : "00d9d291-5090-4f94-ac47-4c7d56de74f9",
        "Code" : "MomlsAbandon",
        "Name" : "是否弃用(0:否，1: 是)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "08096277-6a87-4753-8565-757dacb08861",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "d583ee78-4f55-4ebf-bfd8-ac1dc31bf340",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c19589a2-521c-4c86-9455-906cc616014d",
        "LabelID" : "Workshopld",
        "ChildAssociations" : [ ],
        "ColumnID" : "a49165f4-cdc7-46b5-a840-b8576df2848c",
        "Code" : "Workshopld",
        "Name" : "数据所属车间",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "0f69a2c4-ab9d-4ab6-a64e-13b417700803",
      "BizActions" : [ {
        "ID" : "ec9fefae-82b0-4900-8632-8c22c71dad01",
        "Code" : "method1",
        "Name" : "方法1",
        "ComponentId" : "98370225-5af6-4d24-9929-ab4fab62cb5e",
        "ComponentName" : "DGMOMGLFGMDSJJKmethod1ActionController",
        "ReturnValue" : {
          "ID" : "e0825523-ec9c-443d-ba26-faf5fa6acfb9",
          "ParameterType" : 7,
          "Assembly" : "mscorlib.dll",
          "ClassName" : "Void",
          "JavaClassName" : "void",
          "Mode" : 1,
          "IsVoidReturnType" : true
        }
      } ],
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "98fc0d6c-eeb4-4081-ab60-e536d7841d06",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "c6a37b5d-a0d0-44b6-9d99-e9dee8626777"
    },
    "Variables" : {
      "ID" : "1d52b1ba-21cc-4168-bbd3-0dd57dd88b0c",
      "Code" : "DGMOMGLFGMDSJJKVariable",
      "Name" : "大数据接口变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMDSJ.DGMOMGLFGMDSJ.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMDSJ/bo-dgmomglfgmdsj-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}