
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "Momproductionine",
    nodeCode: "momproductionine"
})
export class DgYjylineManagement8a4aEntity extends Entity {

    @NgField({
        originalDataField: 'Momproductionine',
        dataField: 'momproductionine',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momproductionine.Momproductionine',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momproductionine: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momproductionine_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momproductionine.Momproductionine_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momproductionine_ID: string;

    @NgField({
        originalDataField: 'MomLineName',
        dataField: 'momproductionine_MomLineName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momproductionine.Momproductionine_MomLineName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momproductionine_MomLineName: string;

}