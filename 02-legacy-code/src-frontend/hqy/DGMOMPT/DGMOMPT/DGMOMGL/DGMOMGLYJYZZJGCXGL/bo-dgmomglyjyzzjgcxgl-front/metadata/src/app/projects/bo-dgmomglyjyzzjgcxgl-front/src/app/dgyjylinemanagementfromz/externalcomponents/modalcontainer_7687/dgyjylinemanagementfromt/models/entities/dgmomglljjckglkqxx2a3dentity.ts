
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomXBK",
    nodeCode: "momXBK"
})
export class Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity extends Entity {

    @NgField({
        originalDataField: 'MomXBK',
        dataField: 'momXBK',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomXBK.MomXBK',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momXBK: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momXBK_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomXBK.MomXBK_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momXBK_MomReservoirAreaName: string;

}