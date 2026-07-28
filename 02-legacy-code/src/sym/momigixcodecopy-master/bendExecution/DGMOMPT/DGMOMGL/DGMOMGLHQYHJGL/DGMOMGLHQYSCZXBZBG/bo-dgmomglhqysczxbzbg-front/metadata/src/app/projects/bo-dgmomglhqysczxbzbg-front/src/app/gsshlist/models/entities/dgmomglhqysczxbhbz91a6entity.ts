
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomBhbzMxId",
    nodeCode: "momBhbzMxId"
})
export class DGMOMGLHQYSCZXBHBZ91a6Entity extends Entity {

    @NgField({
        originalDataField: 'MomBhbzMxId',
        dataField: 'momBhbzMxId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBhbzMxId.MomBhbzMxId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBhbzMxId: string;

    @NgField({
        originalDataField: 'MomCodeNumber',
        dataField: 'momBhbzMxId_MomCodeNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBhbzMxId.MomBhbzMxId_MomCodeNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBhbzMxId_MomCodeNumber: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momBhbzMxId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBhbzMxId.MomBhbzMxId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBhbzMxId_ID: string;

    @NgField({
        originalDataField: 'MomComponentBatchId',
        dataField: 'momBhbzMxId_MomComponentBatchId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBhbzMxId.MomBhbzMxId_MomComponentBatchId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBhbzMxId_MomComponentBatchId: string;

}