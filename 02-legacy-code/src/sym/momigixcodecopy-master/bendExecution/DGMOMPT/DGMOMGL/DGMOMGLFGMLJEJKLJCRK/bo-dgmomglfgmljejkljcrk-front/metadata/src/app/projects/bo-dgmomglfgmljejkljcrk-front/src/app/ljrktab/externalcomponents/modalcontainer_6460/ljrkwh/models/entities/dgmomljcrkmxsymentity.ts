
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer6460ljrkwhDgFgmComponent6bc3Entity } from './dgfgmcomponent6bc3entity';
import { Modalcontainer6460ljrkwhDGMOMGLLJJCKGLHWXX9de4Entity } from './dgmomglljjckglhwxx9de4entity';
import { Modalcontainer6460ljrkwhDGMOMGLLJJCKGLKQXX4333Entity } from './dgmomglljjckglkqxx4333entity';
import { Modalcontainer6460ljrkwhAdministrativeInfoA309Entity } from './administrativeinfoa309entity';

@NgEntity({
    originalCode: "DGMOMLJCRKMXSYM",
    nodeCode: "dgmomljcrkmxsyms",
    allowEmpty: true
})
export class Modalcontainer6460ljrkwhDGMOMLJCRKMXSYMEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    parentID: string;

    @NgField({
        originalDataField: 'MomCurrentInventory',
        dataField: 'momCurrentInventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomCurrentInventory',
    })
    momCurrentInventory: any;

    @NgField({
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNumber',
    })
    momNumber: any;

    @NgField({
        originalDataField: 'MomBoxNo',
        dataField: 'momBoxNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBoxNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBoxNo: string;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomNotes',
    })
    momNotes: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomRedRush',
        dataField: 'momRedRush',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomRedRush',
    })
    momRedRush: any;

    @NgField({
        originalDataField: 'MomlnOrOutBoundTime',
        dataField: 'momlnOrOutBoundTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomlnOrOutBoundTime',
        enableTimeZone: true,
    })
    momlnOrOutBoundTime: string;

    @NgField({
        originalDataField: 'MomFlag',
        dataField: 'momFlag',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFlag',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFlag: string;

    @NgField({
        originalDataField: 'MomCopyId',
        dataField: 'momCopyId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCopyId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCopyId: string;

    @NgField({
        originalDataField: 'ReturnableInventoryQuantity',
        dataField: 'returnableInventoryQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'ReturnableInventoryQuantity',
    })
    returnableInventoryQuantity: any;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialId',
        dataField: 'momMaterialId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momMaterialId: string;

    @NgField({
        originalDataField: 'MomBJGUID',
        dataField: 'momBJGUID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBJGUID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momBJGUID: string;

    @NgField({
        originalDataField: 'MomDistributionStatus',
        dataField: 'momDistributionStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomDistributionStatus',
    })
    momDistributionStatus: any;

    @NgField({
        originalDataField: 'MomApplyNumber',
        dataField: 'momApplyNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomApplyNumber',
    })
    momApplyNumber: any;

    @NgField({
        originalDataField: 'MomBBID',
        dataField: 'momBBID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBBID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBBID: string;

    @NgObject({
        dataField: 'momPartList',
        originalDataField: 'MomPartList',
        type: Modalcontainer6460ljrkwhDgFgmComponent6bc3Entity
    })
    momPartList: Modalcontainer6460ljrkwhDgFgmComponent6bc3Entity;
    @NgObject({
        dataField: 'momGoodsAllocation',
        originalDataField: 'MomGoodsAllocation',
        type: Modalcontainer6460ljrkwhDGMOMGLLJJCKGLHWXX9de4Entity
    })
    momGoodsAllocation: Modalcontainer6460ljrkwhDGMOMGLLJJCKGLHWXX9de4Entity;
    @NgObject({
        dataField: 'momReservoirArea',
        originalDataField: 'MomReservoirArea',
        type: Modalcontainer6460ljrkwhDGMOMGLLJJCKGLKQXX4333Entity
    })
    momReservoirArea: Modalcontainer6460ljrkwhDGMOMGLLJJCKGLKQXX4333Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer6460ljrkwhAdministrativeInfoA309Entity
    })
    momCreateEdit: Modalcontainer6460ljrkwhAdministrativeInfoA309Entity;
}