
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWorkCenterName",
    nodeCode: "momWorkCenterName"
})
export class Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity extends Entity {

    @NgField({
        originalDataField: 'MomWorkCenterName',
        dataField: 'momWorkCenterName',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkCenterName.MomWorkCenterName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momWorkCenterName: string;

    @NgField({
        originalDataField: 'MomWorkCenterName',
        dataField: 'momWorkCenterName_MomWorkCenterName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkCenterName.MomWorkCenterName_MomWorkCenterName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momWorkCenterName_MomWorkCenterName: string;

}