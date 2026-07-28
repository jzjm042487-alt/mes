
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomQualityInspectionFormId",
    nodeCode: "momQualityInspectionFormId"
})
export class QcFormTemplate6fcbEntity extends Entity {

    @NgField({
        originalDataField: 'MomQualityInspectionFormId',
        dataField: 'momQualityInspectionFormId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomQualityInspectionFormId.MomQualityInspectionFormId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momQualityInspectionFormId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momQualityInspectionFormId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomQualityInspectionFormId.MomQualityInspectionFormId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momQualityInspectionFormId_ID: string;

    @NgField({
        originalDataField: 'name',
        dataField: 'momQualityInspectionFormId_name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomQualityInspectionFormId.MomQualityInspectionFormId_name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momQualityInspectionFormId_name: string;

}