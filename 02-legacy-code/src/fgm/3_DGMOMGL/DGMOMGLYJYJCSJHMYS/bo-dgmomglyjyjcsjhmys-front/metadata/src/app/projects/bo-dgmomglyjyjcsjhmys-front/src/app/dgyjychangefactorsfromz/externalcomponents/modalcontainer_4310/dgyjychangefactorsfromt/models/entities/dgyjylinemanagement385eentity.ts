
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomLineManagemen",
    nodeCode: "momLineManagemen"
})
export class Modalcontainer4310dgyjychangefactorsfromtDgYjylineManagement385eEntity extends Entity {

    @NgField({
        originalDataField: 'MomLineManagemen',
        dataField: 'momLineManagemen',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLineManagemen.MomLineManagemen',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momLineManagemen: string;

    @NgField({
        originalDataField: 'MomLineName',
        dataField: 'momLineManagemen_MomLineName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLineManagemen.MomLineManagemen_MomLineName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momLineManagemen_MomLineName: string;

}