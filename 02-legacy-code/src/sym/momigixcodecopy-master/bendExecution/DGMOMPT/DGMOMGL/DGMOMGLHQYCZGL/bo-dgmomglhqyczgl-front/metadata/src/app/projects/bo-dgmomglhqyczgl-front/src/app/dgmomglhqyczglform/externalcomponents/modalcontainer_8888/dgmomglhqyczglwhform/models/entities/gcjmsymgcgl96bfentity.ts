
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWorkshop",
    nodeCode: "momWorkshop"
})
export class Modalcontainer8888dgmomglhqyczglwhformGCJMSYMGCGL96bfEntity extends Entity {

    @NgField({
        originalDataField: 'MomWorkshop',
        dataField: 'momWorkshop',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkshop.MomWorkshop',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkshop: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momWorkshop_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkshop.MomWorkshop_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkshop_ID: string;

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'momWorkshop_MomFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkshop.MomWorkshop_MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkshop_MomFactoryName: string;

}