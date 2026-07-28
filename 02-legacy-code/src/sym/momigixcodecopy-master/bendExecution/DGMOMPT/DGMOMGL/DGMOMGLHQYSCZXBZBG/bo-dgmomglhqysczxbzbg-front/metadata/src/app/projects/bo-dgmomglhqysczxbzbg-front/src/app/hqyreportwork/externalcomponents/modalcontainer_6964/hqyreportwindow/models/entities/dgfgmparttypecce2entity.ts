
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomPartID",
    nodeCode: "momPartID"
})
export class Modalcontainer6964hqyreportwindowDgFgmPartTypeCCe2Entity extends Entity {

    @NgField({
        originalDataField: 'MomPartID',
        dataField: 'momPartID',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartID.MomPartID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartID: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momPartID_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartID.MomPartID_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartID_ID: string;

}