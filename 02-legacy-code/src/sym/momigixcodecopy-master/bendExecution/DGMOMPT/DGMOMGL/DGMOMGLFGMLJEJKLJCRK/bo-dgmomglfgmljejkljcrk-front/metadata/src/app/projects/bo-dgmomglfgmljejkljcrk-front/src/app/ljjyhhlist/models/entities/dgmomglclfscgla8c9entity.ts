
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomJCProductionPlanID",
    nodeCode: "momJCProductionPlanID"
})
export class DGMOMGLCLFSCGLA8c9Entity extends Entity {

    @NgField({
        originalDataField: 'MomJCProductionPlanID',
        dataField: 'momJCProductionPlanID',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJCProductionPlanID.MomJCProductionPlanID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momJCProductionPlanID: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momJCProductionPlanID_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJCProductionPlanID.MomJCProductionPlanID_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momJCProductionPlanID_ID: string;

    @NgField({
        originalDataField: 'momJobNumber',
        dataField: 'momJCProductionPlanID_momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJCProductionPlanID.MomJCProductionPlanID_momJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momJCProductionPlanID_momJobNumber: string;

    @NgField({
        originalDataField: 'momPartsDrawingNumber',
        dataField: 'momJCProductionPlanID_momPartsDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJCProductionPlanID.MomJCProductionPlanID_momPartsDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momJCProductionPlanID_momPartsDrawingNumber: string;

    @NgField({
        originalDataField: 'momPartsDrawingName',
        dataField: 'momJCProductionPlanID_momPartsDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJCProductionPlanID.MomJCProductionPlanID_momPartsDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momJCProductionPlanID_momPartsDrawingName: string;

    @NgField({
        originalDataField: 'MomWorkshopld',
        dataField: 'momJCProductionPlanID_MomWorkshopld',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJCProductionPlanID.MomJCProductionPlanID_MomWorkshopld',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momJCProductionPlanID_MomWorkshopld: string;

}