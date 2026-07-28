
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomProductionOrderId",
    nodeCode: "momProductionOrderId"
})
export class Modalcontainer1923dgmomglykrwcardDGMOMGLCLFSCGL3c60Entity extends Entity {

    @NgField({
        originalDataField: 'MomProductionOrderId',
        dataField: 'momProductionOrderId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionOrderId.MomProductionOrderId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProductionOrderId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momProductionOrderId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionOrderId.MomProductionOrderId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProductionOrderId_ID: string;

    @NgField({
        originalDataField: 'momJobNumber',
        dataField: 'momProductionOrderId_momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionOrderId.MomProductionOrderId_momJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momProductionOrderId_momJobNumber: string;

    @NgField({
        originalDataField: 'momPartsDrawingNumber',
        dataField: 'momProductionOrderId_momPartsDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionOrderId.MomProductionOrderId_momPartsDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momProductionOrderId_momPartsDrawingNumber: string;

    @NgField({
        originalDataField: 'momPartsDrawingName',
        dataField: 'momProductionOrderId_momPartsDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionOrderId.MomProductionOrderId_momPartsDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momProductionOrderId_momPartsDrawingName: string;

}