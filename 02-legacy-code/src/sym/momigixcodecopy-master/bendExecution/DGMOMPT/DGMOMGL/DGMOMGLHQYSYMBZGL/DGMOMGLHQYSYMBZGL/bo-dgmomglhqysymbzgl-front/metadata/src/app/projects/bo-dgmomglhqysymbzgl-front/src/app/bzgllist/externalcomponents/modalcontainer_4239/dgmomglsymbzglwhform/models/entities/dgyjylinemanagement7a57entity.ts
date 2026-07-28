
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomProductionLine",
    nodeCode: "momProductionLine"
})
export class Modalcontainer4239dgmomglsymbzglwhformDgYjylineManagement7a57Entity extends Entity {

    @NgField({
        originalDataField: 'MomProductionLine',
        dataField: 'momProductionLine',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionLine.MomProductionLine',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProductionLine: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momProductionLine_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionLine.MomProductionLine_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProductionLine_ID: string;

    @NgField({
        originalDataField: 'MomLineCode',
        dataField: 'momProductionLine_MomLineCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionLine.MomProductionLine_MomLineCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momProductionLine_MomLineCode: string;

    @NgField({
        originalDataField: 'MomLineName',
        dataField: 'momProductionLine_MomLineName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionLine.MomProductionLine_MomLineName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momProductionLine_MomLineName: string;

    @NgField({
        originalDataField: 'MomProductionType',
        dataField: 'momProductionLine_MomProductionType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomProductionLine.MomProductionLine_MomProductionType',
    })
    momProductionLine_MomProductionType: any;

    @NgField({
        originalDataField: 'MomWorkCenterName',
        dataField: 'momProductionLine_MomWorkCenterName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionLine.MomProductionLine_MomWorkCenterName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momProductionLine_MomWorkCenterName: string;

}