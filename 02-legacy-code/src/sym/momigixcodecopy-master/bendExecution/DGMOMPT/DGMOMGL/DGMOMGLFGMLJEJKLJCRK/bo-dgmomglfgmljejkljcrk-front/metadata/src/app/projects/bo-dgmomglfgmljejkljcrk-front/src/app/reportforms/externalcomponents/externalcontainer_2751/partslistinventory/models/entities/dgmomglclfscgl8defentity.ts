
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomProductionPlan",
    nodeCode: "momProductionPlan"
})
export class Externalcontainer2751partslistinventoryDGMOMGLCLFSCGL8defEntity extends Entity {

    @NgField({
        originalDataField: 'MomProductionPlan',
        dataField: 'momProductionPlan',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionPlan.MomProductionPlan',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProductionPlan: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momProductionPlan_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionPlan.MomProductionPlan_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProductionPlan_ID: string;

    @NgField({
        originalDataField: 'momJobNumber',
        dataField: 'momProductionPlan_momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionPlan.MomProductionPlan_momJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momProductionPlan_momJobNumber: string;

    @NgField({
        originalDataField: 'momPartsDrawingNumber',
        dataField: 'momProductionPlan_momPartsDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionPlan.MomProductionPlan_momPartsDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momProductionPlan_momPartsDrawingNumber: string;

    @NgField({
        originalDataField: 'momPartsDrawingName',
        dataField: 'momProductionPlan_momPartsDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductionPlan.MomProductionPlan_momPartsDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momProductionPlan_momPartsDrawingName: string;

}