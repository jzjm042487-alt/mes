
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomProductionManagement",
    nodeCode: "momProductionManagement"
})
export class DGMOMGLCLFSCGL51d6Entity extends Entity {

    @NgField({
        originalDataField: 'MomProductionManagement',
        dataField: 'momProductionManagement',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionManagement.MomProductionManagement',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProductionManagement: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'mom_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionManagement.Mom_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    mom_ID: string;

    @NgField({
        originalDataField: 'momJobNumber',
        dataField: 'mom_momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionManagement.Mom_momJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    mom_momJobNumber: string;

    @NgField({
        originalDataField: 'momPartsDrawingNumber',
        dataField: 'mom_momPartsDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionManagement.Mom_momPartsDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    mom_momPartsDrawingNumber: string;

    @NgField({
        originalDataField: 'momPartsDrawingName',
        dataField: 'mom_momPartsDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionManagement.Mom_momPartsDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    mom_momPartsDrawingName: string;

}