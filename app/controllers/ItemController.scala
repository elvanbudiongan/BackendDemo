package controllers


import models._
import repo._
import models.ItemCreateRequest._

import javax.inject.{Singleton, Inject}
import play.api.mvc._
import scala.concurrent.{ExecutionContext, Future}
import play.api.libs.json._



import java.util.UUID
import java.time.Instant


@Singleton
class ItemController @Inject()(cc: ControllerComponents)
(itemRepo: ItemRepository)(implicit val ec: ExecutionContext) extends AbstractController(cc){
	def getAll = Action.async{
		itemRepo.getAll().map{ items => 
			Ok(Json.toJson(items))
		}
	}

	def create = Action.async(parse.json){ request =>
		request.body.validate[ItemCreateRequest].fold(
			errors => Future.successful(BadRequest(JsError.toJson(errors))),
			data => {
				val item = Item(
					id = UUID.randomUUID(),
					name = data.name,
					quantity = data.quantity,
					price = data.price,
					createdBy = None,
					createdAt = Instant.now,
					updatedAt = Instant.now
				)

				itemRepo.create(item).map{ id =>
					Created(Json.obj("id" -> id.toString))

				}
			}
		)
	}

	def delete(id: UUID) = Action.async{
		itemRepo.delete(id).map{
			case n if n>0 =>
				Ok(Json.obj("message" -> "Item Deleted"))
			case _ => 
				NotFound(Json.obj("message" -> "Item Not Found"))
		}
	}

	def search(name: String) = Action.async{
		itemRepo.search(name).map{ items =>
			Ok(Json.toJson(items))
		}
	}

	

}