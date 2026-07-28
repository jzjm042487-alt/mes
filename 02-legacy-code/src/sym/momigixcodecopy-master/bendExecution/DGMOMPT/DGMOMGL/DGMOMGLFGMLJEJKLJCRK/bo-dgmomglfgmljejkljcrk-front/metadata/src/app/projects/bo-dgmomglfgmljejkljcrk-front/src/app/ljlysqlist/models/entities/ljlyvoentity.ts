
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "LJLYVO",
    nodeCode: "ljlyvos",
    allowEmpty: true
})
export class LJLYVOEntity extends Entity {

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
        originalDataField: 'MomCode',
        dataField: 'momCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momCode: string;

    @NgField({
        originalDataField: 'MomDistributionStatus',
        dataField: 'momDistributionStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'wff',
        path: 'MomDistributionStatus',
    })
    momDistributionStatus: any;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momJobNumber: string;

    @NgField({
        originalDataField: 'MomPartDrawingNumber',
        dataField: 'momPartDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momPartDrawingNumber: string;

    @NgField({
        originalDataField: 'MomSeqNo',
        dataField: 'momSeqNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSeqNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSeqNo: string;

    @NgField({
        originalDataField: 'MomComponentDrawingNo',
        dataField: 'momComponentDrawingNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomComponentDrawingNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momComponentDrawingNo: string;

    @NgField({
        originalDataField: 'MomComponentName',
        dataField: 'momComponentName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomComponentName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momComponentName: string;

    @NgField({
        originalDataField: 'MomMrl',
        dataField: 'momMrl',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMrl',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momMrl: string;

    @NgField({
        originalDataField: 'MomSpecifications',
        dataField: 'momSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momSpecifications: string;

    @NgField({
        originalDataField: 'MomApplyer',
        dataField: 'momApplyer',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomApplyer',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momApplyer: string;

    @NgField({
        originalDataField: 'MomApplyTime',
        dataField: 'momApplyTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomApplyTime',
        enableTimeZone: true,
    })
    momApplyTime: string;

    @NgField({
        originalDataField: 'MomApplyNumber',
        dataField: 'momApplyNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomApplyNumber',
    })
    momApplyNumber: any;

    @NgField({
        originalDataField: 'MomReservoirArea',
        dataField: 'momReservoirArea',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momReservoirArea: string;

    @NgField({
        originalDataField: 'MomInventory',
        dataField: 'momInventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory',
    })
    momInventory: any;

    @NgField({
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    parentID: string;

    @NgField({
        originalDataField: 'MomWarehouse',
        dataField: 'momWarehouse',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouse',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWarehouse: string;

    @NgField({
        originalDataField: 'MomGrantNumber',
        dataField: 'momGrantNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomGrantNumber',
    })
    momGrantNumber: any;

    @NgField({
        originalDataField: 'MomHasGrantNumber',
        dataField: 'momHasGrantNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomHasGrantNumber',
    })
    momHasGrantNumber: any;

    @NgField({
        originalDataField: 'MomGoodsalLocation',
        dataField: 'momGoodsalLocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsalLocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momGoodsalLocation: string;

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

}