{
  "Header" : {
    "Code" : "DGMOMGLSYMZLBZS",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "质量保证书原始数据",
    "FileName" : "DGMOMGLSYMZLBZS.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "1f0e9caa-ce2b-4ec2-be67-6d61b3b85cbf",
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
      "ID" : "0a4e257a-4d7f-4e00-904a-d27d1c90dd02",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMZLBZS.be",
      "Name" : "DGMOMGLSYMZLBZS.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "1f0e9caa-ce2b-4ec2-be67-6d61b3b85cbf",
    "Code" : "DGMOMGLSYMZLBZS",
    "Name" : "质量保证书原始数据",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "1d7b8ff1-b554-4678-81f4-79189a28b34f"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "d5c19d0f-fb36-4ddc-bcee-aa8081446f5b",
      "Code" : "DGMOMGLSYMZLBZS",
      "Name" : "质量保证书原始数据",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLBZS.DGMOMGLSYMZLBZS",
      "ContainElements" : [ {
        "ID" : "f640fc44-634d-4be9-bb0b-113614d72cad",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "a7c6ff60-639e-4740-924e-2e2556f28959",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "1d7b8ff1-b554-4678-81f4-79189a28b34f",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "93fcbf35-984a-4668-8a1f-35bf14f5ac3c",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "7bfefe3f-fff3-42b9-9081-0a6449ca73e4",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "b15c9375-4844-4615-ad29-3f10365fe5b1",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "7a4aff55-e876-4b6b-a54f-92312db23214",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "28f0c04b-e42d-476c-a852-40122fb8bc7b",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4a44d075-0f02-455e-9a4e-4ab050afd877",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "14315a02-6382-48f8-9e4b-124afe72ceb0",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "5f83bbc9-1914-4726-a86a-4f99dd75dff3",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "2cce8b9c-c089-486a-9817-3de162e7a970",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1706876c-89b3-4dd3-a8f3-5de2dea7d6cb",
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
          "2cce8b9c-c089-486a-9817-3de162e7a970" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "28f0c04b-e42d-476c-a852-40122fb8bc7b" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "b15c9375-4844-4615-ad29-3f10365fe5b1" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "14315a02-6382-48f8-9e4b-124afe72ceb0" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "7484f77f-1365-4580-8b94-f64d8d907d83",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "2e9923d5-d2af-46a6-8f30-291a6d7eb43b",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "54e42743-71c9-4ff2-9831-0848e68d4729",
        "LabelID" : "MomJobNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "92b6d50f-0efe-49fd-97c7-00f2a13b9131",
        "Code" : "MomJobNumber",
        "Name" : "工号",
        "MDataType" : "String",
        "Length" : 50,
        "EnableRtrim" : true
      }, {
        "ID" : "b6d99f32-475c-429b-be6b-7aa64b0801ec",
        "LabelID" : "MomPartDrawingNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "fd260466-76a5-4810-bb2c-7276d943744e",
        "Code" : "MomPartDrawingNumber",
        "Name" : "部件图号",
        "MDataType" : "String",
        "Length" : 50,
        "EnableRtrim" : true
      }, {
        "ID" : "b82baece-a302-43b7-b335-e0ed84698380",
        "LabelID" : "MomPartName",
        "ChildAssociations" : [ ],
        "ColumnID" : "2709ebb0-3136-4db3-b423-bdcb92b48640",
        "Code" : "MomPartName",
        "Name" : "部件名称",
        "MDataType" : "String",
        "Length" : 100,
        "EnableRtrim" : true
      }, {
        "ID" : "0ab8c08f-6761-4f9d-a439-b0789a76b4d4",
        "LabelID" : "MomJSConditions",
        "ChildAssociations" : [ ],
        "ColumnID" : "2f46ba30-e306-4fe6-ae2c-96028586ad52",
        "Code" : "MomJSConditions",
        "Name" : "技术条件",
        "MDataType" : "String",
        "Length" : 200,
        "EnableRtrim" : true
      }, {
        "ID" : "b1cb23df-d9d6-446b-a3df-6e1296d13abf",
        "LabelID" : "MomType",
        "ChildAssociations" : [ ],
        "ColumnID" : "2012fb5e-8e50-4de8-8d9a-0d91d6a7bded",
        "Code" : "MomType",
        "Name" : "类型",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLBZS.DGMOMGLSYMZLBZS.MomType.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "质量证明书材料"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLBZS.DGMOMGLSYMZLBZS.MomType.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "光谱分析报告"
        } ]
      } ],
      "ContainChildObjects" : [ {
        "ID" : "49b61f86-2afc-49c9-bfc4-a74f8aa91bce",
        "Code" : "DGMOMGLSYMZLBZSMX",
        "Name" : "质量保证书原始数据明细",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLBZS.DGMOMGLSYMZLBZSMX",
        "ContainElements" : [ {
          "ID" : "45633bcc-730b-4a71-bf6b-d19fbf314274",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "9bd73657-c9bf-40ff-8146-fa946957e735",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "e8ad45a2-f2b8-4ee8-8abc-0b6845834897",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "e795e1f5-ba23-49d1-9432-3d5e2471c635",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "1d7e34ed-58ff-42c1-8213-c7c0a8ccc151",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "87af359d-69f4-457d-94a0-e9a920420e84",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "9ed2d635-f27d-41f4-8e68-3af39c9b6de6",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "d8df025d-0c1d-49c0-bb2a-c7640831953b",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "2de6b74b-0507-4469-a54a-4f725a6dc295",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "a7606129-9fdb-46be-8723-e483bae09708",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "9051bc5d-a9d0-456b-868f-6f6cea2c80a9",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "d869a721-e165-4cb4-81fe-40969941f8ce",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "a218f3b4-685a-4d2b-a30c-69ddfe003f32",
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
            "d8df025d-0c1d-49c0-bb2a-c7640831953b" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "a7606129-9fdb-46be-8723-e483bae09708" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "87af359d-69f4-457d-94a0-e9a920420e84" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "d869a721-e165-4cb4-81fe-40969941f8ce" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          } ]
        }, {
          "ID" : "f2938c67-ad6e-4c69-b9fd-3a9d041473a9",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "8b523f33-58b9-474f-9b00-0f030d63cf54",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "5c76016c-7c6f-45e7-8624-a6c1cf93f074",
          "LabelID" : "MomType",
          "ChildAssociations" : [ ],
          "ColumnID" : "7aee1f95-8375-471a-ad7a-e4767b624497",
          "Code" : "MomType",
          "Name" : "类型",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLBZS.DGMOMGLSYMZLBZSMX.MomType.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "母材"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLBZS.DGMOMGLSYMZLBZSMX.MomType.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "检验编号"
          } ]
        }, {
          "ID" : "72aa6a93-a208-4103-bf67-269cddee0dbf",
          "LabelID" : "MomMaterial",
          "ChildAssociations" : [ ],
          "ColumnID" : "a71d67ba-3c71-460a-a2b5-f3e85c3ae42e",
          "Code" : "MomMaterial",
          "Name" : "材质",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "ee3ef84b-d0ea-4c45-b715-ef0d98bb736e",
          "LabelID" : "MomSpecifications",
          "ChildAssociations" : [ ],
          "ColumnID" : "5e338504-8a4d-4655-a9c1-78a1d749ac6f",
          "Code" : "MomSpecifications",
          "Name" : "规格",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "416f3020-7a7a-46e0-a243-96581262d47c",
          "LabelID" : "MomDyDh",
          "ChildAssociations" : [ ],
          "ColumnID" : "52c32e3f-fdce-4aa0-b5b2-f7b70aab2e47",
          "Code" : "MomDyDh",
          "Name" : "代用单号",
          "MDataType" : "String",
          "Length" : 100,
          "EnableRtrim" : true
        }, {
          "ID" : "43394e87-759a-4b03-8aaf-66823daf06f7",
          "LabelID" : "MomInspectionCode",
          "ChildAssociations" : [ ],
          "ColumnID" : "7258bacd-5e55-4946-b863-46a32975c407",
          "Code" : "MomInspectionCode",
          "Name" : "检验编号",
          "MDataType" : "String",
          "Length" : 1000,
          "EnableRtrim" : true
        }, {
          "ID" : "d17088c9-2e00-49cc-b4c4-6da169d0e0dd",
          "LabelID" : "MomComponentName",
          "ChildAssociations" : [ ],
          "ColumnID" : "82846f2b-b44b-49b4-b0ff-510e19eb8c1d",
          "Code" : "MomComponentName",
          "Name" : "零件名称",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "b298fcd5-eb8b-48d6-afce-fc5ba5757086",
          "LabelID" : "MomMaterialType",
          "ChildAssociations" : [ ],
          "ColumnID" : "7ebb8478-e18e-4443-abb4-3ab207798cee",
          "Code" : "MomMaterialType",
          "Name" : "材质类型",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLBZS.DGMOMGLSYMZLBZSMX.MomMaterialType.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "合金钢"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMZLBZS.DGMOMGLSYMZLBZSMX.MomMaterialType.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "非合金钢"
          } ]
        } ],
        "RefObjectName" : "f8b9fcc7-d8c4-4835-b86d-c3daebac84d4",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "f2938c67-ad6e-4c69-b9fd-3a9d041473a9"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "45633bcc-730b-4a71-bf6b-d19fbf314274",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "1f0e9caa-ce2b-4ec2-be67-6d61b3b85cbf",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "e8ad45a2-f2b8-4ee8-8abc-0b6845834897",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "f640fc44-634d-4be9-bb0b-113614d72cad",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "d5c19d0f-fb36-4ddc-bcee-aa8081446f5b"
      } ],
      "RefObjectName" : "ee6c857c-faa8-40d4-bed3-7d4b0057b50f",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "7484f77f-1365-4580-8b94-f64d8d907d83"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "f640fc44-634d-4be9-bb0b-113614d72cad",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "1f0e9caa-ce2b-4ec2-be67-6d61b3b85cbf"
    },
    "Variables" : {
      "ID" : "a8302b69-8071-48bf-a6be-60509d68960e",
      "Code" : "DGMOMGLSYMZLBZSVariable",
      "Name" : "质量保证书原始数据变量",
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