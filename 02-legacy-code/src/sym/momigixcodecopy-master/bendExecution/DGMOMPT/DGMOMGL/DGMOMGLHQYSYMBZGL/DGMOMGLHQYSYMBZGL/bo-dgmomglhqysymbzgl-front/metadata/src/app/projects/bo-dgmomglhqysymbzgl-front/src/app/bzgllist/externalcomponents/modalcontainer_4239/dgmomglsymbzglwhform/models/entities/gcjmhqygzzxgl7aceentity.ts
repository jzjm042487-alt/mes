
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomAssociatedWorkCenter",
    nodeCode: "momAssociatedWorkCenter"
})
export class Modalcontainer4239dgmomglsymbzglwhformGCJMHQYGZZXGL7aceEntity extends Entity {

    @NgField({
        originalDataField: 'MomAssociatedWorkCenter',
        dataField: 'momAssociatedWorkCenter',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssociatedWorkCenter.MomAssociatedWorkCenter',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAssociatedWorkCenter: string;

    @NgField({
        originalDataField: 'MomWorkCenterName',
        dataField: 'momAssociatedWorkCenter_MomWorkCenterName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssociatedWorkCenter.MomAssociatedWorkCenter_MomWorkCenterName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momAssociatedWorkCenter_MomWorkCenterName: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momAssociatedWorkCenter_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssociatedWorkCenter.MomAssociatedWorkCenter_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAssociatedWorkCenter_ID: string;

}