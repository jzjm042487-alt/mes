{
  "Header" : {
    "Code" : "DGMOMGLHQYJXPZ",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back",
    "CertId" : null,
    "Name" : "绩效配置",
    "FileName" : "DGMOMGLHQYJXPZ.be",
    "BizobjectID" : "b5d61e11-9fd5-6b5b-8b99-294cdd84d856",
    "Language" : null,
    "Extendable" : false,
    "ID" : "7cea28b0-5fac-42be-8568-4cdc915ac902",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "49aff597-02f6-42ea-9a3e-018c7146443e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXGL.Back",
      "Code" : "DGMOMGLLJJCSJGXGL",
      "Name" : "工序关联",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "528caa83-4438-2f4c-943a-961d39bd0f68"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "c2744734-4955-46ce-b6fe-f3906d72bbb5",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJBZGX.DGMOMGLYJYJCSJBZGX.Back",
      "Code" : "DgYjyStandardProcess",
      "Name" : "标准工序维护",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "c45d050c-1a44-f599-b3bf-944d9849b734"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "d9c3ba19-21f4-4e3b-8a1d-0ce3a7b9e080",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back",
      "Code" : "DGMOMGLHQYJXPZ.be",
      "Name" : "DGMOMGLHQYJXPZ.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b5d61e11-9fd5-6b5b-8b99-294cdd84d856"
    }
  } ],
  "Content" : {
    "ID" : "7cea28b0-5fac-42be-8568-4cdc915ac902",
    "Code" : "DGMOMGLHQYJXPZ",
    "Name" : "绩效配置",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "f4be259c-3b4d-41d1-9b4a-44ba19af75bc"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "481cd933-e8eb-4597-9c40-8b1eb0a1d183",
      "Code" : "DGMOMGLHQYJXPZ",
      "Name" : "绩效配置",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back.DGMOMGLHQYJXPZ.DGMOMGLHQYJXPZ",
      "ContainElements" : [ {
        "ID" : "944bec17-e934-42e4-b213-297af8e87a73",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "b95a85d4-740c-4fd8-bcb8-0cf033f6df72",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "f4be259c-3b4d-41d1-9b4a-44ba19af75bc",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "b4bb25f9-b430-4b7b-899c-25d213862f16",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "96c50222-b3a6-418c-a0f1-c9e32433ad03",
        "LabelID" : "ExternalDiameter",
        "ChildAssociations" : [ ],
        "ColumnID" : "1729a6f9-b6d2-449c-8ab9-d9bddce468bf",
        "Code" : "ExternalDiameter",
        "Name" : "外径",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "7b51665f-c63b-40a0-92ea-70e79444979c",
        "LabelID" : "WallThickness",
        "ChildAssociations" : [ ],
        "ColumnID" : "b532d3dd-252a-44ca-b519-b03f92406288",
        "Code" : "WallThickness",
        "Name" : "壁厚",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "2243c6d7-d3ab-4ce2-85cc-1e5de1a5c6e2",
        "LabelID" : "Specifications",
        "ChildAssociations" : [ ],
        "ColumnID" : "2823c89a-73dd-42da-b71f-9933fbd7a1eb",
        "Code" : "Specifications",
        "Name" : "规格",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "2dc855f0-782e-4d7a-9fcf-207e253775fb",
        "LabelID" : "ProcessCorrelation",
        "ChildAssociations" : [ {
          "ID" : "a7b38d6c-3919-48fc-ad7d-5327943f1b10",
          "RefElementCollection" : [ {
            "ID" : "76ddb62f-a1c8-4d03-a589-89dee5ae765c",
            "LabelID" : "ProcessCorrelation_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "eea739ef-19f1-4e11-9876-a00fdf072acd",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "b7c268d6-320f-459a-9e72-db2c692bc6fb",
            "EnableRtrim" : true
          }, {
            "ID" : "dcc9f6b6-1237-4293-afb8-3f458289805d",
            "LabelID" : "ProcessCorrelation_MomProcessName",
            "ChildAssociations" : [ ],
            "ColumnID" : "c6bf452d-c349-4bdb-b530-4cc04f85bead",
            "Code" : "MomProcessName",
            "Name" : "工序名称",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "6e4d6dd4-4d49-48bf-b59f-cd5e7f65414f",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "49aff597-02f6-42ea-9a3e-018c7146443e",
          "RefModelName" : "工序关联",
          "RefModelCode" : "DGMOMGLLJJCSJGXGL",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXGL.Back",
          "RefObjectID" : "2a659b1e-eca8-4dde-b43d-19f72ceb6879",
          "RefObjectCode" : "DGMOMGLLJJCSJGXGL",
          "RefObjectName" : "工序关联",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "b7c268d6-320f-459a-9e72-db2c692bc6fb",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "2dc855f0-782e-4d7a-9fcf-207e253775fb",
            "TargetElementDisplay" : ""
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLLJJCSJGXGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLLJJCSJGXGL.DGMOMGLLJJCSJGXGL.Back.DGMOMGLLJJCSJGXGL"
          }
        } ],
        "ColumnID" : "be6b5687-a6ad-4d3b-86ec-99b57bdf55d1",
        "Code" : "ProcessCorrelation",
        "Name" : "工序关联",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "af3d55cb-12f0-4841-ae79-414e25e94675",
        "LabelID" : "StandardProcess",
        "ChildAssociations" : [ {
          "ID" : "b4d4ed0b-94b6-403a-807d-0f85e627a336",
          "RefElementCollection" : [ {
            "ID" : "3321271c-1761-4f87-8514-cf0cf105b5b4",
            "LabelID" : "StandardProcess_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "7f95672b-edec-46ce-9ff3-0cec16b253a7",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "5b693ab4-01ed-42d7-8207-3ab6640f4c1a",
            "EnableRtrim" : true
          }, {
            "ID" : "f2458096-fe88-4839-8741-cb56a0b1c6bf",
            "LabelID" : "StandardProcess_MomProcessName",
            "ChildAssociations" : [ ],
            "ColumnID" : "29e33b20-89dd-454c-83a4-74235a963d12",
            "Code" : "MomProcessName",
            "Name" : "工序名称",
            "MDataType" : "String",
            "Length" : 255,
            "IsRefElement" : true,
            "RefElementID" : "f46f1c75-3504-4c61-95a8-8fe27d401566",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "c2744734-4955-46ce-b6fe-f3906d72bbb5",
          "RefModelName" : "标准工序维护",
          "RefModelCode" : "DgYjyStandardProcess",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJBZGX.DGMOMGLYJYJCSJBZGX.Back",
          "RefObjectID" : "bdb730e5-dbc3-41a8-8e39-0f4f5e421c1a",
          "RefObjectCode" : "DgYjyStandardProcess",
          "RefObjectName" : "标准工序维护",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "5b693ab4-01ed-42d7-8207-3ab6640f4c1a",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "af3d55cb-12f0-4841-ae79-414e25e94675",
            "TargetElementDisplay" : ""
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DgYjyStandardProcess",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJBZGX.DGMOMGLYJYJCSJBZGX.Back.DgYjyStandardProcess"
          }
        } ],
        "ColumnID" : "c57fff7a-6884-479d-9251-7cf108e696f6",
        "Code" : "StandardProcess",
        "Name" : "标准工序",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 3600,
        "EnableRtrim" : true
      }, {
        "ID" : "98bc9182-199c-4124-b8df-e92b642c2cc4",
        "LabelID" : "Coefficient1",
        "ChildAssociations" : [ ],
        "ColumnID" : "f14458b3-eab8-4441-8f94-9fa139dcd970",
        "Code" : "Coefficient1",
        "Name" : "系数1",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "4cea7a0e-4932-4d66-92d1-f69fb6e9eae9",
        "LabelID" : "Coefficient2",
        "ChildAssociations" : [ ],
        "ColumnID" : "6c907059-8515-44dd-a3d7-754d91843929",
        "Code" : "Coefficient2",
        "Name" : "系数2",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "457cc1f7-6871-4f07-83a6-97b9da978678",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "6b2ddfbb-9a25-4893-96c4-1fe8a9fc9db4",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "4a7bee1d-a58c-48cd-9285-5262b03dd984",
        "LabelID" : "MomLength",
        "ChildAssociations" : [ ],
        "ColumnID" : "228abf0b-a90d-4315-8c00-acb03ece3a82",
        "Code" : "MomLength",
        "Name" : "长度",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "a5559984-1128-473a-bff3-9456d831b909",
        "LabelID" : "MomWidth",
        "ChildAssociations" : [ ],
        "ColumnID" : "cd06d869-af8a-4435-9343-0cbc55c75f99",
        "Code" : "MomWidth",
        "Name" : "宽度",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "2d0c8689-353f-4fc7-a5f0-c4ca9afa4fb7",
        "LabelID" : "MomHeight",
        "ChildAssociations" : [ ],
        "ColumnID" : "3d9893ca-4e37-443e-8444-be8149ea866f",
        "Code" : "MomHeight",
        "Name" : "高度",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "c26c8417-cfa0-4c20-a1f9-94fbb5465855",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "457cc1f7-6871-4f07-83a6-97b9da978678"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "944bec17-e934-42e4-b213-297af8e87a73",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "7cea28b0-5fac-42be-8568-4cdc915ac902"
    },
    "Variables" : {
      "ID" : "56ad2c82-efcf-4500-a265-26c3d1295af1",
      "Code" : "DGMOMGLHQYJXPZVariable",
      "Name" : "绩效配置变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGJTWH.DGMOMGLHQYWGJTWH.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGJTWH/bo-dgmomglhqywgjtwh-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}