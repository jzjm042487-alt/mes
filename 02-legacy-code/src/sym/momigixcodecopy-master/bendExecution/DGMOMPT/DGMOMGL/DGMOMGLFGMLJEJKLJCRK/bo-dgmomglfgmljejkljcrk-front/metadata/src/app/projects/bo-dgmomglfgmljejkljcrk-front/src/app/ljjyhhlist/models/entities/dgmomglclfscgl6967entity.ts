
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomJRProductionPlanID",
    nodeCode: "momJRProductionPlanID"
})
export class DGMOMGLCLFSCGL6967Entity extends Entity {

    @NgField({
        originalDataField: 'MomJRProductionPlanID',
        dataField: 'momJRProductionPlanID',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJRProductionPlanID.MomJRProductionPlanID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momJRProductionPlanID: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momJRProductionPlanID_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJRProductionPlanID.MomJRProductionPlanID_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momJRProductionPlanID_ID: string;

    @NgField({
        originalDataField: 'momJobNumber',
        dataField: 'momJRProductionPlanID_momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJRProductionPlanID.MomJRProductionPlanID_momJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momJRProductionPlanID_momJobNumber: string;

    @NgField({
        originalDataField: 'momPartsDrawingNumber',
        dataField: 'momJRProductionPlanID_momPartsDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJRProductionPlanID.MomJRProductionPlanID_momPartsDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momJRProductionPlanID_momPartsDrawingNumber: string;

    @NgField({
        originalDataField: 'momPartsDrawingName',
        dataField: 'momJRProductionPlanID_momPartsDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJRProductionPlanID.MomJRProductionPlanID_momPartsDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momJRProductionPlanID_momPartsDrawingName: string;

}