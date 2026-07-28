
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomProductionLine",
    nodeCode: "momProductionLine"
})
export class Modalcontainer7725reportdeviceconDgYjylineManagement6524Entity extends Entity {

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

}