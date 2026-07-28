{
  "Header" : {
    "Code" : "DGMOMGLSYMRCL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "热处理计划表",
    "FileName" : "DGMOMGLSYMRCL.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "ID" : "18134ac8-f95e-4404-a688-14a028151e84",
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
      "ID" : "6d0e94f5-90c1-4c5c-baba-11f021096413",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMRCL.be",
      "Name" : "DGMOMGLSYMRCL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "18134ac8-f95e-4404-a688-14a028151e84",
    "Code" : "DGMOMGLSYMRCL",
    "Name" : "热处理计划表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "ae7d7977-ed10-4811-b732-41e87a44843a"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "a4e9d285-3089-496a-b7da-5d4d6ba3b7f2",
      "Code" : "DGMOMGLSYMRCL",
      "Name" : "热处理计划表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCL.DGMOMGLSYMRCL",
      "ContainElements" : [ {
        "ID" : "ce67ed7b-5104-4e52-ac45-1ec4701f2c0c",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "7e871536-78a9-4e08-af77-b1256a6d04cf",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "ae7d7977-ed10-4811-b732-41e87a44843a",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "7970c641-dcde-44bc-b2d1-93407d65d4db",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "c05c0fe2-530d-427a-b4e1-756c642a2c38",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "8da0059c-f625-440e-a7dc-1cf3feff80d5",
        "Code" : "MomDataState",
        "Name" : "数据状态（0：未删除 1：已删除）",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "fc6b9a2d-f131-4bc5-b8d1-2af06d4ae44e",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "22456b4a-80a9-4434-9fc8-fd850216536a",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "ea0e81b8-6238-4a10-9761-63620dcb299e",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "e59dfb3c-de51-48ef-80c4-d836604ba84d",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "797be1d2-ec13-40bf-86f6-3ec6415cd255",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "91f7245f-d3ce-4a2f-8407-7cbf5b06b94b",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "be1a3964-a1f4-48c3-91c6-6dc13a6f9a33",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "502c9950-0adb-4b6e-880e-8151c77c483d",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "eca505c2-6354-455b-ad33-d341e8791059",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "Code" : "MomCreateEdit",
        "Name" : "创建人创建时间",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "e59dfb3c-de51-48ef-80c4-d836604ba84d" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "502c9950-0adb-4b6e-880e-8151c77c483d" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "22456b4a-80a9-4434-9fc8-fd850216536a" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "91f7245f-d3ce-4a2f-8407-7cbf5b06b94b" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        } ]
      }, {
        "ID" : "ebdb5909-9393-49b1-b7d0-55e7c9e662fb",
        "LabelID" : "MomComponentOrderId",
        "ChildAssociations" : [ ],
        "ColumnID" : "978c4331-106a-42bd-a9f5-aa620d1b93af",
        "Code" : "MomComponentOrderId",
        "Name" : "零件订单Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "0a8dae70-a949-4ffd-954e-ca2601953816",
        "LabelID" : "MomPlanStartTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "081092fe-751b-4519-a2f9-64b50b629454",
        "Code" : "MomPlanStartTime",
        "Name" : "计划开始时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "cac2bcd0-eb50-459a-88c0-eac79c2a31ed",
        "LabelID" : "MomPlanEndTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "96966d24-70ba-4e51-ab9d-9c8d9080fedc",
        "Code" : "MomPlanEndTime",
        "Name" : "计划结束时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "c5a9a0fe-2db4-4009-b6e1-8abf795bea35",
        "LabelID" : "MomPlanNumber",
        "ChildAssociations" : [ ],
        "ColumnID" : "aeb960ac-c7f6-4a33-8a01-302c62e3cb1c",
        "Code" : "MomPlanNumber",
        "Name" : "计划数量",
        "MDataType" : "String",
        "DefaultValue" : "1",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1b5ba5b3-602a-4a1a-843b-2ef53281e4f6",
        "LabelID" : "MomPlanCompleteNo",
        "ChildAssociations" : [ ],
        "ColumnID" : "475e5047-ff98-474a-bd27-bb4defa3ca25",
        "Code" : "MomPlanCompleteNo",
        "Name" : "计划完成数量",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "3e19ed7e-fb2a-474b-83af-ebaf712e1d42",
        "LabelID" : "MomDispatcherOrderId",
        "ChildAssociations" : [ ],
        "ColumnID" : "5fde3599-dc3b-4098-b01c-38b3de663c40",
        "Code" : "MomDispatcherOrderId",
        "Name" : "派工单Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "f7b08d1b-ed4b-437a-a660-4385b55e52f8",
        "LabelID" : "MomDistributionStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "922d0df7-bb11-4d65-9c88-5418e6073473",
        "Code" : "MomDistributionStatus",
        "Name" : "下发状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCL.DGMOMGLSYMRCL.MomDistributionStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "未下发"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCL.DGMOMGLSYMRCL.MomDistributionStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "部分下发"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCL.DGMOMGLSYMRCL.MomDistributionStatus.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "已下发"
        } ]
      }, {
        "ID" : "53541d9a-64c9-4656-aba1-1fc58cf51f50",
        "LabelID" : "MomPartOrderId",
        "ChildAssociations" : [ ],
        "ColumnID" : "ed3ddbb5-52e3-4363-a8e8-23ba85f4eae4",
        "Code" : "MomPartOrderId",
        "Name" : "部件订单Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "bb2a6a48-3e7c-4884-b216-963845b97b6f",
        "LabelID" : "MomComponentBatchId",
        "ChildAssociations" : [ ],
        "ColumnID" : "a1736cec-336a-4dcb-83ad-c24f4e056e9e",
        "Code" : "MomComponentBatchId",
        "Name" : "零件分批Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "cc1e37cc-40d6-4e11-b512-c2047c3a8162",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "c05c0fe2-530d-427a-b4e1-756c642a2c38"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "ce67ed7b-5104-4e52-ac45-1ec4701f2c0c",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "18134ac8-f95e-4404-a688-14a028151e84"
    },
    "Variables" : {
      "ID" : "84a5e0bd-7037-4b8f-bdf4-343e36519a95",
      "Code" : "DGMOMGLSYMRCLVariable",
      "Name" : "热处理计划表变量",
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