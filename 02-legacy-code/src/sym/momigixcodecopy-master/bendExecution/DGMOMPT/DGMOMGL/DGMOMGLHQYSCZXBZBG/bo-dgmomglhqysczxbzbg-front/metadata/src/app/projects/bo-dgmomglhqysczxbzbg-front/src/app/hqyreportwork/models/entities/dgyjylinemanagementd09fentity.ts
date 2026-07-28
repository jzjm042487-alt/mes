
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "productionLineId",
    nodeCode: "productionLineId"
})
export class DgYjylineManagementD09fEntity extends Entity {

    @NgField({
        originalDataField: 'productionLineId',
        dataField: 'productionLineId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'productionLineId.productionLineId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    productionLineId: string;

    @NgField({
        originalDataField: 'MomLineCode',
        dataField: 'productionLineId_MomLineCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'productionLineId.productionLineId_MomLineCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    productionLineId_MomLineCode: string;

    @NgField({
        originalDataField: 'MomLineName',
        dataField: 'productionLineId_MomLineName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'productionLineId.productionLineId_MomLineName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    productionLineId_MomLineName: string;

}