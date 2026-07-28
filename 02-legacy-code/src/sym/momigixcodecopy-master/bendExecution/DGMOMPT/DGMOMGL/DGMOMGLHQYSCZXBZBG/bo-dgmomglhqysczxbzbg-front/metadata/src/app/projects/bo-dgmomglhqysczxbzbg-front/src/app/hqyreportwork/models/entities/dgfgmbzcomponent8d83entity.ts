
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "materialSpecification",
    nodeCode: "materialSpecification"
})
export class DgFgmBzComponent8d83Entity extends Entity {

    @NgField({
        originalDataField: 'materialSpecification',
        dataField: 'materialSpecification',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'materialSpecification.materialSpecification',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    materialSpecification: string;

    @NgField({
        originalDataField: 'MomSpecification',
        dataField: 'materialSpecification_MomSpecification',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'materialSpecification.materialSpecification_MomSpecification',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    materialSpecification_MomSpecification: string;

}