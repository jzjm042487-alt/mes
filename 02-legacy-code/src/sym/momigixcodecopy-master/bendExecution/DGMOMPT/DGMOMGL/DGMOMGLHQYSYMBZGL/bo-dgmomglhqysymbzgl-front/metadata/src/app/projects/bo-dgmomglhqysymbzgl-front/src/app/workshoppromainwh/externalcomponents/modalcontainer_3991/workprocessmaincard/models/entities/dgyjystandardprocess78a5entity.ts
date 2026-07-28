
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "StandArdWH",
    nodeCode: "standArdWH"
})
export class Modalcontainer3991workprocessmaincardDgYjyStandardProcess78a5Entity extends Entity {

    @NgField({
        originalDataField: 'StandArdWH',
        dataField: 'standArdWH',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'StandArdWH.StandArdWH',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    standArdWH: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'standArdWH_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'StandArdWH.StandArdWH_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    standArdWH_ID: string;

    @NgField({
        originalDataField: 'MomProcessCode',
        dataField: 'standArdWH_MomProcessCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'StandArdWH.StandArdWH_MomProcessCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    standArdWH_MomProcessCode: string;

    @NgField({
        originalDataField: 'MomProcessName',
        dataField: 'standArdWH_MomProcessName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'StandArdWH.StandArdWH_MomProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    standArdWH_MomProcessName: string;

}