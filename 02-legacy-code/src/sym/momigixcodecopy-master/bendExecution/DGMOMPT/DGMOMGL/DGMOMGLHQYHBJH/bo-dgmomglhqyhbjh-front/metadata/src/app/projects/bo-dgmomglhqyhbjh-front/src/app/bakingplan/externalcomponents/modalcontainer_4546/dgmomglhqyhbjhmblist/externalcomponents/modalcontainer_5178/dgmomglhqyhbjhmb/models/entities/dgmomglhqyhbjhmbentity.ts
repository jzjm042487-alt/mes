
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBMXEntity } from './dgmomglhqyhbjhmbmxentity';
import { Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLLJJCKGLCKXX0f7aEntity } from './dgmomglljjckglckxx0f7aentity';

@NgEntity({
    originalCode: "DGMOMGLHQYHBJHMB",
    nodeCode: "dgmomglhqyhbjhmbs"
})
export class Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomTemplateName',
        dataField: 'momTemplateName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTemplateName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTemplateName: string;

    @NgField({
        originalDataField: 'MomCreateEdit',
        dataField: 'momCreateEdit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCreateEdit: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgList({
        dataField: 'dgmomglhqyhbjhmbmxs',
        originalDataField: '',
        type: Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBMXEntity

    })

    dgmomglhqyhbjhmbmxs: EntityList<Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBMXEntity>;
    @NgObject({
        dataField: 'momWareHouseId',
        originalDataField: 'MomWareHouseId',
        type: Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLLJJCKGLCKXX0f7aEntity
    })
    momWareHouseId: Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLLJJCKGLCKXX0f7aEntity;
}