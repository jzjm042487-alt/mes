
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomAssociatedPlant",
    nodeCode: "momAssociatedPlant"
})
export class Modalcontainer1817gcjmsymqyglwhformGCJMSYMCQGLF05cEntity extends Entity {

    @NgField({
        originalDataField: 'MomAssociatedPlant',
        dataField: 'momAssociatedPlant',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssociatedPlant.MomAssociatedPlant',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAssociatedPlant: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momAssociatedPlant_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssociatedPlant.MomAssociatedPlant_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAssociatedPlant_ID: string;

    @NgField({
        originalDataField: 'MomPlantName',
        dataField: 'momAssociatedPlant_MomPlantName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssociatedPlant.MomAssociatedPlant_MomPlantName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAssociatedPlant_MomPlantName: string;

}