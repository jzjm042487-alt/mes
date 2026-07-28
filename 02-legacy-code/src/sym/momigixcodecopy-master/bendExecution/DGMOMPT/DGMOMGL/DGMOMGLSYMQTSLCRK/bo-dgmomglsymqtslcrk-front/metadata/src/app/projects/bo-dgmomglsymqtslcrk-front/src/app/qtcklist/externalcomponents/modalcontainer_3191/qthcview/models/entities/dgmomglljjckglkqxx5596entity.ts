
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomReservoirArea",
    nodeCode: "momReservoirArea"
})
export class Modalcontainer3191qthcviewDGMOMGLLJJCKGLKQXX5596Entity extends Entity {

    @NgField({
        originalDataField: 'MomReservoirArea',
        dataField: 'momReservoirArea',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirArea: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momReservoirArea_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momReservoirArea_MomReservoirAreaName: string;

}