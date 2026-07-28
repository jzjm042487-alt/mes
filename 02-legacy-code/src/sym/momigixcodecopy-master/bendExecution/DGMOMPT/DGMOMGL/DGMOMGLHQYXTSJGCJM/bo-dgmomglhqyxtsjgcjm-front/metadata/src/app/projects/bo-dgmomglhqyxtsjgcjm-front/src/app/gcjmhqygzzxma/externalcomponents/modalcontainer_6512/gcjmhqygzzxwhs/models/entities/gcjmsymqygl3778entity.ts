
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomMomAssociatedArea",
    nodeCode: "momMomAssociatedArea"
})
export class Modalcontainer6512gcjmhqygzzxwhsGCJMSYMQYGL3778Entity extends Entity {

    @NgField({
        originalDataField: 'MomMomAssociatedArea',
        dataField: 'momMomAssociatedArea',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMomAssociatedArea.MomMomAssociatedArea',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMomAssociatedArea: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momMomAssociatedArea_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMomAssociatedArea.MomMomAssociatedArea_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMomAssociatedArea_ID: string;

    @NgField({
        originalDataField: 'MomAreaName',
        dataField: 'momMomAssociatedArea_MomAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMomAssociatedArea.MomMomAssociatedArea_MomAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMomAssociatedArea_MomAreaName: string;

}